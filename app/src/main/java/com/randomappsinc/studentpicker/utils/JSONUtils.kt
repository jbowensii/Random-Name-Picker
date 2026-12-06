package com.randomappsinc.studentpicker.utils

import android.text.TextUtils
import com.randomappsinc.studentpicker.models.ListDO
import com.randomappsinc.studentpicker.models.NameDO
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

/**
 * Utility class for converting between the app's name-list data objects and JSON strings.
 * <p>
 * JSONUtils is used by the backup/restore feature to serialize the entire database to a JSON
 * string (for saving to a file or cloud storage) and to deserialize that string back into
 * in-memory objects when restoring.
 * <p>
 * It is declared as a Kotlin `object`, which means it is a singleton — there is exactly one
 * instance shared across the whole app. Its methods are also annotated with `@JvmStatic` where
 * called from Java, so Java code can call them as static methods (e.g.
 * `JSONUtils.namesArrayToJsonString(list)`).
 * <p>
 * For a CS graduate:
 *   - Singleton pattern: `object` in Kotlin creates a class with a single instance. Use it for
 *     stateless utility classes or shared managers so you don't pass instances around.
 *   - @JvmStatic: tells the Kotlin compiler to generate a static method on the JVM class so
 *     Java callers can use `ClassName.method()` syntax instead of `INSTANCE.method()`.
 *   - JSONArray / JSONObject: Android's JSON APIs. A JSONArray is an ordered list of values; a
 *     JSONObject is a map of string keys to values. They throw JSONException on malformed input,
 *     which we catch and handle gracefully.
 *   - TextUtils.isEmpty(): checks whether a string is null or zero-length. Safe to call on null.
 *   - MutableList / ArrayList: Kotlin's List is read-only by default; use MutableList (or
 *     ArrayList) when you need to add elements.
 */
object JSONUtils {

    // JSON key names used when serializing/deserializing. Keeping them as constants prevents
    // typos from causing silent data loss during backup/restore.
    private const val NAME_LIST = "nameList"
    private const val LIST_NAME = "listName"
    private const val NAME = "name"
    private const val AMOUNT = "amount"
    private const val PHOTO_URI = "photoUri"

    /**
     * Converts a list of chosen-name objects into a JSON array string.
     * <p>
     * Used to persist the choosing history (which names have been picked, along with their
     * photo URIs) so it can be stored in the database and restored later.
     *
     * @param chosenNames the NameDO objects to serialize
     * @return a JSON array string like `[{"name":"Alice","photoUri":null},...]`
     */
    @JvmStatic
    fun namesArrayToJsonString(chosenNames: List<NameDO>): String {
        val alreadyChosenNamesArray = JSONArray()
        for (alreadyChosenName in chosenNames) {
            val nameJson = JSONObject()
            nameJson.put(NAME, alreadyChosenName.name)
            nameJson.put(PHOTO_URI, alreadyChosenName.photoUri)
            alreadyChosenNamesArray.put(nameJson)
        }
        return alreadyChosenNamesArray.toString()
    }

    /**
     * Parses a JSON array string back into a list of NameDO objects.
     * <p>
     * The inverse of namesArrayToJsonString(). If the input is null, empty, or malformed JSON,
     * returns an empty list rather than throwing — the caller can treat that as "no history."
     *
     * @param namesArrayText a JSON array string, or null/empty
     * @return the list of NameDO objects (name + photoUri), or an empty list if parsing fails
     */
    @JvmStatic
    fun extractNamesHistory(namesArrayText: String?): List<NameDO> {
        if (namesArrayText == null || namesArrayText.isEmpty()) {
            return emptyList()
        }
        val alreadyChosenNames: MutableList<NameDO> = ArrayList()
        try {
            val namesArray = JSONArray(namesArrayText)
            for (i in 0 until namesArray.length()) {
                val nameJson = namesArray.getJSONObject(i)
                val nameDo = NameDO().apply {
                    name = nameJson.getString(NAME)
                    photoUri = nameJson.optString(PHOTO_URI).takeIf { it.isNotEmpty() }
                }
                alreadyChosenNames.add(nameDo)
            }
        } catch (ignored: JSONException) {
        }
        return alreadyChosenNames
    }

    /**
     * Serializes a list of ListDO objects (each containing its names) into a JSON string.
     * <p>
     * Used by the backup feature to save all lists and names to a single string that can be
     * written to a file.
     *
     * @param listDOs the lists to serialize
     * @return a JSON array string representing all lists and their names
     */
    fun serializeNameList(listDOs: List<ListDO>): String {
        val nameListArray = JSONArray()
        for (listDO in listDOs) {
            val listDOJson: JSONObject? = createNameListJson(listDO)
            if (listDOJson != null) {
                nameListArray.put(listDOJson)
            }
        }
        return nameListArray.toString()
    }

    /**
     * Converts a single ListDO into a JSONObject containing its name and its names.
     *
     * @param listDO the list to convert
     * @return a JSONObject, or null if serialization fails
     */
    private fun createNameListJson(listDO: ListDO): JSONObject? {
        try {
            val nameListJsonObject = JSONObject().apply {
                put(LIST_NAME, listDO.name)
            }

            val names = JSONArray()
            for (nameDO in listDO.namesInList) {
                val nameJson = JSONObject().apply {
                    put(NAME, nameDO.name)
                    put(AMOUNT, nameDO.amount)
                }
                names.put(nameJson)
            }
            nameListJsonObject.put(NAME_LIST, names)

            return nameListJsonObject
        } catch (e: JSONException) {
            return null
        }
    }

    /**
     * Deserializes a JSON string back into a list of ListDO objects.
     * <p>
     * Used by the restore feature to rebuild all lists and names from a backup file. If the
     * JSON is malformed, returns an empty list rather than crashing.
     *
     * @param nameListsJson a JSON array string, or null
     * @return the list of ListDO objects, or an empty list if parsing fails
     */
    fun deserializeNameListsJson(nameListsJson: String?): List<ListDO> {
        if (nameListsJson == null || nameListsJson.isEmpty()) {
            return emptyList()
        }
        val listDOs = ArrayList<ListDO>()
        try {
            val nameListsArray = JSONArray(nameListsJson)
            for (i in 0 until nameListsArray.length()) {
                val nameListJson = nameListsArray.getJSONObject(i)
                listDOs.add(getNameListFromJson(nameListJson))
            }
        } catch (ignored: JSONException) {}
        return listDOs
    }

    /**
     * Reads a single list JSONObject and returns a populated ListDO with its names.
     *
     * @param nameListJson the JSONObject for one list
     * @return a ListDO with name and namesInList populated
     */
    private fun getNameListFromJson(nameListJson: JSONObject): ListDO {
        val listDO = ListDO()
        try {
            listDO.name = nameListJson.getString(LIST_NAME)

            val nameDOs = ArrayList<NameDO>()
            val nameList = nameListJson.getJSONArray(NAME_LIST)
            for (i in 0 until nameList.length()) {
                val nameJson = nameList.getJSONObject(i)
                val nameDo = NameDO().apply {
                    name = nameJson.getString(NAME)
                    amount = nameJson.getInt(AMOUNT)
                }
                nameDOs.add(nameDo)
            }
            listDO.namesInList = nameDOs
        } catch (ignored: JSONException) {}
        return listDO
    }
}
