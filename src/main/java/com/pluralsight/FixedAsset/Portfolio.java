package com.pluralsight.FixedAsset;


import com.pluralsight.finance.Valuable;

import java.util.ArrayList;

public class Portfolio {

    private ArrayList<Valuable> valuables = new ArrayList<>();

    public void addAsset(Valuable asset) {
        this.valuables.add(asset);
    }

    double getValue() {
        double value = 0;

        for (Valuable a: valuables) {
            value += a.getValue();
        }

        return value;
    }

}