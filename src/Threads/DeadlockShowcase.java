package Threads;

public class DeadlockShowcase {
    public static void main(String[] args) {
        Object kamaradZlocince = new Object();
        Object rukojmi = new Object();

        Thread polda = new Thread(()->{
            synchronized (kamaradZlocince){
                System.out.println("Drzim zlocince");
                waitOneSecond();

                System.out.println("Dej mi rukojmiho");
                synchronized (rukojmi){
                    System.out.println("Povedlo se ziskat rukojmiho");
                }
            }
        });
        Thread zlocinec = new Thread(()->{
            synchronized (kamaradZlocince){
                System.out.println("Drzim rukojmiho");
                waitOneSecond();

                System.out.println("Dej mi kamose");
                synchronized (rukojmi){
                    System.out.println("Povedlo se ziskat kamose");
                }
            }
        });
    }


    public static void waitOneSecond(){
        try {
            Thread.sleep(1000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
