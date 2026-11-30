package com.pluralsight.finance;

import java.util.ArrayList;

public class portfolio {
    String name;
    String owner;
    ArrayList<Valuable> assets;

    public portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
    }

    public void add(Valuable asset) {
        assets.add(asset);
    }

    public double getValue() {
        double value = 0;
        for (Valuable asset : assets) {
            value += asset.getValue();
        }
        return value;
    }
}
