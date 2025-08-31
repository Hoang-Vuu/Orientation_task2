import java.util.*;

class Event implements Comparable<Event> {
    private final String name;
    private final int time;

    public Event(String name, int time) {
        this.name = name;
        this.time = time;
    }

    public int getTime() {
        return time;
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Event other) {
        return Integer.compare(this.time, other.time);
    }

    @Override
    public String toString() {
        return name + " " + time;
    }
}

class EventList {
    private final PriorityQueue<Event> pq;

    public EventList() {
        pq = new PriorityQueue<>();
    }

    public void add(Event e) {
        pq.add(e);
    }

    public Event getNext() {
        return pq.poll();  // removes and returns the earliest event
    }

    public boolean isEmpty() {
        return pq.isEmpty();
    }

    public void printOrdered() {
        List<Event> ordered = new ArrayList<>(pq);
        ordered.sort(Comparator.naturalOrder());
        for (Event e : ordered) {
            System.out.println(e);
        }
    }
}
