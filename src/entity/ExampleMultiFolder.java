package entity;

import constants.FolderSize;

import java.util.List;

public class ExampleMultiFolder implements MultiFolder {

    private final String name;
    private final FolderSize folderSize;
    private final List<Folder> folders;

    public ExampleMultiFolder(String name, FolderSize folderSize, List<Folder> folders) {
        this.name = name;
        this.folderSize = folderSize;
        this.folders = folders;
    }

    public String getName() {
        return name;
    }

    public FolderSize getSize() {
        return folderSize;
    }

    public List<Folder> getFolders() {
        return folders;
    }

    @Override
    public String toString() {
        return "ExampleMultiFolder{" +
                "name='" + name + '\'' +
                ", folderSize=" + folderSize +
                '}';
    }
}
