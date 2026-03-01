package src;

class MyLinkedList {
    private Node head;
    private int size;

    /** 
     * Node는 MyLinkedList의 내부 부품 — 외부에서 알 필요 없음
     * 익명 객체 리터럴을 지원하지 않기 때문에 private class로 구현
     */ 
    private class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) head = newNode;    
        else {
            Node current = head;

            while (current.next != null) current = current.next;

            current.next = newNode;
        }

        size++;
    }

    public void printAll() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) System.out.print(" → ");

            current = current.next;
        }

        System.out.println(" → null");
    }

    public int size() {
        return size;
    }
}

public class NestedClass {
    public static void main(String[] args) {
        /* 사용자는 Node의 존재를 몰라도 됨 */ 
        MyLinkedList myLinkedList = new MyLinkedList();

        myLinkedList.add(1);
        myLinkedList.add(2);
        myLinkedList.add(3);

        myLinkedList.printAll();

        System.out.println("myLinkedList size is : " + myLinkedList.size());
    }
}
