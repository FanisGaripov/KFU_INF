package ru.itis.inf601.lab1_12.maps;

public class GoWithTaxi implements IMapSystem {
    @Override
    public RouteData calcWay(String start, String end) {
        return new RouteData(300, 20);
    }
}
