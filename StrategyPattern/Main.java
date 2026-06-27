package StrategyPattern;

public class Main {
    public static void main(String[] args) {
        Vehicle ve = new SportsVehicle();
        Vehicle ve1 = new OffRoadVehicle();

        ve.drive();
        ve1.drive();
    }
}