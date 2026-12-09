package com.example.analyzer;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class ResultController {

    @PostMapping("/api/analyze")
    public ResultResponse analyze(@RequestBody StudentRequest request) {
        if (request.getStudentName() == null || request.getStudentName().trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter the student's name.");
        }
        int[] marks = request.getMarks();
        if (marks == null || marks.length != 5) {
            throw new IllegalArgumentException("Please enter marks for all five subjects.");
        }

        int total = 0;
        int lowest = 100;
        int highest = 0;
        boolean passed = true;
        for (int mark : marks) {
            if (mark < 0 || mark > 100) {
                throw new IllegalArgumentException("Each mark must be between 0 and 100.");
            }
            total += mark;
            lowest = Math.min(lowest, mark);
            highest = Math.max(highest, mark);
            if (mark < 35) passed = false;
        }

        double percentage = total / 5.0;
        String grade;
        String performance;
        String feedback;
        if (!passed) {
            grade = "F";
            performance = "Needs Improvement";
            feedback = "Do not give up. Review the difficult subjects and practise a little every day.";
        } else if (percentage >= 90) {
            grade = "A+";
            performance = "Excellent";
            feedback = "Outstanding work! Keep up your excellent effort.";
        } else if (percentage >= 80) {
            grade = "A";
            performance = "Very Good";
            feedback = "Very good performance. Keep learning and aim even higher.";
        } else if (percentage >= 70) {
            grade = "B";
            performance = "Good";
            feedback = "Good work! Regular revision can help you improve further.";
        } else if (percentage >= 60) {
            grade = "C";
            performance = "Above Average";
            feedback = "Nice effort. Focus on the topics where you lost marks.";
        } else if (percentage >= 50) {
            grade = "D";
            performance = "Average";
            feedback = "You are making progress. More practice will strengthen your results.";
        } else {
            grade = "E";
            performance = "Needs More Practice";
            feedback = "Keep trying. Make a simple study plan and practise each subject.";
        }

        return new ResultResponse(request.getStudentName().trim(), total,
                String.format(Locale.US, "%.2f", percentage), grade,
                passed ? "PASS" : "FAIL", performance, feedback, highest, lowest);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(org.springframework.http.HttpStatus.BAD_REQUEST)
    public Map<String, String> handleBadRequest(IllegalArgumentException ex) {
        return Map.of("error", ex.getMessage());
    }
}
