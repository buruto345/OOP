package Problem5;
import Problem4.GradeActivity;
public class PassFailExam extends GradeActivity {
    private int correctQuestion;

    public PassFailExam(int correctQuestion) {
        this.correctQuestion = correctQuestion;
    }
    @Override
    public double getScored () {
        return this.correctQuestion*10;
    }
}
