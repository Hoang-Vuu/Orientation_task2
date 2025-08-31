public class Test {
    public static void main(String[] args) {
        EventList el = new EventList();

        el.add(new Event("B1", 5));
        el.add(new Event("B2", 10));
        el.add(new Event("B3", 2));
        el.add(new Event("B4", 8));

        System.out.println("All events in time order:");
        el.printOrdered();

        Event next = el.getNext();
        System.out.println("\nNext event processed: " + next);

        System.out.println("\nRemaining events in time order:");
        el.printOrdered();
    }
}