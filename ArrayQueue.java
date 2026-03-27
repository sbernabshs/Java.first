
public class ArrayQueue {

    private String[] arr;   // queue elemanlarını tutan dizi
    private int front;      // ilk elemanın indexi
    private int rear;       // son elemanın indexi

    //rear için örnek verirsem
    //su sbb buse dersem mesela rear=2 olur

    private int capacity;   // maksimum kapasite

    public ArrayQueue(int capacity) {//const.ım dışardan kuyruğun kapasitesini alabilir
        this.capacity = capacity;     // kapasiteyi ayarla---sınıfın içinfeki değişken bu
                        //capacity ise =constructor parametresidir
        //dışarıdan gelen kapasitesiteyi sınıfın değişkenine kaydediyoruz

        arr = new String[capacity];   // dizi oluşturduk ki queueyi tutsun
        front = 0;                    // ilk eleman indexi-0 şndeksine gelecek
        rear = -1;                    // çümkü henüz eleman yok--kuyruğun başındaki elemanın indeksi
    }

    //kapasite 3 diyelim   arr=[ null ,null ,null ]   front=0 rear=-1   queue boş ama hazır
    //ilk enqueue(sıraya almak) ekleyince enqueue("SU"); işlem sırasında,,,,
    //rear++ dediğimde artık 0 oluyor 0. indekse yerleştiriyor girdiğim bilgiyi rear artık=0,,
    //arr[0]="SU" oldu      dizinin tipi = [SU, null,null]
    //constructor ---kuyruğun kapasitesini ayarlar -elemanları tutacak diziyi oluşturur-


    public boolean isEmpty() {//boş olup olmadığını kontrol eder kuyruğun
        return front > rear;          // front rear'dan büyükse queue boş
    }


    public boolean isFull() {//benzer mantık dolu olup olmadığını kontrol eder
        return rear == capacity - 1;  // rear son indexe gelmişse dolu
        //rear dizinin SON indexine geldi mi? yani eğer rear son indexteyse artık yer yok demek
        //queue FULL der

    }

    public void enqueue(String customer) {
        //kuyruğa yeni müşteri  ekler

        if (isFull()) {
            //if(rear==capacity-1) de kullanabilrim ?
            //önce kuyruğu kontrol ederim dolu mu diye
            System.out.println("Queue Overflow! Cannot add " + customer);
            //Queue Overflow! Cannot add XYZ(customer name )
            return;
        }

        rear++;                       // rear ilerler
        arr[rear] = customer;         // müşteri kuyruğa eklenir

        System.out.println(customer + " joined the queue.");
    }

    public String dequeue() {

        if (isEmpty()) {
            System.out.println("Queue Underflow! No customer to serve.");
            return null;
        }

        String served = arr[front];   // ilk müşteri alınır
        front++;                      // front ilerler

        return served;
    }

    public String peek() {

        if (isEmpty()) {
            return null;
        }

        return arr[front];            // ilk elemanı göster
    }

    public void printQueue() {

        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.print("Queue (FRONT -> REAR): ");

        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        ArrayQueue queue = new ArrayQueue(3);

        queue.enqueue("Ali");
        queue.enqueue("Ayse");
        queue.enqueue("Mehmet");

        queue.printQueue();

        queue.enqueue("Zeynep"); // overflow test

        System.out.println("Next customer: " + queue.peek());

        System.out.println("Serving: " + queue.dequeue());
        System.out.println("Serving: " + queue.dequeue());
        System.out.println("Serving: " + queue.dequeue());

        queue.dequeue(); // underflow test
    }
}