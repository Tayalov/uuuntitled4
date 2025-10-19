package cake.decorators;

import cake.interfacess.Cake;

public class SugarDecorator extends CakeDecorator {
    private double sugarCost = 1000.0;
    private String sugarLabel = ",Sugar";

    public SugarDecorator(Cake cake) {
        super(cake);
        setCost(getCost() + sugarCost);
        setDescription(getDescription() + sugarLabel);
    }
}
