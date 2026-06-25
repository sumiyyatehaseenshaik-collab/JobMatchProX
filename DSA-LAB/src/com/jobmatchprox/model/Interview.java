package com.jobmatchprox.model;

import com.jobmatchprox.dsa.list.CustomLinkedList;

/**
 * Represents a scheduled or completed recruitment interview.
 * Follows OOP Principles, Encapsulation, and Validation.
 */
public class Interview {
    private int id;
    private Candidate candidate;
    private Job job;
    private String date; // Format: YYYY-MM-DD
    private String status; // e.g., "Scheduled", "Completed", "Cancelled"
    private double score; // score out of 100.0

    /**
     * Default constructor.
     */
    public Interview() {}

    /**
     * Parameterized constructor.
     *
     * @param id        unique interview ID
     * @param candidate candidate being interviewed
     * @param job       job position for the interview
     * @param date      date of the interview (YYYY-MM-DD)
     * @param status    status of the interview
     * @param score     evaluation score (0 to 100)
     */
    public Interview(int id, Candidate candidate, Job job, String date, String status, double score) {
        setId(id);
        setCandidate(candidate);
        setJob(job);
        setDate(date);
        setStatus(status);
        setScore(score);
    }

    // Encapsulation with Validation

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Interview ID must be a positive integer.");
        }
        this.id = id;
    }

    public Candidate getCandidate() {
        return candidate;
    }

    public void setCandidate(Candidate candidate) {
        if (candidate == null) {
            throw new IllegalArgumentException("Candidate cannot be null.");
        }
        this.candidate = candidate;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null.");
        }
        this.job = job;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Interview date cannot be null or empty.");
        }
        this.date = date.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Interview status cannot be null or empty.");
        }
        this.status = status.trim();
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score < 0.0 || score > 100.0) {
            throw new IllegalArgumentException("Interview score must be between 0.0 and 100.0.");
        }
        this.score = score;
    }

    @Override
    public String toString() {
        return String.format("Interview [ID=%d, Candidate=%s, Job=%s, Date=%s, Status=%s, Score=%.1f%%]",
                id, candidate.getName(), job.getTitle(), date, status, score);
    }

    /**
     * Generates sample interviews.
     */
    public static CustomLinkedList<Interview> getSampleInterviews(CustomLinkedList<Candidate> candidates, CustomLinkedList<Job> jobs) {
        CustomLinkedList<Interview> list = new CustomLinkedList<>();
        if (candidates.size() >= 2 && jobs.size() >= 2) {
            list.add(new Interview(1001, candidates.get(0), jobs.get(0), "2026-06-20", "Completed", 85.5));
            list.add(new Interview(1002, candidates.get(1), jobs.get(1), "2026-06-22", "Scheduled", 0.0));
        }
        return list;
    }
}
