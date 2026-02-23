import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return findAllFoldersAsStream().filter(folder -> folder.getName().equals(name)).findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return findAllFoldersAsStream().filter(folder -> folder.getSize().equals(size)).toList();
    }

    @Override
    public int count() {
        return (int) findAllFoldersAsStream().count();
    }

    private Stream<Folder> findAllFoldersAsStream() {
        return folders.stream()
                .flatMap(this::flatten);
    }

    private Stream<Folder> flatten(Folder folder) {
        Stream<Folder> currentFolderStream = Stream.of(folder);

        if (folder instanceof MultiFolder) {
            Stream<Folder> childrenStream = ((MultiFolder) folder).getFolders().stream()
                    .flatMap(this::flatten);
            return Stream.concat(currentFolderStream, childrenStream);
        }

        return currentFolderStream;
    }
}
