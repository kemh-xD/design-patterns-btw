package models;

import services.Impl.FlyWithWings;
import services.Impl.Quack;

public class MallardDuck extends Duck {

    public MallardDuck() {
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }


    @Override
    public void dispaly() {
        System.out.println("I am a real Mallard Duck");

    }
}
