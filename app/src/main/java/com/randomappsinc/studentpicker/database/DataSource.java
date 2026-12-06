package com.randomappsinc.studentpicker.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

import androidx.annotation.Nullable;

import com.randomappsinc.studentpicker.choosing.ChoosingSettings;
import com.randomappsinc.studentpicker.common.Language;
import com.randomappsinc.studentpicker.grouping.GroupMakingSettings;
import com.randomappsinc.studentpicker.models.ListDO;
import com.randomappsinc.studentpicker.models.ListInfo;
import com.randomappsinc.studentpicker.models.NameDO;
import com.randomappsinc.studentpicker.utils.JSONUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Central data access object (DAO) for the Random Name Picker app.
 * <p>
 * DataSource is the single class that every screen uses to read from and write to the app's
 * SQLite database. It encapsulates all SQL so that the rest of the app (activities, fragments,
 * dialogs, adapters) never touches raw database calls directly.
 * <p>
 * Responsibilities include:
 *   - CRUD operations for name lists (create, read, update, delete)
 *   - CRUD operations for individual names within a list
 *   - Persisting and restoring "choosing state" (which names have been picked, TTS settings, etc.)
 *   - Importing names from one list into another
 *   - Looking up choosing messages and speech-language preferences
 * <p>
 * Key concepts for a CS graduate to understand here:
 *   - ContentValues: Android's key-value container used for SQL INSERT and UPDATE operations
 *   - SQLiteDatabase: Android's wrapper around SQLite; provides query(), insert(), update(),
 *     delete(), and rawQuery() methods
 *   - Cursor: the result set returned by a SELECT query; iterate with moveToFirst()/moveToNext()
 *   - open()/close(): obtain a writable/readable database handle from the SQLiteOpenHelper and
 *     release it when done. Every public method opens, does its work, then closes.
 *   - Database abstraction: keeping all SQL in one class makes the app easier to maintain,
 *     test, and evolve without scattering raw SQL across the UI layer.
 */
public class DataSource {

    // Database fields
    private SQLiteDatabase database;
    private final MySQLiteHelper dbHelper;

    public DataSource(Context context) {
        dbHelper = new MySQLiteHelper(context);

        // Historical safety: ensure group-making columns exist on older installations.
        // onUpgrade() handles this for version bumps, but this defensive call covers databases
        // that were created before group columns were added and never re-upgraded.
        // Open, run the defensive migration, then close so we don't leak a database handle.
        SQLiteDatabase writableDb = dbHelper.getWritableDatabase();
        try {
            dbHelper.addGroupColumns(writableDb);
        } finally {
            writableDb.close();
        }
    }

    // ========================================================================================
    // Connection management
    // ========================================================================================

    /**
     * Obtains a writable handle to the SQLite database.
     * <p>
     * Call this before any write operation (insert, update, delete). Must be paired with a call
     * to close() when finished to avoid leaking database connections.
     *
     * @throws SQLException if the database cannot be opened for writing
     */
    private void open() throws SQLException {
        database = dbHelper.getWritableDatabase();
    }

    /**
     * Releases the database handle obtained by open().
     * <p>
     * Always call this after finishing a sequence of database operations to return the connection
     * to the pool and avoid resource leaks.
     */
    private void close() {
        dbHelper.close();
    }

    // ========================================================================================
    // Name list CRUD operations
    // ========================================================================================

    /**
     * Returns the display name of a list, given its database ID.
     *
     * @param listId the primary key of the list in the Lists table
     * @return the list's name, or an empty string if no such list exists
     */
    public String getListName(int listId) {
        open();
        String[] columns = {DatabaseColumns.LIST_NAME};
        String selection = DatabaseColumns.ID + " = ?";
        String[] whereArgs = {String.valueOf(listId)};
        Cursor cursor = database.query(DatabaseTables.LISTS, columns, selection,
                whereArgs, null, null, null);
        String listName = "";
        if (cursor.moveToFirst()) {
            listName = cursor.getString(0);
        }
        cursor.close();
        close();
        return listName;
    }

    /**
     * Returns the total number of name lists stored in the database.
     *
     * @return the row count of the Lists table
     */
    public long getNumLists() {
        open();
        long numLists = DatabaseUtils.queryNumEntries(
                database, DatabaseTables.LISTS, null, null);
        close();
        return numLists;
    }

