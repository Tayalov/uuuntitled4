package cake.base;

import cake.interfacess.Cake;

public class Chocolate implements Cake {
    private double cost;
    private String description;

    public Chocolate() {
        setCost(10000.0);
        setDescription("base.Chocolate");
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