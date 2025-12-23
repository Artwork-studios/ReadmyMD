
package com.artworkStudios.ReadmyMD;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class basicIO {
    // Folder where all markdown files are stored
    private final Path folder = Paths.get("markdowns");

    // Constructor: make sure folder exists
    public basicIO() throws IOException {
        if (!Files.exists(folder)) { // if folder doesn't exist
            Files.createDirectories(folder); // create it
        }
    }

    // Save markdown content to a file
    public void save(String filename, String content) throws IOException {
        // Adds ".md" extension automatically
        Files.writeString(folder.resolve(filename + ".md"), content);
    }

    // Load markdown content from a file
    public String load(String filename) throws IOException {
        return Files.readString(folder.resolve(filename + ".md"));
    }

    // List all markdown filenames in the folder
    public List<String> listAllFiles() throws IOException {
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(folder, "*.md")) {
            // Convert Path objects to String filenames
            return StreamSupport.stream(stream.spliterator(), false)
                                .map(Path::getFileName) // get just the filename
                                .map(Path::toString)    // convert to string
                                .collect(Collectors.toList());
        }
    }
}

