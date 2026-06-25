package com.jobmatchprox.dsa.optimization;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class ActivitySelection {

    public static class InterviewSession {
        private final String candidateName;
        private final int startTime; 
        private final int endTime;   
        public InterviewSession(String candidateName, int startTime, int endTime) {
            if (startTime >= endTime) {
                throw new IllegalArgumentException("Start time must be before end time.");
            }
            this.candidateName = candidateName;
            this.startTime = startTime;
            this.endTime = endTime;
        }

        public String getCandidateName() {
            return candidateName;
        }

        public int getStartTime() {
            return startTime;
        }

        public int getEndTime() {
            return endTime;
        }

        @Override
        public String toString() {
            return String.format("Interview with %-12s | Time: %04d - %04d", 
                candidateName, startTime, endTime);
        }
    }

    
    public static CustomLinkedList<InterviewSession> selectMaxInterviews(CustomLinkedList<InterviewSession> sessions) {
        CustomLinkedList<InterviewSession> selected = new CustomLinkedList<>();
        if (sessions == null || sessions.isEmpty()) {
            return selected;
        }

                List<InterviewSession> list = new ArrayList<>();
        for (InterviewSession session : sessions) {
            list.add(session);
        }

                list.sort(Comparator.comparingInt(InterviewSession::getEndTime));

        InterviewSession lastSelected = list.get(0);
        selected.add(lastSelected);

        for (int i = 1; i < list.size(); i++) {
            InterviewSession current = list.get(i);
            
            if (current.getStartTime() >= lastSelected.getEndTime()) {
                selected.add(current);
                lastSelected = current;
            }
        }

        return selected;
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("       ACTIVITY SELECTION: INTERVIEW SCHEDULER    ");
        System.out.println("==================================================");
        System.out.println("Time Complexity: O(N log N) - Sorting based");
        System.out.println("Space Complexity: O(N) auxiliary");
        System.out.println("==================================================");

                CustomLinkedList<InterviewSession> requests = new CustomLinkedList<>();
        requests.add(new InterviewSession("Alice Smith", 900, 1030));  
        requests.add(new InterviewSession("Bob Miller", 1000, 1100));  
        requests.add(new InterviewSession("Charlie Davis", 1030, 1200)); 
        requests.add(new InterviewSession("Diana Prince", 1100, 1300)); 
        requests.add(new InterviewSession("Ethan Hunt", 1200, 1330));   
        requests.add(new InterviewSession("Fiona Gallagher", 1300, 1400)); 
        requests.add(new InterviewSession("George Clark", 1330, 1500)); 
        requests.add(new InterviewSession("Hannah Abbott", 1430, 1600));

        System.out.println("All Interview Requests Received:");
        for (InterviewSession s : requests) {
            System.out.println("  " + s);
        }

        System.out.println("\nRunning Greedy Activity Selection...");
        CustomLinkedList<InterviewSession> schedule = selectMaxInterviews(requests);

        System.out.println("\nOptimal Interview Schedule (Maximized non-overlapping count):");
        int count = 1;
        for (InterviewSession s : schedule) {
            System.out.printf("  Slot #%d: %s\n", count++, s);
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Total Scheduled Interviews: " + schedule.size() + " out of " + requests.size());
        System.out.println("==================================================");
    }
}
