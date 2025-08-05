 
 // THREADING IN JAVA ;;-- DOING MULTIPLE TASK BY CONCURRENT WAY IS CALLED MULTITHREDING 
// MULTITHREADING CAN EASILY DONE BY USING THREAD CLASS BY DEFAULT AVILABLE IN JAVA.LANG
/*

class MyThread1 extends Thread{
    @Override
    public void run(){
        int i =0;
        while(i <=1000){
            System.out.println("i'm running thred 1 + cooking .... cooking...cooking " );
            i++;
        }
        
        
    }

    
}
class  MyThread2 extends Thread{
    @Override
    public void run(){
       int i =0;
       while(i<1000){
         System.out.println("i'm thread 2 +chatting with her 😉😉😉");
         i++;
       }
    }
}
public class thread{
    public static void main (String [] args){
        MyThread1 thread1 = new MyThread1();
        MyThread2  thread2 = new MyThread2();
        thread1.start();
        thread2.start();


    }
}

*/


// using java thread by ----> RUNNABLE METHODLE ASSOCIATED WITH INTERFACE CLASS 


/*

class MyRunnableThread1 implements Runnable {
    @Override
    public void run(){
        System.out.println("running thread 1 !<<<< not a threat.............");
         System.out.println("running thread 1 !<<<< not a threat.............");
          System.out.println("running thread 1 !<<<< not a threat.............");
           System.out.println("running thread 1 !<<<< not a threat.............");
            System.out.println("running thread 1 !<<<< not a threat.............");
             System.out.println("running thread 1 !<<<< not a threat.............");
              System.out.println("running thread 1 !<<<< not a threat.............");
               System.out.println("running thread 1 !<<<< not a threat............."); 
               

               }

               }
               class MyRunnableThread2 implements Runnable{
                @Override
                public void run(){
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                    System.out.println("running thread 2 -------->>>>>>>");
                }
               }
               
               public class thread{
                public static void main(String[] args) {
                    MyRunnableThread1 bullet1 =  new MyRunnableThread1 ();
                    Thread gun1 = new Thread(bullet1);
                    MyRunnableThread2 bullet2 = new MyRunnableThread2();

                    Thread gun2 = new Thread(bullet2);
                    gun1.start();
                    gun2.start();
                }
               }
*/


// thred priorities in java -- thread prioritied is a method avilable under java.lang.thread used to set 
               // the priorites of the thread which exexute first and which execute later on//

               /*

               class MyThredHariom1 extends Thread{
                public MyThredHariom1(String name){
                    super(name);

                }
                public void run(){
                    int i = 34;
                    System.out.println("thank you"+ " " + this.getName());
                }
                public class thread{
                    public static void main(String[] args) {
                        MyThredHariom1 trx1 = new MyThredHariom1("hariom1");
                          MyThredHariom1 trx2 = new MyThredHariom1("hariom2");
                            MyThredHariom1 trx3 = new MyThredHariom1("hariom3");
                              MyThredHariom1 trx4 = new MyThredHariom1("hariom4");
                                MyThredHariom1 trx5 = new MyThredHariom1("hariom5");
                                  MyThredHariom1 trx6 = new MyThredHariom1("hariom6");
                        trx1.start();
                        trx2.start();
                        trx3.start();
                        trx4.start();
                        trx5.start();
                        trx6.start();
                        
}
                }
               }
               */
              // Custom thread class



              /*
class MyThredHariom1 extends Thread {
    public MyThredHariom1(String name) {
        super(name);  // Set the thread name
    }

    @Override
    public void run() {
        int i = 0;
        while(i<1000){
            System.out.println("Thank you, " + this.getName());
            i++;

        }
        
    }

    void setName(int MAX_PRIORITY) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}

// Main class with main method
public class thread {
    public static void main(String[] args) {
        MyThredHariom1 trx1 = new MyThredHariom1("hariom1");
        MyThredHariom1 trx2 = new MyThredHariom1("hariom2");
        MyThredHariom1 trx3 = new MyThredHariom1("hariom3");
        MyThredHariom1 trx4 = new MyThredHariom1("hariom4");
        MyThredHariom1 trx5 = new MyThredHariom1("hariom5");
        MyThredHariom1 trx6 = new MyThredHariom1("hariom6");

        trx1.start();
        trx2.start();
        trx3.start();
        trx4.start();
        trx5.start();
        trx6.start();
        trx5.setName(Thread.MAX_PRIORITY);
        trx3.setPriority(Thread.MIN_PRIORITY);
    }
}
*/


// CHECKING THE NAME OF CURRENT THREAD (MAIN METHOD THREAD)

/*
public class thread{
    public static void main (String [] args){

        System.out.println("hello world");
        System.out.println( Thread.currentThread().getName());
        Thread.currentThread().setName("hariom");
         System.out.println(Thread.currentThread().getName());
    }
}
*/

public class thread extends Thread{
    public void run(){
        System.out.println("thread demo :" + Thread.currentThread().getName());
    }
    public static void main(String[] args)
     {
        thread t1 = new thread();
        t1.start();
       // t1.setName("HARIOM");
        thread t2 = new thread();
        t2.start();
      //  t2.setName("hariom pandey ");
        System.out.println("hello world which is printed by" + " "   + Thread.currentThread().getName());
        System.out.println("");
       System.out.println(Thread.currentThread().getName());
       Thread.currentThread().setName("hshsbbs");
        
        
    }
}
