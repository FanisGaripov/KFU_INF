package ru.itis.inf601.lab1_12.maps;

public class GoWithWalk implements IMapSystem {
    @Override
    public RouteData calcWay(String start, String end) {
        return new RouteData(0, 90);
    }
}
