package io.names;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class NamesFileService {

    public void writeNamesToFile(Path filePath, String userListOfNames) throws IOException {
        String cleaned = userListOfNames.replaceAll("[^a-zA-Zа-яА-ЯёЁ]+", " ");
        String result = cleaned.trim().replaceAll("\\s+", " ");

        Files.writeString(
                filePath,
                result,
                StandardCharsets.UTF_8
        );
    }

    public void printNamesList(Path filePath) throws IOException {
        Reader fileReader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8);
        BufferedReader bufferedReader = new BufferedReader(fileReader);

        StringBuilder allTextBuilder = new StringBuilder();
        char[] buffer = new char[1024];
        int charsRead;

        while ((charsRead = bufferedReader.read(buffer)) != -1) {
            allTextBuilder.append(buffer, 0, charsRead);
        }

        String allNamesAsOneString = allTextBuilder.toString();
        List<String> namesList = Arrays.asList(allNamesAsOneString.split(" "));
        namesList.forEach(System.out::println);
    }
}