    /**
     * Returns all name lists whose names match the given search term (case-insensitive prefix).
     *
     * @param searchTerm text fragment to match; pass an empty string to return every list
     * @return a list of ListDO objects, ordered by insertion (no sort specified in the query)
     */
    public List<ListDO> getNameLists(String searchTerm) {
        List<ListDO> lists = new ArrayList<>();
        open();
        Cursor cursor;
        if (TextUtils.isEmpty(searchTerm)) {
            // No filter: return every list
            String[] columns = {DatabaseColumns.ID, DatabaseColumns.LIST_NAME};
            cursor = database.query(DatabaseTables.LISTS, columns, null,
                    null, null, null, null);
        } else {
            // Filter: names that start with the search term, case-insensitive
            cursor = database.rawQuery("SELECT * FROM " + DatabaseTables.LISTS + " WHERE " +
                    DatabaseColumns.LIST_NAME + " like ? COLLATE NOCASE",
                    new String[] {searchTerm + "%"});
        }
        while (cursor.moveToNext()) {
            lists.add(new ListDO(cursor.getInt(0), cursor.getString(1)));
        }
        cursor.close();
        close();
        return lists;
    }

    /**
     * Creates a new empty name list in the database.
     *
     * @param newListName the display name for the new list (e.g. "Period 3 Students")
     * @return a ListDO object containing the new list's auto-generated ID and its name
     */
    public ListDO addNameList(String newListName) {
        open();
        ContentValues values = new ContentValues();
        values.put(DatabaseColumns.LIST_NAME, newListName);
        int result = (int) database.insert(DatabaseTables.LISTS, null, values);
        close();
        return new ListDO(result, newListName);
    }

    /**
     * Deletes a name list and every name belonging to it.
     * <p>
     * This performs a cascade delete: it removes the row from the Lists table and all child rows
     * from both the Names table and the NamesInList table. The app does not rely on SQLite
     * foreign-key cascade rules, so the deletion is done explicitly here.
     *
     * @param listId the database ID of the list to remove
     */
    public void deleteList(int listId) {
        open();
        String[] whereArgs = {String.valueOf(listId)};

        // Delete the list row itself
        database.delete(
                DatabaseTables.LISTS,
                DatabaseColumns.ID + " = ?",
                whereArgs);

        // Delete all names associated with this list
        database.delete(
                DatabaseTables.NAMES,
                DatabaseColumns.LIST_ID + " = ?",
                whereArgs);

        // Delete all choosing-state rows for this list
        database.delete(
                DatabaseTables.NAMES_IN_LIST,
                DatabaseColumns.LIST_ID + " = ?",
                whereArgs);

        close();
    }

    /**
     * Renames an existing list.
     *
     * @param listId  the database ID of the list to rename
     * @param newName the new display name
     */
    public void renameList(int listId, String newName) {
        open();
        ContentValues newValues = new ContentValues();
        newValues.put(DatabaseColumns.LIST_NAME, newName);
        String[] whereArgs = new String[] {String.valueOf(listId)};
        String whereStatement = DatabaseColumns.ID + " = ?";
        database.update(DatabaseTables.LISTS, newValues, whereStatement, whereArgs);
        close();
    }

    /**
     * Returns every name list in the database, each populated with its names.
     * <p>
     * Uses a LEFT JOIN so that lists with no names are still included. This method is used by
     * the backup feature to serialize the entire database to JSON.
     *
     * @return a list of ListDO objects, each containing its NameDO children
     */
    public List<ListDO> getAllNameList() {
        Map<Integer, ListDO> allNamesMap = new HashMap<>();
        open();
        String query = "SELECT Lists.id, Lists.list_name, Names.name, Names.name_count " +
                "FROM Lists " +
                "LEFT JOIN Names ON Lists.id = Names.list_id " +
                "ORDER BY Lists.id";
        Cursor cursor = database.rawQuery(query, null);
        while (cursor.moveToNext()) {
            int listId = cursor.getInt(0);
            String listName = cursor.getString(1);
            NameDO nameDO = new NameDO();
            String name = cursor.getString(2);
            nameDO.setName(name);
            int nameAmount = cursor.getInt(3);
            nameDO.setAmount(nameAmount);
            if (allNamesMap.get(listId) == null) {
                ListDO listDO = new ListDO(listId, listName);
                List<NameDO> nameDOs = new ArrayList<>();
                if (name != null) {
                    nameDOs.add(nameDO);
                }
                listDO.setNamesInList(nameDOs);
                allNamesMap.put(listId, listDO);
            } else {
                ListDO listDO = allNamesMap.get(listId);
                listDO.getNamesInList().add(nameDO);
            }
        }
        cursor.close();
        close();
        return new ArrayList<>(allNamesMap.values());
    }

