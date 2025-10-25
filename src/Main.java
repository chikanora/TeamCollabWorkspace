import models.FileResource;
import models.Role;
import models.User;
import services.FileService;
import services.NotificationService;
import services.ProjectService;
import utils.AuditLogger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main
{
    public static void main(String[] args)
    {
        // Simulated database
        Map<Integer, User> users = new HashMap<>();
        Map<Integer, FileResource> files = new HashMap<>();
        List<User> members = new ArrayList<>();

        // Data variable
        User alice = new User(101, "Alice", true, Role.ADMIN, true);
        User ronald = new User(102, "Ronald", true, Role.EDITOR, false);
        User john = new User(103, "John", false, Role.ADMIN, false);

        users.put(alice.getId(), alice);
        users.put(ronald.getId(), ronald);
        users.put(john.getId(), john);

        members.add(alice);
        members.add(ronald);
        members.add(john);

        // Assign files to one of the users
        files.put(301, new FileResource(301, "spec.pdf", ronald.getId(), false));

        // Initialize services
        NotificationService notifier = new NotificationService();
        FileService fileService = new FileService(files, notifier);
        ProjectService projectService = new ProjectService(notifier);

        // Simulate actions
        projectService.viewDashboard(alice, members); // Allowed
        projectService.viewDashboard(ronald, members); // Denied
        projectService.viewDashboard(john, members); // Denied & not logged in

        fileService.renameFile(ronald, 301, "spec_v2.pdf", members); // Allowed (is editor)
        fileService.renameFile(john, 301, "hack_try.pdf", members); // Denied
        fileService.deleteFile(ronald, 301, members); // Denied
        fileService.deleteFile(alice, 301, members); // Allowed (is admin)

        // Output all audit events
        System.out.println("\n=== AUDIT LOG ===");
        AuditLogger.getEvents().forEach(System.out::println);
    }
}