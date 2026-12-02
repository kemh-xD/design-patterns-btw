package models;

import services.Impl.FlyNoWay;
import services.Impl.Quack;

public class ModelDuck extends Duck {
    public ModelDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Quack();
    }

    @Override
    public void dispaly() {
        System.out.println("I am a model duck");
    }
}