    /**
     * Returns all names belonging to a specific list.
     *
     * @param listId the database ID of the list
     * @return a list of NameDO objects, ordered alphabetically by name
     */
    public List<NameDO> getNamesInList(int listId) {
        List<NameDO> nameDOs = new ArrayList<>();
        open();
        String[] columns = {
                DatabaseColumns.ID,
                DatabaseColumns.NAME,
                DatabaseColumns.NAME_COUNT,
                DatabaseColumns.PHOTO_URI
        };
        String selection = DatabaseColumns.LIST_ID + " = ?";
        String[] selectionArgs = {String.valueOf(listId)};
        Cursor cursor = database.query(DatabaseTables.NAMES, columns, selection,
                selectionArgs, null, null, DatabaseColumns.NAME + " ASC");
        while (cursor.moveToNext()) {
            int nameId = cursor.getInt(0);
            String name = cursor.getString(1);
            int nameAmount = cursor.getInt(2);
            String photoUri = cursor.getString(3);
            nameDOs.add(new NameDO(nameId, name, nameAmount, photoUri));
        }
        cursor.close();
        close();
        return nameDOs;
    }

    /**
     * Reconstructs the base (non-persisted) choosing state for a list.
     * <p>
     * Builds a ListInfo containing:
     *   - a map from name -> NameDO (for O(1) lookup by name)
     *   - a list of unique names (used for random selection)
     *   - the total instance count (sum of all amounts)
     *   - an empty history list (history is loaded separately by getChoosingStateListInfo)
     *
     * @param listId the database ID of the list
     * @return a ListInfo populated with the list's names and amounts
     */
    public ListInfo getListInfo(int listId) {
        Map<String, NameDO> nameMap = new HashMap<>();
        List<String> names = new ArrayList<>();
        int totalAmountOfNames = 0;
        open();
        String[] columns = {
                DatabaseColumns.ID,
                DatabaseColumns.NAME,
                DatabaseColumns.NAME_COUNT,
                DatabaseColumns.PHOTO_URI
        };
        String selection = DatabaseColumns.LIST_ID + " = ?";
        String[] selectionArgs = {String.valueOf(listId)};
        Cursor cursor = database.query(DatabaseTables.NAMES, columns, selection,
                selectionArgs, null, null, DatabaseColumns.NAME + " ASC");
        while (cursor.moveToNext()) {
            int nameId = cursor.getInt(0);
            String name = cursor.getString(1);
            int nameAmount = cursor.getInt(2);
            String photoUri = cursor.getString(3);

            nameMap.put(name, new NameDO(nameId, name, nameAmount, photoUri));
            names.add(name);
            totalAmountOfNames += nameAmount;
        }
        cursor.close();
        close();
        return new ListInfo(nameMap, names, totalAmountOfNames, new ArrayList<>());
    }

