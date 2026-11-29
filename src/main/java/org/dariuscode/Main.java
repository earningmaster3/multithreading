package org.dariuscode;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Box box = new Box();
        Thread t1 = new Thread(()->{
            for(int i=1; i<=20; i++){
                try{
                    Thread.sleep(100);
                    box.producer(i);
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        Thread t2 = new Thread(()->{
            for(int i=1; i<=20; i++){
                try{
                    Thread.sleep(20);
                    box.consumer();
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        t1.start();
        t2.start();
    }
}

class Box    {
   private Integer item;
   private boolean flag;

   synchronized void producer (int value) throws InterruptedException {
        while(flag){
            wait();
        }
        item = value;
        flag = true;
        System.out.println("producer produces"+ item);
        notify();
    }

    synchronized void consumer() throws InterruptedException {
        while(!flag){
            wait();
        }
        System.out.println("consumer consumes"+item);
        item =null;
        flag = false;
        notify();
    }
}
