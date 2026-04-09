package Problem4;

public class Essay extends GradeActivity {
    private int grammar;
    private int spelling;
    private int correctLength;
    private int content;
    
    public Essay(int grammar, int spelling, int correctLength, int content) {
        super();
        this.grammar = grammar;
        this.spelling = spelling;
        this.correctLength = correctLength;
        this.content = content;
    }
    public double totalPoint () {
        return this.grammar + this.content + this.correctLength + this.spelling;
    }

    @Override
    public String toString() {
        return "Essay " + getGrade(totalPoint());
    }
}