    /**
     * Reconstructs the full choosing state for a list, including name history.
     * <p>
     * Unlike getListInfo(), this method also queries the NamesInList table (which stores the
     * current, possibly mutated, choosing state) and reads the persisted name history from the
     * Lists table. Used when the user returns to the choosing screen so their progress is
     * preserved.
     *
     * @param listId the database ID of the list
     * @return a fully populated ListInfo including name history
     */
    public ListInfo getChoosingStateListInfo(int listId) {
        Map<String, NameDO> nameMap = new HashMap<>();
        List<String> names = new ArrayList<>();
        int totalAmountOfNames = 0;
        open();
        String[] selectionArgs = {String.valueOf(listId)};
        String query = "SELECT NamesInList.name, NamesInList.name_count, Names.photo_uri " +
                "FROM NamesInList " +
                "LEFT JOIN Names ON NamesInList.list_id = Names.list_id " +
                "AND NamesInList.name = Names.name " +
                "WHERE NamesInList.list_id = ? " +
                "ORDER BY NamesInList.name ASC";
        Cursor cursor = database.rawQuery(query, selectionArgs);
        while (cursor.moveToNext()) {
            NameDO nameDO = new NameDO();
            String name = cursor.getString(0);
            nameDO.setName(name);
            int nameAmount = cursor.getInt(1);
            nameDO.setAmount(nameAmount);
            nameDO.setPhotoUri(cursor.getString(2));
            nameMap.put(name, nameDO);
            names.add(name);
            totalAmountOfNames += nameAmount;
        }
        cursor.close();

        String[] historyColumns = {DatabaseColumns.NAMES_HISTORY};
        String historySelection = DatabaseColumns.ID + " = ?";
        Cursor historyCursor = database.query(
                DatabaseTables.LISTS,
                historyColumns,
                historySelection,
                selectionArgs,
                null,
                null,
                null);
        List<NameDO> namesHistory = new ArrayList<>();
        if (historyCursor.moveToFirst()) {
            String namesHistoryJsonBlurb = historyCursor.getString(0);
            namesHistory.addAll(JSONUtils.extractNamesHistory(namesHistoryJsonBlurb));
        }
        historyCursor.close();

        close();
        return new ListInfo(nameMap, names, totalAmountOfNames, namesHistory);
    }

    // ========================================================================================
    // Name CRUD operations (within a list)
    // ========================================================================================

    /**
     * Adds a name to a list, or increases its count if it already exists.
     * <p>
     * Writes to both the Names table (the canonical name list) and the NamesInList table
     * (the current choosing state). Each table tracks how many times a name should appear
     * in random choosing via the "amount" column.
     *
     * @param name   the student's name
     * @param amount how many instances of this name to add
     * @param listId the database ID of the list
     */
    public void addNames(String name, int amount, int listId) {
        addNamesInternal(name, amount, listId, DatabaseTables.NAMES);
        addNamesInternal(name, amount, listId, DatabaseTables.NAMES_IN_LIST);
    }

    /**
     * Internal helper that inserts or updates a single row in one of the name tables.
     * <p>
     * If the name already exists in the given table for the given list, its amount is increased.
     * Otherwise a new row is inserted.
     *
     * @param name     the name to add
     * @param amount   how many instances to add
     * @param listId   the database ID of the list
     * @param tableName either DatabaseTables.NAMES or DatabaseTables.NAMES_IN_LIST
     */
    private void addNamesInternal(String name, int amount, int listId, String tableName) {
        int currentAmount = getAmountOfName(name, listId, tableName);

        open();
        if (currentAmount == 0) {
            ContentValues values = new ContentValues();
            values.put(DatabaseColumns.LIST_ID, listId);
            values.put(DatabaseColumns.NAME, name);
            values.put(DatabaseColumns.NAME_COUNT, amount);
            database.insert(tableName, null, values);
        } else {
            ContentValues newValues = new ContentValues();
            newValues.put(DatabaseColumns.NAME_COUNT, currentAmount + amount);
            String[] whereArgs = new String[]{name, String.valueOf(listId)};
            String whereStatement = DatabaseColumns.NAME + " = ? AND "
                    + DatabaseColumns.LIST_ID + " = ?";
            database.update(tableName, newValues, whereStatement, whereArgs);
        }
        close();
    }

    /**
     * Removes a given number of instances of a name from a list.
     * <p>
     * Applies to both the Names table and the NamesInList table. If the amount to remove is
     * greater than or equal to the current count, the entire row is deleted. Otherwise the
     * amount is decremented.
     *
     * @param name   the name to remove instances of
     * @param amount how many instances to remove
     * @param listId the database ID of the list
     */
    public void removeNames(String name, int amount, int listId) {
        removeNamesInternal(name, amount, listId, DatabaseTables.NAMES);
        removeNamesInternal(name, amount, listId, DatabaseTables.NAMES_IN_LIST);
    }

