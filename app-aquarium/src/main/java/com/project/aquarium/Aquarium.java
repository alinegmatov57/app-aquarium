package com.project.aquarium;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Aquarium {
    public static final int HEIGHT;
    public static final int WIDTH;
    public static final int LENGTH;

    static {
        Random rand = new Random();
        HEIGHT = rand.nextInt(10, 20);
        WIDTH = rand.nextInt(10, 20);
        LENGTH = rand.nextInt(10, 20);
        System.out.println("Akvarium o'lchami: " + LENGTH + ", " + WIDTH + ", " + HEIGHT);
    }

    public static List<Fish> fishList = new ArrayList<>();

    public static synchronized void breed(Fish fish) {
        if (!fish.isAlive()) return;
        for (Fish fish2 : fishList) {
            if (fish == fish2 || !fish2.isAlive()) continue;
            if (isMeet(fish, fish2) && fish.isAdult() && fish2.isAdult() && fish.isMale()!=fish2.isMale()
                    && !fish.getFatherName().equals(fish2.getName())) {
                Fish newFish = new Fish();
                String fatherName=fish.getName();
                newFish.setFatherName(fatherName);
                String name="Fish- "+fishList.size()+" otasi "+fatherName;
                newFish.setName(name);
                fishList.add(newFish);
                Thread newFishThread = new Thread(newFish,name);
                newFishThread.start();
                System.out.println(fish.getName()+" bilan "+ fish2.getName()+"  uchrashdi!");
                System.out.println(newFishThread.getName()+" tug'ildi ");
//                break
            }
        }
    }

    public static boolean isMeet(Fish f1, Fish f2) {
        return Math.abs(f1.getX() - f2.getX()) <= 1 &&
                Math.abs(f1.getY() - f2.getY()) <= 1 &&
                Math.abs(f1.getZ() - f2.getZ()) <= 1;
    }

}
