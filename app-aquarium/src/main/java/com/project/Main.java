package com.project;

import com.project.aquarium.Aquarium;
import com.project.aquarium.Fish;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int fishCount = rand.nextInt(10, 15);
        for (int i = 0; i < fishCount; i++) {
            String name="Fish-" + (i + 1);
            Fish fish = new Fish();
            fish.setName(name);
            Aquarium.fishList.add(fish);
            Thread fishThread = new Thread(fish, name);
            fishThread.start();
        }

        System.out.println("Baliqlar qo'shildi!");

        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main thread tugadi.");
    }
}
