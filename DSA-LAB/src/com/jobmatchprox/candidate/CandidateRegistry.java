package com.jobmatchprox.candidate;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.model.Candidate;


public class CandidateRegistry {
    private final CustomLinkedList<Candidate> candidates;

    public CandidateRegistry() {
        this.candidates = new CustomLinkedList<>();
    }

    public void addCandidate(Candidate candidate) {
        if (candidate != null) {
            candidates.add(candidate);
        }
    }

   
    public CustomLinkedList<Candidate> getAllCandidates() {
        return candidates;
    }

        public Candidate findCandidateById(int id) {
        for (Candidate candidate : candidates) {
            if (candidate.getId() == id) {
                return candidate;
            }
        }
        return null;
    }
}
