public class ListeYapma {

    Node head = null;
    Node tail = null;

    void ekle(int x) {
        Node eleman = new Node();
        eleman.data = x;
        eleman.next = null;

        if (head == null) {
            head = eleman;
            tail = eleman;
        } else {
            tail.next = eleman;
            tail = eleman;
        }
    }
}