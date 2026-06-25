package com.jobmatchprox.model;

import com.jobmatchprox.dsa.list.CustomLinkedList;

/**
 * Represents a skill required for jobs or possessed by candidates.
 */
public class Skill {
    private int id;
    private String name;

    /**
     * Default constructor.
     */
    public Skill() {}

    /**
     * Parameterized constructor.
     *
     * @param id   the skill ID
     * @param name the skill name
     */
    public Skill(int id, String name) {
        setId(id);
        setName(name);
    }

    // Encapsulation with Validation

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Skill ID must be a positive integer.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Skill name cannot be null or empty.");
        }
        this.name = name.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Skill skill = (Skill) o;
        return name.equalsIgnoreCase(skill.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return name;
    }

    /**
     * Generates list of sample skills.
     */
    public static CustomLinkedList<Skill> getSampleSkills() {
        CustomLinkedList<Skill> list = new CustomLinkedList<>();
        list.add(new Skill(1, "Java"));
        list.add(new Skill(2, "Python"));
        list.add(new Skill(3, "SQL"));
        list.add(new Skill(4, "Git"));
        list.add(new Skill(5, "AWS"));
        list.add(new Skill(6, "Docker"));
        list.add(new Skill(7, "Kubernetes"));
        list.add(new Skill(8, "Tableau"));
        return list;
    }
}
