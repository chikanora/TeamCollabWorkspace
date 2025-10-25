package models;

public class FileResource
{
    private int id;
    private String name;
    private int ownerId;
    private boolean isFolder;

    public FileResource(int id, String name, int ownerId, boolean isFolder)
    {
        this.id = id;
        this.name = name;
        this.ownerId = ownerId;
        this.isFolder = isFolder;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int getOwnerId()
    {
        return ownerId;
    }

    public boolean isFolder()
    {
        return isFolder;
    }
}