    /**
     * Internal helper that decrements or deletes a single row in one of the name tables.
     *
     * @param name     the name to remove instances of
     * @param amount   how many instances to remove
     * @param listId   the database ID of the list
     * @param tableName either DatabaseTables.NAMES or DatabaseTables.NAMES_IN_LIST
     */
    private void removeNamesInternal(String name, int amount, int listId, String tableName) {
        int currentAmount = getAmountOfName(name, listId, tableName);

        open();
        if (currentAmount <= amount) {
            String[] whereArgs = {name, String.valueOf(listId)};
            database.delete(tableName,
                    DatabaseColumns.NAME
                            + " = ? AND "
                            + DatabaseColumns.LIST_ID + " = ?",
                    whereArgs);
        } else {
            ContentValues newValues = new ContentValues();
            newValues.put(DatabaseColumns.NAME_COUNT, currentAmount - amount);
            String[] whereArgs = new String[]{name, String.valueOf(listId)};
            String whereStatement = DatabaseColumns.NAME
                    + " = ? AND "
                    + DatabaseColumns.LIST_ID + " = ?";
            database.update(tableName, newValues, whereStatement, whereArgs);
        }
        close();
    }

    /**
     * Returns the current count (amount) of a name in a given list.
     * <p>
     * Used by the duplication dialog to compute how many copies to add or remove
     * when the user adjusts a name's amount (issue #102).
     *
     * @param name   the name to look up
     * @param listId the database ID of the list
     * @return the current amount, or 0 if the name does not exist in the list
     */
    public int getAmountOfName(String name, int listId) {
        return getAmountOfName(name, listId, DatabaseTables.NAMES);
    }

    /**
     * Looks up the current count (amount) of a name in a given table for a list.
     *
     * @param name     the name to look up
     * @param listId   the database ID of the list
     * @param tableName either DatabaseTables.NAMES or DatabaseTables.NAMES_IN_LIST
     * @return the current amount, or 0 if the name does not exist in that table/list
     */
    private int getAmountOfName(String name, int listId, String tableName) {
        open();
        String[] columns = {DatabaseColumns.NAME_COUNT};
        String selection = DatabaseColumns.NAME
                + " = ? AND "
                + DatabaseColumns.LIST_ID + " = ?";
        String[] selectionArgs = {name, String.valueOf(listId)};
        Cursor cursor = database.query(tableName, columns, selection,
                selectionArgs, null, null, null);
        if (cursor.moveToFirst()) {
            return cursor.getInt(0);
        }
        cursor.close();
        close();
        return 0;
    }

    /**
     * Returns names that start with the given prefix, used for auto-complete while typing.
     *
     * @param prefix the text the user has typed so far
     * @return a list of matching name strings, ordered alphabetically
     */
    public List<String> getMatchingNames(String prefix) {
        List<String> matchingNames = new ArrayList<>();
        open();
        Cursor cursor = database.rawQuery("SELECT DISTINCT " + DatabaseColumns.NAME +
                " FROM " + DatabaseTables.NAMES + " WHERE " +
                DatabaseColumns.NAME + " like ? COLLATE NOCASE " +
                "ORDER BY " + DatabaseColumns.NAME + " ASC", new String[] {prefix + "%"});
        while (cursor.moveToNext()) {
            matchingNames.add(cursor.getString(0));
        }
        cursor.close();
        close();
        return matchingNames;
    }

    /**
     * Renames some instances of a name to a new name.
     * <p>
     * Implemented as a remove followed by an add: it removes <code>amount</code> instances of
     * <code>oldName</code> and adds <code>amount</code> instances of <code>newName</code>. This
     * supports renaming only a subset of duplicates (e.g. rename 2 of 5 "John Doe" entries to
     * "John Smith").
     *
     * @param oldName   the current name
     * @param newName   the name to change to
     * @param listId    the database ID of the list
     * @param amount    how many instances to rename
     */
    public void renamePeople(String oldName, String newName, int listId, int amount) {
        removeNames(oldName, amount, listId);
        addNames(newName, amount, listId);
    }

    // ========================================================================================
    // Choosing settings persistence
    // ========================================================================================

