package com.example;

import models.Duck;
import models.MallardDuck;
import models.ModelDuck;
import services.Impl.FlyRocketPowered;

public class Main {
    public static void main(String[] args) {

        Duck mallard = new MallardDuck();
        mallard.performQuack();
        mallard.performFly();

        Duck model = new ModelDuck();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered());
        model.performFly();

    }
}