package classwork.files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) throws IOException {
//        File file = new File("/Users/tilekzholdoshbek/IdeaProjects/test/src/main/java/classwork/new_data.txt");
//        File file = new File("new_data.txt");
//        System.out.println(file.exists());
//        System.out.println(file.isFile());
//        System.out.println(file.isDirectory());
//        System.out.println(file.getName());
//        System.out.println(file.getAbsolutePath());
//        System.out.println(file.length());

//        boolean created = file.createNewFile();
//        System.out.println("created : " + created);
//        boolean deleted = file.delete();
//        System.out.println("deleted : " + deleted);

//        File directory = new File("/Users/tilekzholdoshbek/IdeaProjects/test/src/main/java/classwork/lambdb");
//        File directories = new File("data/users/file_directory");
//        boolean directoryIsCreated = directory.mkdir();
//        boolean directoriesIsCreated = directory.mkdirs();
//        System.out.println(directoriesIsCreated);

//        FileWriter writer = new FileWriter("new_data.txt", true);
//        writer.write("ABABABABA");
//        writer.close();

//        try (FileWriter writer = new FileWriter("new_data.txt", true)) {
//            writer.write("\nHello again K8S!");
//            throw new RuntimeException("abc");
//        }

//        try (FileReader reader = new FileReader("new_data.txt")) {
//            int value = reader.read();
//            while (value != -1) {
//                System.out.println((char) value);
//                value = reader.read();
//            }
//        }

//        try (BufferedReader reader = new BufferedReader(new FileReader("new_data.txt"))) {
//            System.out.println(reader.readLine());
//            System.out.println(reader.readLine());
//            System.out.println(reader.readLine());
//        }
//
//        try (BufferedWriter writer = new BufferedWriter(new FileWriter("new_data.txt", true))) {
//            writer.write("Salam");
//            writer.newLine();
//            writer.write("Bishkek");
//            writer.flush();
//        }

//        try (FileInputStream input = new FileInputStream("img.jpg")) {
//            int val = input.read();
//            System.out.println(val);
//        }
//
//        try (FileOutputStream output = new FileOutputStream("copy.jpg")) {
//            output.write(65);
//        }

//        try (
//                FileInputStream input = new FileInputStream("img.jpg");
//                FileOutputStream output = new FileOutputStream("copy.jpg")
//        ) {
//            byte[] buffer = new byte[8192];
//            int bytesRead = input.read(buffer);
//            while (bytesRead != -1) {
//                output.write(buffer, 0, bytesRead);
//                bytesRead = input.read(buffer);
//            }
////            int value = input.read();
////            while (value != -1) {
////                output.write(value);
////                value = input.read();
////            }
//        }

//        Path path = Path.of("abc.txt");
//        System.out.println(Files.exists(path));
//        Path newFilePath = Files.createFile(path);
//        System.out.println(Files.exists(newFilePath));

//        Files.writeString(
//                path,
//                "Hello java"
//        );
//        System.out.println(Files.readString(path));

//        List<String> lines = Files.readAllLines(path);
//        for (String line : lines) {
//            System.out.println(line);
//        }

//        Stream<String> lines = Files.lines(path);
//        lines.filter(line -> !line.isBlank())
//                .forEach(line -> System.out.println(line));
//        lines.close();

//        List<String> lines = List.of("Java", "Spring", "ClickHouse");
//        Files.write(path, lines);

//        Files.copy(path, Path.of("data", "users", "2026", "backup.txt"), StandardCopyOption.REPLACE_EXISTING);

//        Files.move(path, Path.of("new.txt"));

//        Files.delete(Path.of("new.txt"));
//        boolean deleted = Files.deleteIfExists(Path.of("data.txt"));
//        System.out.println(deleted);
//
//        System.out.println(Files.size(Path.of("copy.jpg")));

//        Path directories = Path.of(
//                "data", "users", "2026"
//        );
//        Files.createDirectories(directories);

        Path path = Path.of("notes.txt");
        Files.createFile(path);
        Files.write(path, List.of("FirstLine", "Second line", "Third line"));
        try (Stream<String> lines = Files.lines(path)) {
            lines.forEach(System.out::println);
        }
    }
}
