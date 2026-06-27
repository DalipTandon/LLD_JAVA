package StrategyPattern;
import StrategyPattern.Strategy.OffRoadStrategy;
public class OffRoadVehicle extends Vehicle{
    OffRoadVehicle(){
        super(new OffRoadStrategy());
    }
}
