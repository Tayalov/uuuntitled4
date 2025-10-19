package cake.decorators;

import cake.interfacess.Cake;

public abstract class CakeDecorator implements Cake {
    protected Cake decoratedCake;

    public CakeDecorator(Cake cake) {
        this.decoratedCake = cake;
    }

    @Override
    public double getCost() {
        return decoratedCake.getCost();
    }

    @Override
    public void setCost(double cost) {
        decoratedCake.setCost(cost);
    }

    @Override
    public String getDescription() {
        return decoratedCake.getDescription();
    }

    @Override
    public void setDescription(String description) {
        decoratedCake.setDescription(description);
    }
}
