package com.example.analyzer;

public class ResultResponse {
    private final String studentName;
    private final int total;
    private final String percentage;
    private final String grade;
    private final String result;
    private final String performance;
    private final String feedback;
    private final int highestMark;
    private final int lowestMark;

    public ResultResponse(String studentName, int total, String percentage, String grade,
                          String result, String performance, String feedback,
                          int highestMark, int lowestMark) {
        this.studentName = studentName;
        this.total = total;
        this.percentage = percentage;
        this.grade = grade;
        this.result = result;
        this.performance = performance;
        this.feedback = feedback;
        this.highestMark = highestMark;
        this.lowestMark = lowestMark;
    }
    public String getStudentName() { return studentName; }
    public int getTotal() { return total; }
    public String getPercentage() { return percentage; }
    public String getGrade() { return grade; }
    public String getResult() { return result; }
    public String getPerformance() { return performance; }
    public String getFeedback() { return feedback; }
    public int getHighestMark() { return highestMark; }
    public int getLowestMark() { return lowestMark; }
}
