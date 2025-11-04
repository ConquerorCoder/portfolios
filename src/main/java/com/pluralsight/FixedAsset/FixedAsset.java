package com.pluralsight.FixedAsset;

import com.pluralsight.finance.Valuable;

public class FixedAsset implements Valuable {
    String name;
    double marketValue;

    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    public String getName() {
        return name;
    }

    public double getValue() {
        return this.marketValue;
    }
}