package utils;

import java.time.*;

public class Event
{
    private String type;
    private String details;
    private LocalDateTime timestamp;

    public Event(String type, String details)
    {
        this.type = type;
        this.details = details;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString()
    {
        return "[" + timestamp + "] " + type + " - " + details;
    }
}
