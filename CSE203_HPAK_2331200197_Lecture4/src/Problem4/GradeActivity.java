package Problem4;

public class GradeActivity {
    private double scored;

    public GradeActivity() {
    }

    public double getScored() {
        return scored;
    }

    public void setScored(double scored) {
        this.scored = scored;
    }

    public String getGrade(double scored) {
        if (this.scored > 100 || this.scored < 0) {
            return "Wrong Input";
        } else {
            String grade[] = { "F", "D", "D+", "C", "C+", "B", "B+", "A" };
            int point[] = { 0, 40, 50, 55, 65, 70, 80, 85, 100 };
            for (int i = 1; i < point.length; i++) {
                if (scored < point[i]) {
                    return grade[i-1];
                }
            }
        }
        return null;

    }

}
