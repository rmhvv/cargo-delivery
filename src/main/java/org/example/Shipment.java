package org.example;

import java.util.List;

public final class Shipment {
    private final List<Parcel> parcels;

    public Shipment(List<Parcel> parcels) {
        this.parcels = parcels;
    }

    public double totalActualWeightKg() {
        double totalWeightKg = 0.0;
        for (Parcel parcel : parcels) {
            totalWeightKg += parcel.getActualWeightKg();
        }

        return totalWeightKg;
    }

    public double totalVolumeInCubicMeters() {
        double totalVolumeMeters = 0.0;
        for (Parcel parcel : parcels) {
            totalVolumeMeters += parcel.volumeInCubicMeters();
        }

        return totalVolumeMeters;
    }

    public boolean hasSingleProductType() {
        if (parcels == null || parcels.isEmpty()) {
            return false;
        }

        Parcel firstParcel = parcels.getFirst();
        if (firstParcel == null || firstParcel.getProductType() == null) {
            return false;
        }

        ProductType expectedType = firstParcel.getProductType();

        for (Parcel parcel : parcels) {
            if (parcel == null || parcel.getProductType() != expectedType) {
                return false;
            }
        }

        return true;
    }
}