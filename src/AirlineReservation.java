/*
* Thread senkranizasyonu konusunda uçak rezarvasyon sistemi
*/
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.Semaphore;

public class AirlineReservation {
    private static final int koltuksayisi = 10;
    private static boolean[] koltuk = new boolean[koltuksayisi];
    static int readerCount = 0;
    static Semaphore writeSemaphore = new Semaphore(1);
    static Semaphore readSemaphore = new Semaphore(3);
    public static void main(String[] args) throws InterruptedException {
        Thread[] readThreads = new Thread[4];
        Thread[] writeThreads = new Thread[4];
        readThreads[0] = new Thread(new QueryReservation(koltuk, 1));
        readThreads[0].start();
        readThreads[1] = new Thread(new QueryReservation(koltuk, 2));
        readThreads[1].start();
        writeThreads[0] = new Thread(new MakeReservation(koltuk, 1, 5));
        writeThreads[0].start();
        readThreads[2] = new Thread(new QueryReservation(koltuk, 3));
        readThreads[2].start();
        writeThreads[1] = new Thread(new MakeReservation(koltuk, 2, 5));
        writeThreads[1].start();
        readThreads[3] = new Thread(new QueryReservation(koltuk, 4));
        readThreads[3].start();
        writeThreads[2] = new Thread(new CancelReservation(koltuk, 3, 5));
        writeThreads[2].start();
        writeThreads[3] = new Thread(new MakeReservation(koltuk, 4, 5));
        writeThreads[3].start();
        for (Thread thread : readThreads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        for (Thread thread : writeThreads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class QueryReservation implements Runnable {
    private boolean[] koltuk;
    private int user;

    public QueryReservation(boolean[] koltuk, int user) {
        this.koltuk = koltuk;
        this.user = user;
    }

    @Override
    public void run() {
        try {
            AirlineReservation.readSemaphore.acquire();
            synchronized (AirlineReservation.class) {
                AirlineReservation.readerCount++;
                if (AirlineReservation.readerCount == 1) {
                    AirlineReservation.writeSemaphore.acquire();
                }
            }

            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SSS");
            System.out.println("Time: " + sdf.format(new Date()));
            System.out.println("Reader" + (user) + " looks for available seats. State of the seats are :");
            for (int i = 0; i < koltuk.length; i++) {
                if (!koltuk[i]) {
                    System.out.print("Seat No " + (i + 1) + "  : " + " 0  ");
                } else {
                    System.out.print("Seat No " + (i + 1) + "  : " + " 1  ");
                }
            }
            System.out.println();
        }catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            synchronized (AirlineReservation.class){
                AirlineReservation.readerCount--;
                if(AirlineReservation.readerCount==0){
                    AirlineReservation.writeSemaphore.release();
                    for (int i=0;i<3;i++){
                        AirlineReservation.readSemaphore.release();
                    }
                }
            }

        }
    }
}

class MakeReservation implements Runnable {
    private boolean[] koltuk;
    private int user;
    private int reserveKoltuk;
    public MakeReservation(boolean[] koltuk, int user,int reserveKoltuk) {
        this.koltuk = koltuk;
        this.user = user;
        this.reserveKoltuk = reserveKoltuk-1;
    }

    @Override
    public void run() {
        try {
            AirlineReservation.writeSemaphore.acquire();
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SSS");
            System.out.println("Time: " + sdf.format(new Date()));
            System.out.println("Writer"+user+ " tries to book the seat "+(reserveKoltuk+1));
            if(!koltuk[reserveKoltuk]){
                System.out.println("Time: " + sdf.format(new Date()));
                System.out.println("Writer"+user+" booked seat number "+(reserveKoltuk+1)+" succesfully");
                koltuk[reserveKoltuk] = true;
            }
            else{
                System.out.println("Time: " + sdf.format(new Date()));
                System.out.println("Writer"+user+" could not booked seat number "+(reserveKoltuk+1)+" since it has been already booked");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally {
            AirlineReservation.writeSemaphore.release();
        }
    }
}
class CancelReservation implements Runnable {
    private boolean[] koltuk;
    private int user;
    private int reserveKoltuk;
    public CancelReservation(boolean[] koltuk, int user,int reserveKoltuk) {
        this.koltuk = koltuk;
        this.user = user;
        this.reserveKoltuk = reserveKoltuk-1;
    }

    @Override
    public void run() {
        try {
            AirlineReservation.writeSemaphore.acquire();
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SSS");
            System.out.println("Time: " + sdf.format(new Date()));
            System.out.println("Writer"+user+ " tries to cancel the seat "+(reserveKoltuk+1));
            if(koltuk[reserveKoltuk]){
                System.out.println("Time: " + sdf.format(new Date()));
                System.out.println("Writer"+user+" canceled seat number "+(reserveKoltuk+1)+" succesfully");
                koltuk[reserveKoltuk] = false;
            }
            else{
                System.out.println("Time: " + sdf.format(new Date()));
                System.out.println("Writer"+user+" could not canceled seat number "+(reserveKoltuk+1)+" since it has been already canceled");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally {
            AirlineReservation.writeSemaphore.release();
        }
    }
}