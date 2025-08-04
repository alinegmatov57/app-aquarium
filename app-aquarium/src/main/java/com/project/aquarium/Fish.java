package com.project.aquarium;

import lombok.Data;

import java.util.Random;

@Data
public class Fish implements Runnable {

    private boolean isAlive;
    private String name;
    private long lifeDuration;
    private long birthTime;
    private boolean male;
    private boolean adult;
    private String fatherName="";
    private static final Random rand = new Random();

    private int x;
    private int y;
    private int z;

    public Fish() {
        this.lifeDuration = rand.nextLong(50000, 100000); // umr 5-10 sekund oralig‘ida
        this.birthTime = System.currentTimeMillis();
        this.male = rand.nextBoolean();
        this.adult = false;
        this.isAlive = true;

        this.x = rand.nextInt(Aquarium.LENGTH);
        this.y = rand.nextInt(Aquarium.HEIGHT);
        this.z = rand.nextInt(Aquarium.WIDTH);

        System.out.println(Thread.currentThread().getName() + " yaratildi ("
                + (male ? "erkak" : "urg'ochi") + "), hayot davomiyligi: " + lifeDuration + "ms");
    }

    @Override
    public void run() {
        while (isAlive) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " to'xtatildi.");
                break;
            }

            x = rand.nextInt(Aquarium.LENGTH);
            y = rand.nextInt(Aquarium.HEIGHT);
            z = rand.nextInt(Aquarium.WIDTH);

            System.out.println(Thread.currentThread().getName() + " harakatlandi: (" + x + ", " + y + ", " + z + ")");

            long currentTime = System.currentTimeMillis();
            long livedTime = currentTime - birthTime;

            if (!adult && livedTime >= lifeDuration / 5) {
                adult = true;
                System.out.println(Thread.currentThread().getName() + " endi ADULT bo‘ldi!");
            }
            Aquarium.breed(this);

            if (livedTime >= lifeDuration) {
                isAlive = false;
                System.out.println(Thread.currentThread().getName() + " O‘LDI.");
            }
        }
    }
}
