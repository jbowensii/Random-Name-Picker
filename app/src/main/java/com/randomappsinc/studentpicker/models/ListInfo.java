package com.randomappsinc.studentpicker.models;

import com.randomappsinc.studentpicker.choosing.ChoosingSettings;
import com.randomappsinc.studentpicker.utils.RandomUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Represents the full choosing state of a name list at a moment in time.
 * <p>
 * ListInfo is the in-memory model that powers the random-choosing screen. It knows:
 *   - every name in the list and how many times each should appear (nameMap + uniqueNames)
 *   - the total number of name instances (numInstances)
 *   - which names have already been chosen this session (nameHistory)
 * <p>
 * It also performs the actual random selection: shuffling the names, picking the requested
 * count, recording history, and optionally removing chosen names so they aren't picked again.
 * <p>
 * For a CS graduate:
 *   - nameMap: a HashMap from name string -> NameDO. Gives O(1) lookup of a name's data by its
 *     string key, which is useful when we need to look up a NameDO after picking a name string.
 *   - uniqueNames: an ArrayList of each distinct name once (regardless of amount). Used when
 *     "prevent duplicates" mode is on, so each student is picked at most once.
 *   - getLongList(): expands each name by its amount. E.g. if "John Doe" has amount 3, it
 *     appears three times in the list. This makes random picking naturally weighted — names
 *     with higher amounts are more likely to be chosen because they occupy more positions.
 *   - numInstances: the sum of all amounts. Equivalent to longList.size() but tracked directly
 *     to avoid recomputing.
 *   - nameHistory: the sequence of names chosen so far this session, persisted to the database
 *     so progress survives closing and reopening the app.
 *   - withReplacement: a ChoosingSettings flag. When true, chosen names go back in the pool and
 *     can be picked again. When false, they are removed from the pool.
 *   - preventDuplicates: when true, only unique names are considered (amount is ignored for
 *     selection purposes).
 */
public class ListInfo {

    private Map<String, NameDO> nameMap;
    private List<String> uniqueNames;
    private int numInstances;
    private List<NameDO> nameHistory;

    /**
     * Creates a fully populated choosing state.
     *
     * @param nameMap     map from name string -> NameDO (for O(1) lookup)
     * @param uniqueNames list of each distinct name once
     * @param numInstances total number of name instances (sum of all amounts)
     * @param history     names already chosen this session
     */
    public ListInfo(
            Map<String, NameDO> nameMap,
            List<String> uniqueNames,
            int numInstances,
            List<NameDO> history) {
        this.nameMap = nameMap;
        this.uniqueNames = uniqueNames;
        this.numInstances = numInstances;
        this.nameHistory = history;
    }

    public Map<String, NameDO> getNameMap() {
        return nameMap;
    }

    public List<NameDO> getNameHistory() {
        return nameHistory;
    }

    /**
     * Clears the choosing history, effectively starting a fresh choosing session.
     * <p>
     * Called when the user wants to reset which names have been picked and start over.
     */
    public void clearNameHistory() {
        nameHistory.clear();
    }

    /**
     * Builds a flat list where each name appears as many times as its amount.
     * <p>
     * This is the core of the weighted random pick: names with larger amounts occupy more
     * positions in the list, so a uniformly random index is more likely to land on them.
     *
     * @return an ArrayList with each name repeated amount times
     */
    public List<String> getLongList() {
        List<String> longList = new ArrayList<>();
        for (String name : uniqueNames) {
            int amount = nameMap.get(name).getAmount();
            for (int i = 0; i < amount; i++) {
                longList.add(name);
            }
        }
        return longList;
    }

