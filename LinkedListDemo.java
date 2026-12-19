import java.util.StringJoiner;

public class LinkedListDemo {
    private static class Node {
        final int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node head;

    void prepend(int value) {
        head = new Node(value, head);
    }

    void reverse() {
        Node previous = null;
        Node current = head;
        while (current != null) {
            // Save the rest of the list before changing the link.
            Node remaining = current.next;
            current.next = previous;
            previous = current;
            current = remaining;
        }
        head = previous;
    }

    @Override
    public String toString() {
        StringJoiner values = new StringJoiner(" -> ");
        for (Node node = head; node != null; node = node.next) {
            values.add(Integer.toString(node.value));
        }
        values.add("null");
        return values.toString();
    }

    public static void main(String[] args) {
        LinkedListDemo list = new LinkedListDemo();
        list.reverse();
        System.out.println(list);
        list.prepend(30);
        list.reverse();
        System.out.println(list);
        list.prepend(20);
        list.prepend(10);
        System.out.println(list);
        list.reverse();
        System.out.println(list);
        list.reverse();
        System.out.println(list);
    }
}
