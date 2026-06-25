package com.jobmatchprox.reports;

import com.jobmatchprox.candidate.CandidateRegistry;
import com.jobmatchprox.job.JobRegistry;
import com.jobmatchprox.matching.MatchRecord;

/**
 * Handles generating and printing formatted text reports.
 */
public class ReportService {

    public ReportService() {
        // Default constructor
    }

    /**
     * Prints a detailed layout of a Candidate-Job match record.
     *
     * @param record the MatchRecord to report
     */
    public void generateMatchReport(MatchRecord record) {
        if (record == null) {
            System.out.println("No matching record available.");
            return;
        }

        System.out.println("\n==================================================");
        System.out.println("            MATCH REPORT: JOBMATCH PRO X          ");
        System.out.println("==================================================");
        System.out.printf("Candidate:    %s (ID: %d)\n", record.getCandidate().getName(), record.getCandidate().getId());
        System.out.printf("Availability: %s\n", record.getCandidate().getAvailability());
        System.out.printf("Skills:       %s\n", record.getCandidate().getSkills().toString());
        System.out.println("--------------------------------------------------");
        System.out.printf("Job Post:     %s (ID: %d)\n", record.getJob().getTitle(), record.getJob().getId());
        System.out.printf("Min Exp:      %d years\n", record.getJob().getExperience());
        System.out.printf("Priority:     %s\n", record.getJob().getPriority());
        System.out.printf("Req Skills:   %s\n", record.getJob().getRequiredSkills().toString());
        System.out.println("--------------------------------------------------");
        System.out.printf("MATCH SCORE:  %.2f%%\n", record.getMatchScore());
        System.out.println("==================================================\n");
    }

    /**
     * Prints a high-level overview of the entire system state (total candidates, total jobs).
     *
     * @param candidates the CandidateRegistry
     * @param jobs       the JobRegistry
     */
    public void generateSystemSummary(CandidateRegistry candidates, JobRegistry jobs) {
        System.out.println("\n==================================================");
        System.out.println("             SYSTEM SUMMARY REPORT                ");
        System.out.println("==================================================");
        int totalCandidates = (candidates != null) ? candidates.getAllCandidates().size() : 0;
        int totalJobs = (jobs != null) ? jobs.getAllJobs().size() : 0;

        System.out.printf("Total Candidates Registered: %d\n", totalCandidates);
        System.out.printf("Total Job Positions Open:    %d\n", totalJobs);
        System.out.println("==================================================\n");
    }
}
