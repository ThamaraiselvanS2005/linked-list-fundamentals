public class BoundaryChecks {
    public static void main(String[] args) {
        LinkedListDemo list = new LinkedListDemo();
        list.prepend(10);
        list.prepend(20);
        list.prepend(20);
        list.reverse();
        assert list.toString().equals("10 -> 20 -> 20 -> null");
        list.prepend(5);
        assert list.toString().equals("5 -> 10 -> 20 -> 20 -> null");
        list.reverse();
        assert list.toString().equals("20 -> 20 -> 10 -> 5 -> null");
        System.out.println("Boundary checks passed.");
    }
}
