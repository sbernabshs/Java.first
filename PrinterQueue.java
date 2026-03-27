import java.util.LinkedList;
import java.util.Queue;

public class PrinterQueue {
    public static void main(String[] args) {
//Queue oluşturdum FİFO yapısı
        Queue<String> printerQueue = new LinkedList<>();

        //kuyruğuma enqueue işlemiyle ekleme yaptım
        printerQueue.add("Document1");
        printerQueue.add("Report");
        printerQueue.add("Image");
        printerQueue.add("PDF");

        System.out.println("Print Queue: " + printerQueue);

    //döngüm -kuyurğun boş olayıyla bağlantılı
        while (!printerQueue.isEmpty()) {

            //!!!!!TEKRAR BAK-kuyruğun başındaki elemanı alır ve siler(yani aslında dequeu yapar)
            String job = printerQueue.poll();

            System.out.println(job + " is printed.");
            System.out.println("Current Queue: " + printerQueue);
            System.out.println("Remaining Queue: " + printerQueue);//kalan final görüntüsü verir
        }
    }
}