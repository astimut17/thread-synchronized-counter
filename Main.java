class Contor {
    private int valoare = 7;

    public synchronized void increment() {
        valoare++;
    }

    public synchronized void decrement() {
        valoare--;
    }

    public int getValoare() {
        return valoare;
    }
}

class T implements Runnable {
    private Contor contor;

    public T(Contor contor) {
        this.contor = contor;
    }

    public void run() {
        for (int i = 0; i < 50; i++) {
            contor.increment();
            contor.decrement();
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Contor contor = new Contor();

        Thread t1 = new Thread(new T(contor));
        Thread t2 = new Thread(new T(contor));
        Thread t3 = new Thread(new T(contor));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Valoarea finală: " + contor.getValoare());
    }
}