    /**
     * Reads a list's choosing preferences from the database.
     *
     * @param listId the database ID of the list
     * @return a ChoosingSettings object populated with stored values (presentation mode,
     *         with-replacement, automatic TTS, show-as-list, number of names to choose,
     *         speech language, prevent duplicates)
     */
    public ChoosingSettings getChoosingSettings(int listId) {
        open();
        String[] columns = {
                DatabaseColumns.PRESENTATION_MODE,
                DatabaseColumns.WITH_REPLACEMENT,
                DatabaseColumns.AUTOMATIC_TTS,
                DatabaseColumns.SHOW_AS_LIST,
                DatabaseColumns.NUM_NAMES_CHOSEN,
                DatabaseColumns.SPEECH_LANGUAGE,
                DatabaseColumns.PREVENT_DUPLICATES
        };
        String selection = DatabaseColumns.ID + " = ?";
        String[] selectionArgs = {String.valueOf(listId)};
        Cursor cursor = database.query(DatabaseTables.LISTS, columns, selection,
                selectionArgs, null, null, null);
        ChoosingSettings choosingSettings = new ChoosingSettings();
        if (cursor.moveToFirst()) {
            choosingSettings.setPresentationMode(cursor.getInt(0) != 0);
            choosingSettings.setWithReplacement(cursor.getInt(1) != 0);
            choosingSettings.setAutomaticTts(cursor.getInt(2) != 0);
            choosingSettings.setShowAsList(cursor.getInt(3) != 0);
            choosingSettings.setNumNamesToChoose(cursor.getInt(4));
            choosingSettings.setSpeechLanguage(cursor.getInt(5));
            choosingSettings.setPreventDuplicates(cursor.getInt(6) != 0);
        }
        cursor.close();
        close();

        return choosingSettings;
    }

    /**
     * Reads group-making settings (names per group, number of groups) for a list.
     *
     * @param listId   the database ID of the list
     * @param listSize the total number of name instances (used as a constructor argument)
     * @return a GroupMakingSettings object with stored values
     */
    public GroupMakingSettings getGroupMakingSettings(int listId, int listSize) {
        open();
        String[] columns = {
                DatabaseColumns.NAMES_PER_GROUP,
                DatabaseColumns.NUMBER_OF_GROUPS
        };
        String selection = DatabaseColumns.ID + " = ?";
        String[] selectionArgs = {String.valueOf(listId)};
        Cursor cursor = database.query(DatabaseTables.LISTS, columns, selection,
                selectionArgs, null, null, null);
        GroupMakingSettings groupMakingSettings = new GroupMakingSettings(listSize);
        if (cursor.moveToFirst()) {
            groupMakingSettings.setNumOfNamesPerGroup(cursor.getInt(0));
            groupMakingSettings.setNumOfGroups(cursor.getInt(1));
        }
        cursor.close();
        close();

        return groupMakingSettings;
    }

