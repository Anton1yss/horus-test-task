# **Horus Test Task**

**ENG version of the Task:** <br>
<i>"Below is a task asking you to analyze the code below and independently implement the `findFolderByName`, `findFoldersBySize`, and `count` methods in the `FileCabinet` class, preferably avoiding code duplication and placing all logic in the `FileCabinet` class. Please take into account the `MultiFolder` interface in your analysis and implementation!" </i>

```java
interface Cabinet {
    // returns any element with the specified name
    Optional<Folder> findFolderByName(String name);

    // returns all folders of the specified size SMALL/MEDIUM/LARGE
    List<Folder> findFoldersBySize(String size);

    //returns the number of all objects forming the structure
    int count();
}

public class FileCabinet implements Cabinet {
    private List<Folder> folders;
}

interface Folder {
    String getName();
    String getSize();
}

interface MultiFolder extends Folder {
    List<Folder> getFolders();
}
