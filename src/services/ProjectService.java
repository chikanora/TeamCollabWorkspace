package services;

import models.Role;
import models.User;
import utils.AuditLogger;

import java.util.List;

public class ProjectService
{
    private NotificationService notifier;

    public ProjectService(NotificationService notifier)
    {
        this.notifier = notifier;
    }

    public void viewDashboard(User user, List<User> members)
    {
        if (!user.isLoggedIn())
        {
            System.out.println("Error: Please log in.");
            return;
        }

        if (user.getRole() == Role.ADMIN && user.hasSubscription())
        {
            System.out.println("Dashboard access granted to " + user.getName());
            AuditLogger.log("DASHBOARD_VIEW", user.getName() + " accessed dashboard.");
            notifier.notifyUsers(members, user, user.getName() + " viewed dashboard.");
        }
        else
        {
            System.out.println("Access denied: Dashbaord requires Admin with active subscription.");
        }
    }
}