    /**
     * Persists all choosing-related settings and state for a list back to the database.
     * <p>
     * Called when the user leaves the choosing screen so that the next time they return,
     * their progress (which names remain, presentation mode, TTS language, etc.) is restored.
     * First clears the NamesInList table for this list, then re-inserts the current state.
     *
     * @param listId          the database ID of the list
     * @param listInfo        the current choosing state (name map, amounts, history)
     * @param choosingSettings the user's choosing preferences
     */
    public void saveNameListState(int listId, ListInfo listInfo, ChoosingSettings choosingSettings) {
        open();

        // Persist names in list: clear existing choosing state, then re-insert current amounts
        String[] whereArgsToClearNamesState = {String.valueOf(listId)};
        database.delete(
                DatabaseTables.NAMES_IN_LIST,
                DatabaseColumns.LIST_ID + " = ?",
                whereArgsToClearNamesState);

        Map<String, NameDO> nameAmounts = listInfo.getNameMap();
        for (String name : nameAmounts.keySet()) {
            ContentValues values = new ContentValues();
            values.put(DatabaseColumns.LIST_ID, listId);
            values.put(DatabaseColumns.NAME, name);
            values.put(DatabaseColumns.NAME_COUNT, nameAmounts.get(name).getAmount());
            database.insert(DatabaseTables.NAMES_IN_LIST, null, values);
        }

        // Persist choosing settings as boolean/int columns (1 = true, 0 = false)
        ContentValues newValues = new ContentValues();
        newValues.put(
                DatabaseColumns.PRESENTATION_MODE,
                choosingSettings.isPresentationModeEnabled() ? 1 : 0);
        newValues.put(
                DatabaseColumns.WITH_REPLACEMENT,
                choosingSettings.getWithReplacement() ? 1 : 0);
        newValues.put(
                DatabaseColumns.AUTOMATIC_TTS,
                choosingSettings.getAutomaticTts() ? 1 : 0);
        newValues.put(
                DatabaseColumns.SHOW_AS_LIST,
                choosingSettings.getShowAsList() ? 1 : 0);
        newValues.put(
                DatabaseColumns.PREVENT_DUPLICATES,
                choosingSettings.getPreventDuplicates() ? 1 : 0);
        newValues.put(
                DatabaseColumns.NUM_NAMES_CHOSEN,
                choosingSettings.getNumNamesToChoose());
        newValues.put(
                DatabaseColumns.NAMES_HISTORY,
                JSONUtils.namesArrayToJsonString(listInfo.getNameHistory()));
        String[] whereArgs = new String[]{String.valueOf(listId)};
        String whereStatement = DatabaseColumns.ID + " = ?";
        database.update(DatabaseTables.LISTS, newValues, whereStatement, whereArgs);

        close();
    }

    /**
     * Persists group-making settings (names per group, number of groups) for a list.
     *
     * @param listId                the database ID of the list
     * @param groupMakingSettings   the group-making settings to save
     */
    public void saveGroupMakingSettingState(int listId, GroupMakingSettings groupMakingSettings) {
        open();
        ContentValues newValues = new ContentValues();
        newValues.put(
                DatabaseColumns.NAMES_PER_GROUP,
                groupMakingSettings.getNumOfNamesPerGroup());
        newValues.put(
                DatabaseColumns.NUMBER_OF_GROUPS,
                groupMakingSettings.getNumOfGroups());
        String[] whereArgs = new String[]{String.valueOf(listId)};
        String whereStatement = DatabaseColumns.ID + " = ?";
        database.update(DatabaseTables.LISTS, newValues, whereStatement, whereArgs);

        close();
    }

    // ========================================================================================
    // Import / list discovery helpers
    // ========================================================================================

    /**
     * Returns all non-empty lists except the one currently being viewed.
     * <p>
     * Used by the "import names from another list" feature so the user can choose source lists.
     * Performs an INNER JOIN between Lists and Names to exclude lists that have no names.
     *
     * @param listIdToExclude the list to exclude from results (the destination list)
     * @return a list of ListDO objects that have at least one name
     */
    public List<ListDO> getNonEmptyOtherLists(int listIdToExclude) {
        open();
        String query = "SELECT DISTINCT "
                + "a." + DatabaseColumns.ID + ", " + "a." + DatabaseColumns.LIST_NAME
                + " FROM " + DatabaseTables.LISTS + " a"
                + " INNER JOIN " + DatabaseTables.NAMES + " b"
                + " ON a." + DatabaseColumns.ID
                + " = b." + DatabaseColumns.LIST_ID
                + " WHERE a." + DatabaseColumns.ID + " != ?";
        Cursor cursor = database.rawQuery(query, new String[]{String.valueOf(listIdToExclude)});
        List<ListDO> nameLists = new ArrayList<>();
        while (cursor.moveToNext()) {
            nameLists.add(new ListDO(cursor.getInt(0), cursor.getString(1)));
        }
        cursor.close();
        close();

        return nameLists;
    }

