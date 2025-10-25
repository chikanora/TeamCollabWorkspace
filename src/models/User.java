package models;

public class User
{
    private int id;
    private String name;
    private boolean loggedIn;
    private Role role;
    private boolean subscriptionActive;

    public User(int id, String name, boolean loggedIn, Role role, boolean subscriptionActive)
    {
        this.id = id;
        this.name = name;
        this.loggedIn = loggedIn;
        this.role = role;
        this.subscriptionActive = subscriptionActive;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public boolean isLoggedIn()
    {
        return loggedIn;
    }

    public Role getRole()
    {
        return role;
    }

    public boolean hasSubscription()
    {
        return subscriptionActive;
    }
}
