package com.jobmatchprox.model;

import com.jobmatchprox.dsa.list.CustomLinkedList;

/**
 * Represents the recruitment match result between a Candidate and a Job.
 * Follows OOP Principles, Encapsulation, and Validation.
 */
public class MatchResult {
    private Candidate candidate;
    private Job job;
    private double score; // match score out of 100.0
    private String status; // e.g., "Pending", "Matched", "Rejected"

    /**
     * Default constructor.
     */
    public MatchResult() {}

    /**
     * Parameterized constructor.
     *
     * @param candidate candidate involved in the match
     * @param job       job position matched against
     * @param score     matching similarity score (0 to 100)
     * @param status    the status of the match record
     */
    public MatchResult(Candidate candidate, Job job, double score, String status) {
        setCandidate(candidate);
        setJob(job);
        setScore(score);
        setStatus(status);
    }

    // Encapsulation with Validation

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

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score < 0.0 || score > 100.0) {
            throw new IllegalArgumentException("Match score must be between 0.0 and 100.0.");
        }
        this.score = score;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Match status cannot be null or empty.");
        }
        this.status = status.trim();
    }

    @Override
    public String toString() {
        return String.format("MatchResult [Candidate=%s, Job=%s, Score=%.1f%%, Status=%s]",
                candidate.getName(), job.getTitle(), score, status);
    }

    /**
     * Generates sample match results.
     */
    public static CustomLinkedList<MatchResult> getSampleMatchResults(CustomLinkedList<Candidate> candidates, CustomLinkedList<Job> jobs) {
        CustomLinkedList<MatchResult> list = new CustomLinkedList<>();
        if (candidates.size() >= 2 && jobs.size() >= 2) {
            list.add(new MatchResult(candidates.get(0), jobs.get(0), 85.0, "Matched"));
            list.add(new MatchResult(candidates.get(1), jobs.get(1), 60.0, "Pending"));
        }
        return list;
    }
}
