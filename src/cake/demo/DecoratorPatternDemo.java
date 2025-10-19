package cake.demo;

import cake.base.VaniCake;
import cake.base.Chocolate;
import cake.interfacess.Cake;
import cake.decorators.MilkDecorator;
import cake.decorators.SugarDecorator;

public class DecoratorPatternDemo {
    public static void main(String[] args) {
        Cake cake1 = new VaniCake();
        cake1 = new MilkDecorator(cake1);
        cake1 = new SugarDecorator(cake1);
        System.out.println(cake1.getDescription() + " --> Tenge " + cake1.getCost());

        Cake cake2 = new Chocolate();
        cake2 = new MilkDecorator(cake2);
        cake2 = new SugarDecorator(cake2);
        System.out.println(cake2.getDescription() + " --> Tenge " + cake2.getCost());
    }
}