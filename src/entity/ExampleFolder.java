package entity;

import constants.FolderSize;

public class ExampleFolder implements Folder {

    private final String name;
    private final FolderSize folderSize;

    public ExampleFolder(String name, FolderSize folderSize) {
        this.name = name;
        this.folderSize = folderSize;
    }

    public String getName() {
        return name;
    }

    public FolderSize getSize() {
        return folderSize;
    }

    @Override
    public String toString() {
        return "ExampleFolder{" +
                "name='" + name + '\'' +
                ", folderSize=" + folderSize +
                '}';
    }
}
