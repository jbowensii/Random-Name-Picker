package com.randomappsinc.studentpicker.models;

import java.util.List;

/**
 * Data object representing a single name list (e.g. "Period 3 Students" or "Science Fair Finalists").
 * <p>
 * ListDO is a plain data holder — it carries no behavior, only fields and accessors. It is used
 * to transfer list information between the database layer (DataSource) and the UI layer
 * (activities, fragments, adapters).
 * <p>
 * For a CS graduate:
 *   - DO = Data Object (also called a POJO: Plain Old Java Object). These classes exist to bundle
 *     related data together and move it between layers of an application without exposing
 *     database internals to the UI.
 *   - The {@code id} field is the database primary key; it lets us update or delete a specific
 *     list later.
 *   - {@code nameDOs} holds all the individual names belonging to this list. It is populated lazily
 *     by DataSource when the caller needs the full list contents.
 */
public class ListDO {

    private int id;
    private String name;
    private List<NameDO> nameDOs;

    /**
     * Default constructor. Required by some libraries (e.g. JSON serializers, ORM frameworks)
     * that instantiate objects reflectively without calling an argument constructor.
     */
    public ListDO() {}

    /**
     * Creates a list data object with an ID and name, but no names populated yet.
     *
     * @param id   the database primary key of this list
     * @param name the display name of the list (e.g. "Period 3 Students")
     */
    public ListDO(int id, String name) {
        this.id = id;
        this.name = name;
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

    public List<NameDO> getNamesInList() {
        return nameDOs;
    }

    public void setNamesInList(List<NameDO> nameDOs) {
        this.nameDOs = nameDOs;
    }
}
