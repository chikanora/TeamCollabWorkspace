package services;

import models.User;

public class AuthService
{
    public boolean checkLogin(User user)
    {
        if (!user.isLoggedIn())
        {
            System.out.println("Error: " + user.getName() + " must log in.");
            return false;
        }

        return true;
    }
}