    /**
     * Decrements the amount of a name, removing it entirely if the count reaches zero.
     * <p>
     * Used when a name is chosen without replacement: we reduce its remaining count so it's
     * less likely (or impossible) to be chosen again.
     *
     * @param name   the name to remove instances of
     * @param amount how many instances to remove
     */
    private void removeNames(String name, int amount) {
        if (nameMap.containsKey(name)) {
            int currentAmount = nameMap.get(name).getAmount();
            if (currentAmount - amount <= 0) {
                // Removing all (or more than) remaining instances: drop the name entirely
                nameMap.remove(name);
                uniqueNames.remove(name);
                numInstances -= currentAmount;
            } else {
                int newAmount = currentAmount - amount;
                nameMap.get(name).setAmount(newAmount);
                numInstances -= amount;
            }
        }
    }

    /**
     * Returns the NameDO for the name at the given position in uniqueNames.
     *
     * @param position index into uniqueNames
     * @return the NameDO at that position
     */
    public NameDO getNameDO(int position) {
        return nameMap.get(uniqueNames.get(position));
    }

    /**
     * Returns the NameDO for the given name string.
     *
     * @param name the name to look up
     * @return the NameDO, or null if the name is not in the map
     */
    public NameDO getNameDO(String name) {
        return nameMap.get(name);
    }

    public int getNumNames() {
        return uniqueNames.size();
    }

    public int getNumInstances() {
        return numInstances;
    }

    /**
     * Removes all remaining instances of the name at the given position.
     * <p>
     * Convenience wrapper around removeNames() that removes the full current amount.
     *
     * @param position index into uniqueNames of the name to remove
     */
    public void removeAllInstancesOfName(int position) {
        String name = uniqueNames.get(position);
        int amount = nameMap.get(name).getAmount();
        removeNames(name, amount);
    }

    /**
     * Chooses names using the legacy behavior: either unique names or the full weighted list,
     * shuffled, then the requested number are taken. Chosen names are added to history and,
     * if without replacement, removed from the pool.
     * <p>
     * Returns plain name strings rather than NameDO objects.
     *
     * @param settings the user's choosing preferences (with replacement, prevent duplicates,
     *                 how many names to choose)
     * @return a list of chosen name strings
     */
    public List<String> chooseNamesLegacy(ChoosingSettings settings) {
        // If preventing duplicates, choose from unique names only. Otherwise choose from the
        // weighted long list where names with higher amounts appear more often.
        List<String> allNames = settings.getPreventDuplicates() ? new ArrayList<>(uniqueNames) : getLongList();
        RandomUtils.shuffleSecure(allNames);

        List<String> chosenNames = new ArrayList<>();

        int namesToAdd = Math.min(settings.getNumNamesToChoose(), allNames.size());
        for (int i = 0; i < namesToAdd; i++) {
            String chosenName = allNames.get(i);
            NameDO chosenNameDO = nameMap.get(chosenName);
            chosenNames.add(chosenName);
            nameHistory.add(chosenNameDO);
            if (!settings.getWithReplacement()) {
                removeNames(chosenName, 1);
            }
        }
        return chosenNames;
    }

    /**
     * Chooses names using the full weighted list, shuffled, then the requested number are taken.
     * Chosen names are added to history and, if without replacement, removed from the pool.
     * <p>
     * Returns NameDO objects (with amounts and photo URIs) rather than plain strings, so the
     * caller can display photos or other per-name data.
     *
     * @param settings the user's choosing preferences
     * @return a list of chosen NameDO objects
     */
    public List<NameDO> chooseNames(ChoosingSettings settings) {
        List<String> allNames = settings.getPreventDuplicates() ? new ArrayList<>(uniqueNames) : getLongList();
        RandomUtils.shuffleSecure(allNames);
        List<NameDO> chosenNames = new ArrayList<>();

        int namesToAdd = Math.min(settings.getNumNamesToChoose(), allNames.size());
        for (int i = 0; i < namesToAdd; i++) {
            String chosenName = allNames.get(i);
            NameDO chosenNameDO = nameMap.get(chosenName);
            chosenNames.add(chosenNameDO);
            nameHistory.add(chosenNameDO);
            if (!settings.getWithReplacement()) {
                removeNames(chosenName, 1);
            }
        }
        return chosenNames;
    }
}
