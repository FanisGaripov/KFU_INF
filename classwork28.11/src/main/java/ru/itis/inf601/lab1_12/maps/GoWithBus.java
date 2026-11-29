package ru.itis.inf601.lab1_12.maps;

public class GoWithBus implements IMapSystem {
    @Override
    public RouteData calcWay(String start, String end) {
        return new RouteData(46, 45);
    }
}
