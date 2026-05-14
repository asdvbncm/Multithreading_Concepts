package Java8;

class Restaurant {
    private int burgers = 10;

    public synchronized void getBurger(int quantity,String name) {
        if (burgers >= quantity) {
            burgers -= quantity;
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(name + " ordered " + quantity + " burgers");
        }
        else {
            System.out.println("No Burgers.....    :  "+name);
        }
        System.out.println("Remaining : " + burgers);
    }

    public void get() {
        System.out.println(burgers);
    }
}

class MyThread extends Thread {
    private Restaurant restaurant;
    private int amount;

    MyThread(Restaurant r,int a,String name) {
        this.restaurant = r ;
        amount = a;
        setName(name);
    }

    @Override
    public void run() {
        restaurant.getBurger(amount,Thread.currentThread().getName());
    }
}

class Name {
    static void main(String[] args) {
        Restaurant r = new Restaurant();
        MyThread a1 = new MyThread(r,3,"Om");
        MyThread a2 = new MyThread(r,5,"Suraj");
        MyThread a3 = new MyThread(r,10,"Parth");
        MyThread a4 = new MyThread(r,1,"Anant");
        a1.start();
        a2.start();
        a3.start();
        a4.start();

        try {
            a1.join();
            a2.join();
            a3.join();
            a4.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Completed...");
    }
}