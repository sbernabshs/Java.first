public class CircularQueue {

    private String[] arr;//kuyruktaki eleamnalrımm
    private int front;//işk elemanın indexi(çıkarıacak olan yani)
    private int rear;//son eleamının indexi((eklenecek)
    private int capacity;//max kapasite
    private int size; // kaç eleman var şu an

    public CircularQueue(int capacity) {//kuyrukoluşturululduğu an çalışır
        this.capacity = capacity;//dışardan gelen kapasiteyi kaydet
        arr = new String[capacity];//o kapasite kadar olan dizim
        front = 0;
        rear = -1;//çünkü henüz eleaman yok , eleamnları koymadan önceki hal
        size = 0;//
    }

    public boolean isEmpty() {//eleman sayısını kontrol ettim 0 ise boş kontrolü
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void enqueue(String customer) {//eleman ekleme kuyruğa

        if (isFull()) {//dolu ise çıktım bu olacak
            System.out.println("Queue Overflow! Cannot add " + customer);
            return;
        }

        rear = (rear + 1) % capacity; // mantığı wrap-around-yani sona geldiyse başa dönmeli
        arr[rear] = customer;//yeni gelen elemanı rear indexime koy
        size++;

        System.out.println(customer + " joined the queue.");
    }

    public String dequeue() {//kuyruktan çıkartma

        if (isEmpty()) {//boş mu kontrol ettim
            System.out.println("Queue Underflow! No customer to serve.");
            return null;
        }

        String served = arr[front];//boş değilse if bloğundan çıktı buraya-ilk elemanı aal
        front = (front + 1) % capacity;
        //buradaki mantığı anlamadım chatten aldım bu kısmı
        //MANTIK:capacity 5 dersem indeksler 0,1,2,3,4 olur ama front=front+1 dediğimde 5 gelir ama 5. indeks diye bir şeyim yok
        //o zaman neden front=front+1 diyorum ÇÜNKÜ queuede sıradaki eleaman geçmeliyim bu sorrunu mod işlemi ile çözüyorsun
        //öndeki elemanı sildim-şimdi sıradaki elemana geç demek istyor.
        size--;

        return served;
    }

    public String peek() {//
        if (isEmpty()) {
            return null;
        }
        return arr[front];//ilk eleamı göstersin silmeden
    }

    public void printQueue() {

        if (isEmpty()) {
            System.out.println("Queue is empty.");//düz bilgi verme bloğu sadece
            return;
        }

        System.out.print("Queue: ");

        for (int i = 0; i < size; i++) {//
            int index = (front + i) % capacity;
            System.out.print(arr[index] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        CircularQueue q = new CircularQueue(3);//kapaitesi 3 olan sıra yarattım
//ekleme satırları
        q.enqueue("Ali");
        q.enqueue("Ayse");
        q.enqueue("Mehmet");
//çıkartma satırlarım, çıkartıp front ilerler
        q.dequeue(); // Ali çıktı
        q.dequeue(); // Ayse çıktı

        q.enqueue("Zeynep"); // wrapı burada kullanırım ve boş yere ekler
        q.enqueue("Can");    //başa sarma mantığı

        q.printQueue();//finalde son hali yazdır
    }
}