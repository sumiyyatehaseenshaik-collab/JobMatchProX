package com.jobmatchprox.model;

import com.jobmatchprox.dsa.list.CustomLinkedList;

/**
 * Represents a job posting position.
 * Follows OOP Principles, Encapsulation, and Validation.
 */
public class Job {
    private int id;
    private String title;
    private CustomLinkedList<Skill> requiredSkills;
    private String priority; // e.g., "High", "Medium", "Low"
    private int experience; // minimum years required

    /**
     * Default constructor.
     */
    public Job() {
        this.requiredSkills = new CustomLinkedList<>();
    }

    /**
     * Parameterized constructor.
     *
     * @param id         unique job ID
     * @param title      job title
     * @param priority   job urgency priority level
     * @param experience minimum experience required in years
     */
    public Job(int id, String title, String priority, int experience) {
        this.requiredSkills = new CustomLinkedList<>();
        setId(id);
        setTitle(title);
        setPriority(priority);
        setExperience(experience);
    }

    // Encapsulation with Validation

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Job ID must be a positive integer.");
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Job title cannot be null or empty.");
        }
        this.title = title.trim();
    }

    public CustomLinkedList<Skill> getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(CustomLinkedList<Skill> requiredSkills) {
        if (requiredSkills == null) {
            throw new IllegalArgumentException("Required skills list cannot be null.");
        }
        this.requiredSkills = requiredSkills;
    }

    public void addRequiredSkill(Skill skill) {
        if (skill == null) {
            throw new IllegalArgumentException("Skill to add cannot be null.");
        }
        this.requiredSkills.add(skill);
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        if (priority == null || priority.trim().isEmpty()) {
            throw new IllegalArgumentException("Job priority cannot be null or empty.");
        }
        String p = priority.trim().toLowerCase();
        if (!p.equals("high") && !p.equals("medium") && !p.equals("low")) {
            throw new IllegalArgumentException("Job priority must be 'High', 'Medium', or 'Low'.");
        }
        // Normalize priority case
        this.priority = Character.toUpperCase(p.charAt(0)) + p.substring(1);
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        if (experience < 0) {
            throw new IllegalArgumentException("Required experience years cannot be negative.");
        }
        this.experience = experience;
    }

    @Override
    public String toString() {
        return "Job [ID=" + id + ", Title=" + title + ", Min Experience=" + experience 
                + " yrs, Priority=" + priority + ", Required Skills=" + requiredSkills + "]";
    }

    /**
     * Generates sample job positions.
     */
    public static CustomLinkedList<Job> getSampleJobs() {
        CustomLinkedList<Job> list = new CustomLinkedList<>();

        Job j1 = new Job(501, "Senior Java Developer", "High", 4);
        j1.addRequiredSkill(new Skill(1, "Java"));
        j1.addRequiredSkill(new Skill(3, "SQL"));
        j1.addRequiredSkill(new Skill(5, "AWS"));

        Job j2 = new Job(502, "Junior BI Analyst", "Medium", 1);
        j2.addRequiredSkill(new Skill(3, "SQL"));
        j2.addRequiredSkill(new Skill(8, "Tableau"));

        Job j3 = new Job(503, "Cloud Infrastructure Engineer", "High", 6);
        j3.addRequiredSkill(new Skill(5, "AWS"));
        j3.addRequiredSkill(new Skill(6, "Docker"));
        j3.addRequiredSkill(new Skill(7, "Kubernetes"));

        list.add(j1);
        list.add(j2);
        list.add(j3);
        return list;
    }
}
