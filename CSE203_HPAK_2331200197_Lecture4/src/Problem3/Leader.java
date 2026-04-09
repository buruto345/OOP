package Problem3;

import java.time.LocalDate;

import Problem1.*;

public class Leader extends ProductionWorker {
    private int hourPaid;
    private int monthlyBonus;
    private int trainingHourRequired;
    private int trainingHourAttended;
    private TrainingHourStatus satus;

    public Leader(String name, String employeeNumber, LocalDate hireDate, int shift, double payRate, int hourPaid,
            int monthlyBonus, int trainingHourRequired, int trainingHourAttended) {
        super(name, employeeNumber, hireDate, shift, payRate);
        this.hourPaid = hourPaid;
        this.monthlyBonus = monthlyBonus;
        this.trainingHourRequired = trainingHourRequired;
        this.trainingHourAttended = trainingHourAttended;
        this.satus = TrainingHourStatus.UNCOMPLETED;
    }

    public int getHourPaid() {
        return hourPaid;
    }

    public void setHourPaid(int hourPaid) {
        this.hourPaid = hourPaid;
    }

    public int getMonthlyBonus() {
        return monthlyBonus;
    }

    public void setMonthlyBonus(int monthlyBonus) {
        this.monthlyBonus = monthlyBonus;
    }

    public int getTrainingHourRequired() {
        return trainingHourRequired;
    }

    public void setTrainingHourRequired(int trainingHourRequired) {
        this.trainingHourRequired = trainingHourRequired;
    }

    public int getTrainingHourAttended() {
        return trainingHourAttended;
    }

    public void setTrainingHourAttended(int trainingHourAttended) {
        this.trainingHourAttended = trainingHourAttended;
    }

    public TrainingHourStatus getSatus() {
        return satus;
    }

    public void updateSatus() {
        if (trainingHourRequired <= trainingHourAttended) {
            this.satus = TrainingHourStatus.COMPLETED;
        }
        this.satus = TrainingHourStatus.UNCOMPLETED;
    }

    @Override
    public String toString() {
        if (checkEmployee()) {
            return "Leader \n" + " Name " + getName() + "\n Hour Paid " + hourPaid + "\n Monthly Bonus " + monthlyBonus + "\n Training Hour Required "
                + trainingHourRequired + "\n Training Hour Attended " + trainingHourAttended + "\n Training Hour Required " + satus;
        } 
        return "You are not employee in the company"; 
    }

   


    

}
