import java.util.*;

public enum EventType {
    ARRIVAL,
    EXIT
}

class Event implements Comparable<Event> {
    private final String name;
    private final int time;
    private final EventType type;

    public Event(String name, int time, EventType type) {
        this.name = name;
        this.time = time;
        this.type = type;
    }

    public int getTime() {
        return time;
    }

    public String getName() {
        return name;
    }

    public EventType getType() {
        return type;
    }

    @Override
    public int compareTo(Event other) {
        return Integer.compare(this.time, other.time);
    }

    @Override
    public String toString() {
        return name + time + " (" + type + ")";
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
        return pq.poll();   }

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
