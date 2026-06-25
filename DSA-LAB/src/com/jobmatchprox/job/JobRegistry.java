package com.jobmatchprox.job;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.model.Job;

/**
 * Manages the registry of job positions.
 */
public class JobRegistry {
    private final CustomLinkedList<Job> jobs;

    public JobRegistry() {
        this.jobs = new CustomLinkedList<>();
    }

    /**
     * Registers a new job position.
     */
    public void addJob(Job job) {
        if (job != null) {
            jobs.add(job);
        }
    }

    /**
     * Returns all registered job positions.
     */
    public CustomLinkedList<Job> getAllJobs() {
        return jobs;
    }

    /**
     * Finds a job position by its unique ID.
     *
     * @param id the ID of the job position
     * @return the Job if found, or null otherwise
     */
    public Job findJobById(int id) {
        for (Job job : jobs) {
            if (job.getId() == id) {
                return job;
            }
        }
        return null;
    }
}
