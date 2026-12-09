package exams.threads;

import java.util.concurrent.atomic.AtomicInteger;

public class DiceRoller {
    public static void main(String[] args) {
        AtomicInteger num1 = new AtomicInteger(0);
        AtomicInteger num2 = new AtomicInteger(0);
        AtomicInteger rollCount = new AtomicInteger(0);
        
        
        
        Runnable dice1 = () -> {
          try {
              for (;;) {
                  Thread.sleep(500);
                  int roll = (int) (Math.random() * 6 + 1);
                  num1.set(roll);
                  rollCount.incrementAndGet();
              }
          } catch (Exception e) {
              e.printStackTrace();
          }
        };
        Runnable dice2 = () -> {
            try {
                for (;;) {
                    Thread.sleep(500);
                    int roll = (int) (Math.random() * 6 + 1);
                    num2.set(roll);
                    rollCount.incrementAndGet();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
        
        Thread diceA = new Thread(dice1, "Dice 1");
        Thread diceB = new Thread(dice2, "Dice 2");
        
        diceA.start();
        diceB.start();
        
        Runnable print = () -> {
            try {
                for (;;) {
                    Thread.sleep(3000);
                    System.out.println("Roll count: " + rollCount.get());
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };
        
        
        Thread printer = new Thread(print, "printer");
        
        printer.start();
        
        try {
            for (int i = 0; i < 15; i++) {
                Thread.sleep(1000);
                System.out.println(i);
            }
            diceA.interrupt();
            diceB.interrupt();
            printer.interrupt();
            diceA.join();
            diceB.join();
            printer.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("konec");
    }
}
