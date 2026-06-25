package com.jobmatchprox.matching;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.dsa.sort.CustomSort;
import com.jobmatchprox.job.JobRegistry;
import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;
import com.jobmatchprox.model.Skill;

/**
 * Orchestrates recruitment and matching operations.
 * Implements basic scoring stubs that will be replaced by complex algorithms.
 */
public class MatchEngine {

    public MatchEngine() {
        // Default constructor
    }

    /**
     * Calculates a matching score between a Candidate and a Job.
     * Stub logic: calculates matching score based on experience and skills overlap.
     *
     * @param candidate the Candidate
     * @param job       the Job
     * @return a MatchRecord containing candidate, job, and calculated score
     */
    public MatchRecord calculateMatch(Candidate candidate, Job job) {
        if (candidate == null || job == null) {
            return new MatchRecord(candidate, job, 0.0);
        }

        double score = 0.0;
        
        // 1. Experience matching (30% weight)
        if (candidate.getExperience() >= job.getExperience()) {
            score += 30.0;
        } else if (job.getExperience() > 0) {
            score += (double) candidate.getExperience() / job.getExperience() * 30.0;
        }

        // 2. Skill matching (70% weight)
        CustomLinkedList<Skill> reqSkills = job.getRequiredSkills();
        CustomLinkedList<Skill> candSkills = candidate.getSkills();
        
        if (reqSkills.isEmpty()) {
            score += 70.0; // No required skills means match is complete by default
        } else {
            int matchCount = 0;
            for (Skill req : reqSkills) {
                for (Skill cand : candSkills) {
                    if (req.getName().equalsIgnoreCase(cand.getName())) {
                        matchCount++;
                        break;
                    }
                }
            }
            score += ((double) matchCount / reqSkills.size()) * 70.0;
        }

        return new MatchRecord(candidate, job, score);
    }

    /**
     * Finds and ranks matching jobs for a specific candidate.
     *
     * @param candidate   the Candidate
     * @param jobRegistry the JobRegistry containing all jobs
     * @return a sorted CustomLinkedList of MatchRecord (sorted descending by matchScore)
     */
    public CustomLinkedList<MatchRecord> findMatchesForCandidate(Candidate candidate, JobRegistry jobRegistry) {
        CustomLinkedList<MatchRecord> records = new CustomLinkedList<>();
        if (candidate == null || jobRegistry == null) {
            return records;
        }

        for (Job job : jobRegistry.getAllJobs()) {
            MatchRecord record = calculateMatch(candidate, job);
            records.add(record);
        }

        // Sort records in descending order of match score using CustomSort
        CustomSort.sort(records, (r1, r2) -> Double.compare(r2.getMatchScore(), r1.getMatchScore()));

        return records;
    }
}
