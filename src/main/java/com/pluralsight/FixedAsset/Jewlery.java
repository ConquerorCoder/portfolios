package com.pluralsight.FixedAsset;


public class Jewlery extends FixedAsset{
    public Jewlery(String name, double marketValue) {
        super(name, marketValue);
    }

    @Override
    public double getValue() {
        return 0;
    }


}