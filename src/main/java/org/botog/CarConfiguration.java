package org.botog;

import org.botog.builder.Car;

public class CarConfiguration {

    public static void main(String[] args) {
        Car basicCar = new Car.Builder()
                .setEngine("1.5L Eco")
                .setColor("Silver")
                .build();

        Car sportsCar = new Car.Builder()
                .setEngine("V8 Turbo")
                .setTransmission("Automatic")
                .setColor("Red")
                .setInterior("Leather")
                .setSunroof(true)
                .setGPS(true)
                .build();

        Car familyCar = new Car.Builder()
                .setEngine("Hybrid 2.5L")
                .setColor("Blue")
                .setSafetyPackage(true)
                .setGPS(true)
                .build();

        System.out.println(basicCar);
        System.out.println(sportsCar);
        System.out.println(familyCar);
    }
}
