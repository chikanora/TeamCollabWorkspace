package utils;

import java.util.*;

public class AuditLogger
{
    private static List<Event> events = new ArrayList<>();

    public static void log(String type, String details)
    {
        Event event = new Event(type, details);
        events.add(event);
        System.out.println("[AUDIT] " + event);
    }

    public static List<Event> getEvents()
    {
        return events;
    }
}
