import constants.FolderSize;
import entity.Cabinet;
import entity.Folder;
import entity.MultiFolder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FileCabinet implements Cabinet {

    List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    /**
     * Finds folder by name (on one lvl of a folder)
     **/
    @Override
    public Optional<Folder> findFolderByName(String name) {
        if (name == null) return Optional.empty();

        return folders.stream()
                .filter(f -> f.getName().equals(name))
                .findFirst();
    }

    /**
     * Finds all folders by name (including from nested folders (all LVLs))
     **/
    public List<Folder> findAllFoldersByName(String name) {
        if(name == null) return null;

        return collectAllFoldersToList(folders).stream()
                .filter(f -> f.getName().equals(name))
                .toList();
    }

    @Override
    public List<Folder> findFoldersBySize(FolderSize folderSize) {
        return collectAllFoldersToList(folders).stream()
                .filter(f -> f.getSize() == folderSize)
                .collect(Collectors.toList());
    }

    @Override
    public int count() {
        return collectAllFoldersToList(folders).size();
    }

    /**
     * Collects all Folders (including nested ones)
     **/
    private List<Folder> collectAllFoldersToList(List<Folder> folders) {
        List<Folder> resultList = new ArrayList<>();

        for (Folder folder : folders) {
            resultList.add(folder);
            if (folder instanceof MultiFolder multiFolder) {
                resultList.addAll(collectAllFoldersToList(multiFolder.getFolders()));
            }
        }
        return resultList;
    }
}
