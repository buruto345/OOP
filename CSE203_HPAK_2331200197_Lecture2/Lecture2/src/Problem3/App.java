package Problem3;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double ftemp = sc.nextDouble();
        Temperature temperature = new Temperature(ftemp);
        System.out.println();
        temperature.getFahrenheit();
        temperature.getCelsius();
        System.out.println(temperature);
    }
}
