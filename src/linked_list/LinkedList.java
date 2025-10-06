package linked_list;

public class LinkedList<T> {
    private Node<T> head;

    public LinkedList() {
        this.head = null;
    }

    // Duyệt danh sách
    public void traverse() {
        Node<T> tmp = head;
        while (tmp != null) {
            System.out.println(tmp.getData());
            tmp = tmp.getNext();
        }
    }

    // Thêm đầu
    public void addFirst(T item) {
        Node<T> newNode = new Node<>(item, head);
        head = newNode;
    }

    // Thêm cuối
    public void addLast(T item) {
        Node<T> newNode = new Node<>(item, null);
        if (head == null) {
            head = newNode;
            return;
        }

        Node<T> tmp = head;
        while (tmp.getNext() != null) {
            tmp = tmp.getNext();
        }
        tmp.setNext(newNode);
    }

    // Chèn sau một key
    public void insertAfter(T key, T toInsert) {
        Node<T> tmp = head;
        while (tmp != null && !tmp.getData().equals(key)) {
            tmp = tmp.getNext();
        }

        if (tmp != null) {
            Node<T> newNode = new Node<>(toInsert, tmp.getNext());
            tmp.setNext(newNode);
        }
    }

    // Xóa một phần tử
    public void remove(T key) {
        if (head == null)
            throw new RuntimeException("List is empty!");

        if (head.getData().equals(key)) {
            head = head.getNext();
            return;
        }

        Node<T> prev = null;
        Node<T> curr = head;
        while (curr != null && !curr.getData().equals(key)) {
            prev = curr;
            curr = curr.getNext();
        }

        if (curr == null)
            throw new RuntimeException("Item not found!");
        else
            prev.setNext(curr.getNext());
    }

    // Tìm kiếm
    public boolean findItem(T item) {
        Node<T> tmp = head;
        while (tmp != null) {
            if (tmp.getData().equals(item))
                return true;
            tmp = tmp.getNext();
        }
        return false;
    }

    public Node<T> getHead() {
        return head;
    }

    public void setHead(Node<T> head) {
        this.head = head;
    }
}
