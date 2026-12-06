package com.randomappsinc.studentpicker.utils

import com.randomappsinc.studentpicker.models.ListDO
import com.randomappsinc.studentpicker.models.NameDO
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests for {@link JSONUtils}.
 *
 * <p>Pure JVM tests: JSONUtils uses org.json (available on the JVM) and Kotlin standard library.
 * No Android framework classes are required for the happy-path and error-path tests below.
 */
class JSONUtilsTest {

    private fun nameDO(name: String, amount: Int, photoUri: String? = null): NameDO {
        return NameDO().apply {
            this.name = name
            this.amount = amount
            this.photoUri = photoUri
        }
    }

    @Test
    fun namesArrayToJsonString_serializesNameAndPhotoUri() {
        val names = listOf(
            nameDO("Alice", 1, "uri1"),
            nameDO("Bob", 1, null)
        )
        val json = JSONUtils.namesArrayToJsonString(names)
        assertNotNull(json)
        assertTrue(json.contains("Alice"))
        assertTrue(json.contains("Bob"))
    }

    @Test
    fun namesArrayToJsonString_emptyList_returnsEmptyArray() {
        val json = JSONUtils.namesArrayToJsonString(emptyList())
        assertEquals("[]", json)
    }

    @Test
    fun extractNamesHistory_nullInput_returnsEmptyList() {
        val result = JSONUtils.extractNamesHistory(null)
        assertTrue(result.isEmpty())
    }

    @Test
    fun extractNamesHistory_emptyString_returnsEmptyList() {
        val result = JSONUtils.extractNamesHistory("")
        assertTrue(result.isEmpty())
    }

    @Test
    fun extractNamesHistory_validJson_parsesNameDOs() {
        val json = "[{\"name\":\"Alice\",\"photoUri\":\"uri1\"},{\"name\":\"Bob\",\"photoUri\":null}]"
        val result = JSONUtils.extractNamesHistory(json)
        assertEquals(2, result.size)
        assertEquals("Alice", result[0].name)
        assertEquals("uri1", result[0].photoUri)
        assertEquals("Bob", result[1].name)
        assertNull(result[1].photoUri)
    }

    @Test
    fun extractNamesHistory_malformedJson_returnsEmptyList() {
        val result = JSONUtils.extractNamesHistory("not valid json {{{")
        assertTrue(result.isEmpty())
    }

    @Test
    fun serializeNameList_serializesListsAndNames() {
        val alice = nameDO("Alice", 1)
        val bob = nameDO("Bob", 2)
        val listDO = ListDO().apply {
            name = "TestList"
            namesInList = listOf(alice, bob)
        }
        val json = JSONUtils.serializeNameList(listOf(listDO))
        assertNotNull(json)
        assertTrue(json.contains("TestList"))
        assertTrue(json.contains("Alice"))
        assertTrue(json.contains("Bob"))
    }

    @Test
    fun serializeNameList_emptyList_returnsEmptyArray() {
        val json = JSONUtils.serializeNameList(emptyList())
        assertEquals("[]", json)
    }

    @Test
    fun deserializeNameListsJson_nullInput_returnsEmptyList() {
        val result = JSONUtils.deserializeNameListsJson(null)
        assertTrue(result.isEmpty())
    }

    @Test
    fun deserializeNameListsJson_validJson_parsesLists() {
        val json = "[{\"listName\":\"TestList\",\"nameList\":[{\"name\":\"Alice\",\"amount\":1}]}]"
        val result = JSONUtils.deserializeNameListsJson(json)
        assertEquals(1, result.size)
        assertEquals("TestList", result[0].name)
        assertEquals(1, result[0].namesInList.size)
        assertEquals("Alice", result[0].namesInList[0].name)
    }

    @Test
    fun deserializeNameListsJson_malformedJson_returnsEmptyList() {
        val result = JSONUtils.deserializeNameListsJson("not valid json")
        assertTrue(result.isEmpty())
    }
}
