class ThreadCounter extends Thread{

    private int counter;

    public void run(){

        for(int i=0;i<100;i++){
            // System.out.println("Hi");
            this.counter=100;
        }
    }

    public int getCounter() {
        return counter;
    }



    public void setCounter(int counter) {
        this.counter = counter;
    }    
}

class Main{
    public static void main(String[] args) throws InterruptedException {
        //stem.out.println("Hello");
        
        ThreadCounter a = new ThreadCounter();
        a.setCounter(1);    

        a.start();
                
        a.join();

        int counter = a.getCounter();
        System.out.println("Counter is " +counter);

//********************Runnable******************************* */

        NormalCounter nc = new NormalCounter();

        Runnable obj1 = () -> {
            
            for (int i=0;i<100;i++){
            //    System.err.println("Hi");
                nc.increament();            
            }
        };
        Runnable obj2 = () -> {
            for (int i=0;i<100;i++){
               
        //        System.err.println("Hello");
                nc.increament();
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println("Counter is " +nc.getCounter());

    }
}


class NormalCounter {
    private int counter;

    public int getCounter() {
        return counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public int increament(){
        return ++this.counter;
    }
}