package Problem5;
import java.util.HashMap;
import java.util.Map;

import Problem6.*;
import Problem4.*;

public class CourseGrade implements IAnalyzable {
    private Map<String, Score> scoreTable;
    private CourseStatus status;

    public CourseGrade() {
        this.scoreTable = new HashMap<>();
        this.status = CourseStatus.FAIL;
    }

    public void setLab(GradeActivity grade) {
        Score score1 = new Score(grade.getScored(), grade.getGrade(grade.getScored()));
        scoreTable.put("Lab", score1);
    }

    public void setEssay(Essay essay) {
        Score score2 = new Score(essay.totalPoint(),essay.getGrade(essay.totalPoint()));
        scoreTable.put("Essay", score2);
    }

    public void setFinalExam(FinalExam finalExam) {
        Score score3 = new Score(finalExam.getScored(), finalExam.getGrade(finalExam.getScored()));
        scoreTable.put("Final Exam", score3);
    }

    public void setPassFailExam(PassFailExam exam) {
        Score score4 = new Score(exam.getScored(), exam.getGrade(exam.getScored()));
        scoreTable.put("Pass Fail Exam", score4);
        if (exam.getScored() >= 70) {
            this.status = CourseStatus.PASS;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Score> entry : scoreTable.entrySet()) {
            sb.append(entry.getKey()).append(" ").
            append(entry.getValue().score).append(" ").
            append(entry.getValue().grade).append("\n");
        }
        return sb.toString();
    }

    @Override
    public double getAverage() {
        int totalScore = 0;
        for (Map.Entry<String, Score> entry : scoreTable.entrySet()) {
            totalScore += entry.getValue().score;
        }
        return totalScore / 4;
    }

    @Override
    public double getHighest() {
        double maxScore = -1;
        for (Map.Entry<String, Score> entry : scoreTable.entrySet()) {
            maxScore = Math.max(maxScore, entry.getValue().score);
        }
        return maxScore;
    }

    @Override
    public double getLowest() {
        double minScore = 101;
        for (Map.Entry<String, Score> entry : scoreTable.entrySet()) {
            minScore = Math.min(minScore, entry.getValue().score);
        }
        return minScore;
    }
    
}

