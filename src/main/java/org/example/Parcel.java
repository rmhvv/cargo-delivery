package org.example;

public final class Parcel {

    private final int lengthCm;
    private final int widthCm;
    private final int heightCm;
    private final double actualWeightKg;
    private final ProductType productType;

    public Parcel(int lengthCm, int widthCm, int heightCm, double actualWeightKg, ProductType productType) {
        if (lengthCm <= 0 || widthCm <= 0 || heightCm <= 0 || actualWeightKg <= 0) {
            throw new IllegalArgumentException("Все размеры должны быть больше нуля");
        }

        this.lengthCm = lengthCm;
        this.widthCm = widthCm;
        this.heightCm = heightCm;
        this.actualWeightKg = actualWeightKg;
        this.productType = productType;
    }

    public int getLengthCm() {
        return lengthCm;
    }

    public int getWidthCm() {
        return widthCm;
    }

    public int getHeightCm() {
        return heightCm;
    }

    public double getActualWeightKg() {
        return  actualWeightKg;
    }

    public ProductType getProductType() {
        return productType;
    }

    public double volumeInCubicMeters() {
        double volumeInCubicCentimeters = (double) lengthCm * widthCm * heightCm;
        return volumeInCubicCentimeters / 1_000_000;
    }

    public double volumetricWeightKg(double kilogramsPerCubicMeter) {
        return volumeInCubicMeters() * kilogramsPerCubicMeter;
    }


}





















