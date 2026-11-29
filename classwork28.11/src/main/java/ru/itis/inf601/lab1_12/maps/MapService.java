package ru.itis.inf601.lab1_12.maps;

public class MapService {
    private IMapSystem mapSystem;

    public MapService(IMapSystem mapSystem) {
        this.mapSystem = mapSystem;
    }

    public RouteData calc(String start, String end) {
        return mapSystem.calcWay(start, end);
    }
}
