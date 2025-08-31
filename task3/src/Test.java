package PACKAGE_NAME;

public class Test {
    public static void main(String[] args) {
        EventList el = new EventList();

        el.add(new Event("E1", 5, EventType.ARRIVAL));
        el.add(new Event("E2", 10, EventType.EXIT));
        el.add(new Event("E3", 2, EventType.ARRIVAL));
        el.add(new Event("E4", 8, EventType.EXIT));

        System.out.println("Tất cả sự kiện theo thứ tự thời gian:");
        el.printOrdered();

        Event next = el.getNext();
        System.out.println("\nSự kiện kế tiếp được xử lý: " + next);

        System.out.println("\nSự kiện còn lại theo thứ tự thời gian:");
        el.printOrdered();
    }
}
