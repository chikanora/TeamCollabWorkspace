package services;

import models.FileResource;
import models.User;
import models.Role;
import utils.AuditLogger;

import java.util.*;

public class FileService
{
    private Map<Integer, FileResource> files;
    private NotificationService notifier;

    public FileService(Map<Integer, FileResource> files, NotificationService notifier)
    {
        this.files = files;
        this.notifier = notifier;
    }

    public void renameFile(User user, int fileId, String newName, List<User> members)
    {
        if (!user.isLoggedIn())
        {
            System.out.println("Error: Please log in.");
            return;
        }

        FileResource file = files.get(fileId);
        boolean allowed = false;

        if (user.getRole() == Role.ADMIN)
        {
            allowed = true;
        }
        else if (user.getRole() == Role.EDITOR && file.getOwnerId() == user.getId())
        {
            allowed = true;
        }

        if (allowed)
        {
            file.setName(newName);
            System.out.println(user.getName() + " renamed filed to: " + newName);
            AuditLogger.log("FILE_RENAME", user.getName() + " renamed file " + fileId);
            notifier.notifyUsers(members, user, user.getName() + " renamed file.");
        }
        else
        {
            System.out.println("Permission denied for " + user.getName());
        }
    }

    public void deleteFile(User user, int fileId, List<User> members)
    {
        if (!user.isLoggedIn())
        {
            System.out.println("Error: Please log in.");
            return;
        }

        FileResource file = files.get(fileId);

        if (user.getRole() == Role.ADMIN)
        {
            files.remove(fileId);
            System.out.println("File deleted: " + file.getName());
            AuditLogger.log("FILE_DELETE", user.getName() + " deleted file " + fileId);
            notifier.notifyUsers(members, user, user.getName() + " deleted file.");
        }
        else
        {
            System.out.println("Permission denied: Only admins can delete files.");
        }
    }
}