    /**
     * Copies all names from one or more source lists into a destination list.
     * <p>
     * Aggregates duplicate names across source lists (summing their amounts), then writes the
     * combined result into the receiving list using addNames().
     *
     * @param receivingListId   the destination list's database ID
     * @param listsToImportFrom the source lists to copy names from
     */
    public void importOtherLists(int receivingListId, List<ListDO> listsToImportFrom) {
        open();
        String[] columns = {
                DatabaseColumns.NAME,
                DatabaseColumns.NAME_COUNT
        };

        // Build a dynamic WHERE clause: list_id = ? OR list_id = ? OR ...
        StringBuilder whereQuery = new StringBuilder();
        for (int i = 0; i < listsToImportFrom.size(); i++) {
            if (whereQuery.length() > 0) {
                whereQuery.append(" OR ");
            }
            whereQuery
                    .append(DatabaseColumns.LIST_ID)
                    .append(" = ?");
        }

        String[] selectionArgs = new String[listsToImportFrom.size()];
        for (int i = 0; i < listsToImportFrom.size(); i++) {
            selectionArgs[i] = String.valueOf(listsToImportFrom.get(i).getId());
        }

        Cursor cursor = database.query(DatabaseTables.NAMES, columns, whereQuery.toString(),
                selectionArgs, null, null, null);
        Map<String, Integer> nameToAmount = new HashMap<>();
        while (cursor.moveToNext()) {
            String name = cursor.getString(0);
            int nameAmount = cursor.getInt(1);

            if (nameToAmount.containsKey(name)) {
                int currentAmount = nameToAmount.get(name);
                int newAmount = currentAmount + nameAmount;
                nameToAmount.put(name, newAmount);
            } else {
                nameToAmount.put(name, nameAmount);
            }
        }
        cursor.close();
        close();

        for (String name : nameToAmount.keySet()) {
            addNames(name, nameToAmount.get(name), receivingListId);
        }
    }

    // ========================================================================================
    // Choosing message and speech language
    // ========================================================================================

    /**
     * Returns the custom choosing message for a list, if one was set.
     *
     * @param listId the database ID of the list
     * @return the message string, or null if no custom message has been configured
     */
    @Nullable
    public String getChoosingMessage(int listId) {
        open();
        String[] columns = {
                DatabaseColumns.CHOOSING_MESSAGE,
        };
        String selection = DatabaseColumns.ID + " = ?";
        String[] selectionArgs = {String.valueOf(listId)};
        Cursor cursor = database.query(DatabaseTables.LISTS, columns, selection,
                selectionArgs, null, null, null);
        String choosingMessage = null;
        if (cursor.moveToFirst()) {
            choosingMessage = cursor.getString(0);
        }
        cursor.close();
        close();

        return choosingMessage;
    }

    /**
     * Updates the custom choosing message for a list (premium feature).
     *
     * @param listId    the database ID of the list
     * @param newMessage the custom message to display when names are chosen
     */
    public void updateChoosingMessage(int listId, String newMessage) {
        open();

        ContentValues newValues = new ContentValues();
        newValues.put(DatabaseColumns.CHOOSING_MESSAGE, newMessage);
        String[] whereArgs = new String[]{String.valueOf(listId)};
        String whereStatement = DatabaseColumns.ID + " = ?";
        database.update(DatabaseTables.LISTS, newValues, whereStatement, whereArgs);

        close();
    }

    /**
     * Updates the text-to-speech language preference for a list.
     *
     * @param listId       the database ID of the list
     * @param speechLanguage a Language constant (e.g. Language.ENGLISH, Language.SPANISH)
     */
    public void updateSpeechLanguage(int listId, @Language int speechLanguage) {
        open();

        ContentValues newValues = new ContentValues();
        newValues.put(DatabaseColumns.SPEECH_LANGUAGE, speechLanguage);
        String[] whereArgs = new String[]{String.valueOf(listId)};
        String whereStatement = DatabaseColumns.ID + " = ?";
        database.update(DatabaseTables.LISTS, newValues, whereStatement, whereArgs);

        close();
    }

    /**
     * Associates a photo URI with a name (premium feature).
     *
     * @param nameId   the database ID of the name
     * @param photoUri the URI of the photo, or null to clear it
     */
    public void updateNamePhoto(int nameId, String photoUri) {
        open();

        ContentValues newValues = new ContentValues();
        newValues.put(DatabaseColumns.PHOTO_URI, photoUri);
        String[] whereArgs = new String[]{String.valueOf(nameId)};
        String whereStatement = DatabaseColumns.ID + " = ?";
        database.update(DatabaseTables.NAMES, newValues, whereStatement, whereArgs);

        close();
    }
}
