package threads;

import java.util.concurrent.atomic.AtomicBoolean;

public class niggerThread {
    public static void main(String[] args) throws InterruptedException {
        Bavlna bavlna = new Bavlna(0);
        AtomicBoolean done = new AtomicBoolean(false);
        Runnable nigger = () -> {
            try {
                long time = (long) (Math.random()*10000);
                System.out.println("\n" + Thread.currentThread().getName() + " Sbírám bavlnu " + time);
                Thread.sleep(time);
                
                int sesbirano = (int) (Math.random()*1000);
                System.out.println("\n" + Thread.currentThread().getName() + ": Sem to sesbíral " + sesbirano + "g");
                bavlna.addBavlna(sesbirano);
                
                bavlna.print();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Runnable slaver = () -> {
            try {
                System.out.println("\nMakat!!");
                Thread ng1 = new Thread(nigger, "Nigger1");
                Thread ng2 = new Thread(nigger, "Nigger2");
                Thread ng3 = new Thread(nigger, "Nigger3");
                Thread ng4 = new Thread(nigger, "Nigger4");

                ng1.start();
                ng2.start();
                ng3.start();
                ng4.start();

                System.out.println("\nNegři makaj");


                ng1.join();
                

                ng2.join();
                

                ng3.join();
                

                ng4.join();
                
                
                done.set(true);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Thread plantaz = new Thread(slaver, "Slaver");
        plantaz.start();

        int j = 0;
        while (!done.get()) {
            System.out.print("\rCekam " + j);
            j++;
            Thread.sleep(100);

        }

        System.out.println("\nHotovo");
    }
}

class Bavlna{
    int bavlna;


    public Bavlna(int bavlna) {
        this.bavlna = bavlna;
    }

    public synchronized int getBavlna() {
        return bavlna;
    }

    public synchronized void addBavlna(int bavlna) {
        this.bavlna += bavlna;
    }
    
    public void print(){
        System.out.println("\nMáme " + bavlna + "g bavlny");
    }
}