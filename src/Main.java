import constants.FolderSize;
import entity.ExampleFolder;
import entity.ExampleMultiFolder;
import entity.Folder;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Folder> subFolders = List.of(
                new ExampleFolder("Name1", FolderSize.SMALL)
                , new ExampleFolder("Name2", FolderSize.MEDIUM)
                , new ExampleFolder("Name3", FolderSize.LARGE)
        );

        List<Folder> rootFolder = List.of(
                new ExampleFolder("Name4", FolderSize.SMALL)
                , new ExampleMultiFolder("Name1", FolderSize.LARGE, subFolders)
        );

        FileCabinet fileCabinet = new FileCabinet(rootFolder);

        System.out.println("Find by Name on one lvl of a folder: " + fileCabinet.findFolderByName("Name1"));
        System.out.println("Find by Name (including nested folders): " + fileCabinet.findAllFoldersByName("Name1"));
        System.out.println("Find by Size: " + fileCabinet.findFoldersBySize(FolderSize.SMALL));
        System.out.println("Number of folders: " + fileCabinet.count());
    }
}