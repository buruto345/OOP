package Problem3;

public class Temperature {
    private double ftemp;
    public Temperature(double ftemp) {
        this.ftemp = ftemp;
    }
    public double getFahrenheit() {
        return ftemp;
    }
    public void setFaharenheit(double ftemp) {
        this.ftemp = ftemp;
    }
    public double getCelsius () {
        return Math.round((5.0/9.0 * (this.ftemp - 32))*100.0)/100.0; 
    }    
    public double getKelvin () {
        return Math.round((getCelsius() + 273)*100.0)/100.0;
    }
    @Override
    public String toString() {
        return "Temperature: Celsius " + getCelsius() + " and Kelvin " + getKelvin();
    }
}
