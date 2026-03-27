import java.util.LinkedList;
import java.util.Queue;

public class SupermarketQueue {
    public static void main(String[] args) {

        // Kuyruk oluşturmak için ve stringimin içine elemanlarımı ekleyeceğim-L.listemle kuyruğu arka planda tutuşum
        Queue<String> customers = new LinkedList<>();

        //kuyruk şöyle gibi-ali--ayse-mehmet-zeynep-can
        customers.add("Ali");
        customers.add("Ayse");
        customers.add("Mehmet");
        customers.add("Zeynep");
        customers.add("Can");
//add aslında enqueue işlemi yaptım

        System.out.println("Queue: " + customers);

       //ilk müşteriyi gösterir ama silmez-peek sadece gösteriri dequeue değil
        System.out.println("Next customer: " + customers.peek());

        //
        while (!customers.isEmpty()) {//meali boş değilse devam et demek
            System.out.println(customers.poll() + " served.");//poll ile hem ilk müşt. getirdim hem sildim
            System.out.println("Queue: " + customers);
            //finalde ali-ayse-mehmet-zeynep-can
            //ayse-mehmet-seynep-can
            //mehmet-seynep-can diye azalarak gider---queue boş olunca while durur
        }
    }
}