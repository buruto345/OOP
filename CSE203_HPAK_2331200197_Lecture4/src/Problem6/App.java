package Problem6;

import Problem4.*;
import Problem5.*;
public class App {
    public static void main(String[] args) {
        CourseGrade course = new CourseGrade();

        // Lab Score
        GradeActivity labGrade = new GradeActivity();
        labGrade.setScored(60.0);
        course.setLab(labGrade);
        
        // Pass Fail Exam Score
        PassFailExam scoreExam = new PassFailExam(7);
        course.setPassFailExam(scoreExam);

        // Essay Score
        Essay scoreEssay = new Essay(10, 20, 20, 30);
        course.setEssay(scoreEssay);

        // Final Score
        FinalExam finalScore = new FinalExam(40);
        course.setFinalExam(finalScore);
        
        System.out.println(course);
        System.out.println("Average score "+Math.round(course.getAverage()));
        System.out.println("The highest score "+course.getHighest());
        System.out.println("The lowest score "+course.getLowest());
    }
}
