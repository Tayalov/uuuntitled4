package cake.base;

import cake.interfacess.Cake;

public class VaniCake implements Cake {
    private double cost;
    private String description;

    public VaniCake() {
        setCost(5000.0);
        setDescription("base.VaniCake");
    }

    @Override
    public double getCost() {
        return cost;
    }

    @Override
    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public void setDescription(String description) {
        this.description = description;
    }
}