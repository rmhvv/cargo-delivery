package org.example;

import java.util.List;

import static org.example.ProductType.CLOTHING;
import static org.example.ProductType.SNEAKERS;

public class Main {
    static void main() {
        Parcel firstParcel = new Parcel(60, 40, 40, 22, SNEAKERS);
        Parcel secondParcel = new Parcel(80, 50, 50, 28, CLOTHING);

        Shipment shipment = new Shipment(List.of(firstParcel, secondParcel));
        System.out.println(shipment.hasSingleProductType());
    }
}
