package com.jobmatchprox.matching;

import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;

/**
 * Represents the matching results between a Candidate and a Job.
 * Follows OOP Principles and Encapsulation.
 */
public class MatchRecord {
    private final Candidate candidate;
    private final Job job;
    private final double matchScore; // Score between 0.0 and 100.0

    /**
     * Constructor for MatchRecord.
     *
     * @param candidate  the candidate matching the job
     * @param job        the job matching the candidate
     * @param matchScore the matching score out of 100.0
     */
    public MatchRecord(Candidate candidate, Job job, double matchScore) {
        this.candidate = candidate;
        this.job = job;
        this.matchScore = matchScore;
    }

    // Encapsulation: Getter methods (fields are final)

    public Candidate getCandidate() {
        return candidate;
    }

    public Job getJob() {
        return job;
    }

    public double getMatchScore() {
        return matchScore;
    }

    @Override
    public String toString() {
        return String.format("MatchRecord: Candidate=%s, Job=%s, Match Score=%.1f%%",
                candidate.getName(), job.getTitle(), matchScore);
    }
}
