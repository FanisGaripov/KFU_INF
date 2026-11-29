package ru.itis.inf601.lab1_12.maps;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите точку отправления: ");
        String start = sc.nextLine();
        System.out.println("Введите точку назначения: ");
        String end = sc.nextLine();

        IMapSystem mapSystem = null;
        System.out.println("Введите способ движения (1 - пешком, 2 - на автобусе, 3 - на такси)");
        byte paymentSelect = sc.nextByte();
        sc.nextLine();
        if (paymentSelect == 1) {
            mapSystem = new GoWithWalk();
        }
        else if (paymentSelect == 2) {
            mapSystem = new GoWithBus();
        } else if (paymentSelect == 3) {
            mapSystem = new GoWithTaxi();
        }

        MapService mapService = new MapService(mapSystem);
        RouteData result = mapService.calc(start, end);
        System.out.println("Ваша поездка: " + result.getCost());
    }
}
