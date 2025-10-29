package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Asset> assets = new ArrayList<>();

        assets.add(new House("My House" , "2022-06-15" , 350000 , "2342 Hover Rd" , 1 , 2500 , 5000));

        assets.add(new House("Vacation Home", "2019-12-24", 15000 , "713 Ocean blvd" , 2 , 1200 , 2000  ));

        assets.add(new Vehicle("Kenya's Truck" , "2019-03-22" , 21000 , "Toyota Tundra" , 2017, 96000));

        assets.add(new Vehicle("Kenya's Work Truck" , "2024-07-29" , 19000,"Chevrolet Silverado 1500", 2020 , 11000 ));

    for (Asset asset : assets) {
        System.out.println("--------------------");
        System.out.println("Description: " + asset.getDescription());
        System.out.println("Date Acquired: " + asset.getDateAcquired());
        System.out.println("Original Cost: " + asset.getOriginalCost());
        System.out.println("Current Value: " + asset.getValue());

        if (asset instanceof House) {
            House h = (House) asset;
            System.out.println("Address: " + h.getAddress());
        }
        else if (asset instanceof Vehicle){
            Vehicle v = (Vehicle) asset;
            System.out.println("Vehicle: " + v.getYear() + " " + v.getMakeModel());
        }
    }
    }
}
