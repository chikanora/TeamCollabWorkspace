package services;

import models.User;
import java.util.*;

public class NotificationService
{
    public void notifyUsers(List<User> users, User actor, String message)
    {
        for (User u : users)
        {
            // Avoid notifying actor
            if (u.getId() != actor.getId())
            {
                System.out.println("[NOTIFY To " + u.getName() + ": " + message);
            }
        }
    }
}
