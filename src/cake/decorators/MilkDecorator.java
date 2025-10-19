package cake.decorators;

import cake.interfacess.Cake;

public class MilkDecorator extends CakeDecorator {
    private double milkCost = 2000.0;
    private String milkLabel = ",Milk ";

    public MilkDecorator(Cake cake) {
        super(cake);
        setCost(getCost() + milkCost);
        setDescription(getDescription() + milkLabel);
    }
}