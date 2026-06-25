package com.jobmatchprox.model;

import com.jobmatchprox.dsa.list.CustomLinkedList;

/**
 * Represents a job candidate.
 * Follows OOP Principles, Encapsulation, and Validation.
 */
public class Candidate {
    private int id;
    private String name;
    private CustomLinkedList<Skill> skills;
    private int experience; // in years
    private CustomLinkedList<String> certifications;
    private String availability; // e.g., "Immediate", "1 Month Notice", "Part-Time"

    /**
     * Default constructor.
     */
    public Candidate() {
        this.skills = new CustomLinkedList<>();
        this.certifications = new CustomLinkedList<>();
    }

    /**
     * Parameterized constructor.
     *
     * @param id           unique candidate identifier
     * @param name         candidate's full name
     * @param experience   candidate's years of experience
     * @param availability candidate's availability status
     */
    public Candidate(int id, String name, int experience, String availability) {
        this.skills = new CustomLinkedList<>();
        this.certifications = new CustomLinkedList<>();
        setId(id);
        setName(name);
        setExperience(experience);
        setAvailability(availability);
    }

    // Encapsulation with Validation

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Candidate ID must be a positive integer.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Candidate name cannot be null or empty.");
        }
        this.name = name.trim();
    }

    public CustomLinkedList<Skill> getSkills() {
        return skills;
    }

    public void setSkills(CustomLinkedList<Skill> skills) {
        if (skills == null) {
            throw new IllegalArgumentException("Skills list cannot be null.");
        }
        this.skills = skills;
    }

    public void addSkill(Skill skill) {
        if (skill == null) {
            throw new IllegalArgumentException("Skill to add cannot be null.");
        }
        this.skills.add(skill);
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        if (experience < 0) {
            throw new IllegalArgumentException("Experience years cannot be negative.");
        }
        this.experience = experience;
    }

    public CustomLinkedList<String> getCertifications() {
        return certifications;
    }

    public void setCertifications(CustomLinkedList<String> certifications) {
        if (certifications == null) {
            throw new IllegalArgumentException("Certifications list cannot be null.");
        }
        this.certifications = certifications;
    }

    public void addCertification(String certification) {
        if (certification == null || certification.trim().isEmpty()) {
            throw new IllegalArgumentException("Certification cannot be null or empty.");
        }
        this.certifications.add(certification.trim());
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        if (availability == null || availability.trim().isEmpty()) {
            throw new IllegalArgumentException("Availability cannot be null or empty.");
        }
        this.availability = availability.trim();
    }

    @Override
    public String toString() {
        return "Candidate [ID=" + id + ", Name=" + name + ", Experience=" + experience 
                + " yrs, Availability=" + availability + ", Skills=" + skills 
                + ", Certifications=" + certifications + "]";
    }

    /**
     * Generates sample candidates.
     */
    public static CustomLinkedList<Candidate> getSampleCandidates() {
        CustomLinkedList<Candidate> list = new CustomLinkedList<>();

        Candidate c1 = new Candidate(101, "Alice Smith", 5, "Immediate");
        c1.addSkill(new Skill(1, "Java"));
        c1.addSkill(new Skill(3, "SQL"));
        c1.addSkill(new Skill(4, "Git"));
        c1.addCertification("Oracle Certified Professional Java SE 17");
        c1.addCertification("AWS Certified Cloud Practitioner");

        Candidate c2 = new Candidate(102, "Bob Miller", 2, "2 Weeks Notice");
        c2.addSkill(new Skill(2, "Python"));
        c2.addSkill(new Skill(3, "SQL"));
        c2.addSkill(new Skill(8, "Tableau"));
        c2.addCertification("Google Data Analytics Professional");

        Candidate c3 = new Candidate(103, "Charlie Davis", 8, "Immediate");
        c3.addSkill(new Skill(5, "AWS"));
        c3.addSkill(new Skill(6, "Docker"));
        c3.addSkill(new Skill(7, "Kubernetes"));
        c3.addCertification("Certified Kubernetes Administrator (CKA)");

        list.add(c1);
        list.add(c2);
        list.add(c3);
        return list;
    }
}
