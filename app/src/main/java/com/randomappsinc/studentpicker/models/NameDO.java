package com.randomappsinc.studentpicker.models;

import androidx.annotation.Nullable;

import java.io.Serializable;

/**
 * Data object representing a single student name within a list, plus how many times it should
 * appear when choosing at random.
 * <p>
 * NameDO is a plain data holder (POJO/Data Object). It carries no behavior — only fields and
 * accessors — and is used to move name information between the database layer and the UI.
 * <p>
 * For a CS graduate:
 *   - implements Serializable: the object can be converted to a byte stream and back. This is
 *     useful if we ever need to pass NameDO objects between Android components (activities,
 *     fragments) via Intent extras or save them to disk.
 *   - amount: lets a teacher enter a name once but have it represent multiple students. For
 *     example, if "John Doe" has amount 3, John is three times as likely to be picked as a
 *     name with amount 1. This avoids forcing the user to type duplicate names.
 *   - photoUri: optional URI pointing to a student's photo (a premium feature). Nullable because
 *     most names have no photo.
 * @Nullable: an annotation (from AndroidX) telling static analysis tools that the value may be
 *     null. Helps catch potential NullPointerExceptions at compile time.
 */
public class NameDO implements Serializable {

    private int id;
    private String name;
    private int amount;
    private @Nullable String photoUri;

    /**
     * Default constructor. Required by libraries that instantiate objects reflectively
     * (e.g. JSON serializers) without calling an argument constructor.
     */
    public NameDO() {}

    /**
     * Creates a name data object with all fields populated.
     *
     * @param id      the database primary key of this name row
     * @param name    the student's name
     * @param amount  how many instances of this name appear in the choosing pool
     * @param photoUri URI of the student's photo, or null if none
     */
    public NameDO(int id, String name, int amount, @Nullable String photoUri) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.photoUri = photoUri;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Nullable
    public String getPhotoUri() {
        return photoUri;
    }

    public void setPhotoUri(@Nullable String photoUri) {
        this.photoUri = photoUri;
    }
}
