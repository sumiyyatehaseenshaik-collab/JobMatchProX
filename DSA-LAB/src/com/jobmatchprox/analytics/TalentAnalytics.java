package com.jobmatchprox.analytics;

import com.jobmatchprox.candidate.CandidateRegistry;
import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.dsa.map.CustomHashMap;
import com.jobmatchprox.job.JobRegistry;
import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;
import com.jobmatchprox.model.Skill;

public class TalentAnalytics {

    public TalentAnalytics() {
       
    }

    
    public double calculateAverageExperience(CandidateRegistry registry) {
        if (registry == null || registry.getAllCandidates().isEmpty()) {
            return 0.0;
        }

        double totalExperience = 0.0;
        CustomLinkedList<Candidate> candidates = registry.getAllCandidates();
        for (Candidate candidate : candidates) {
            totalExperience += candidate.getExperience();
        }

        return totalExperience / candidates.size();
    }

   
    public CustomHashMap<String, Integer> getTopDemandedSkills(JobRegistry registry) {
        CustomHashMap<String, Integer> skillFrequency = new CustomHashMap<>();
        if (registry == null) {
            return skillFrequency;
        }

        for (Job job : registry.getAllJobs()) {
            for (Skill skill : job.getRequiredSkills()) {
                String normalizedSkill = skill.getName().toLowerCase().trim();
                if (skillFrequency.containsKey(normalizedSkill)) {
                    skillFrequency.put(normalizedSkill, skillFrequency.get(normalizedSkill) + 1);
                } else {
                    skillFrequency.put(normalizedSkill, 1);
                }
            }
        }

        return skillFrequency;
    }
}
