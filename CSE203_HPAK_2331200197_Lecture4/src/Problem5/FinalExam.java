package Problem5;
import Problem4.GradeActivity;
public class FinalExam extends GradeActivity {
    private int correctQuestion;
    public FinalExam( int correctQuestion) {
        this.correctQuestion = correctQuestion;
    }
    
    public int getCorrectQuestion() {
        return correctQuestion;
    }
    
    public void setCorrectQuestion(int correctQuestion) {
        this.correctQuestion = correctQuestion;
    }
    @Override
    public double getScored () {
        return this.correctQuestion*2;
    }
    
}
