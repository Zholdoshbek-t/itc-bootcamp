package classwork.streamapi2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FlatMap {
    public static void main(String[] args) {
        List<String> sentences = List.of(
                "Java is cool thing",
                "Stream API is very easy"
        );

        List<String> words = sentences.stream()
                .flatMap(text -> Arrays.stream(
                        text.split(" ")
                ))
                .toList();
        System.out.println(words);

        List<List<String>> groups = List.of(
                List.of("A", "B"),
                List.of("C"),
                List.of("D", "E")
        );

        Stream<List<String>> stream = groups.stream();
        Stream<Stream<String>> streamStream = groups.stream()
                .map(group -> group.stream());
        Stream<String> flatStream = groups.stream()
                .flatMap(group -> group.stream());

        List<String> all = groups.stream()
                .flatMap(
                        g -> g.stream()
                )
                .toList();
        System.out.println(all);

        IntStream.rangeClosed(1, 3)
                .forEach(n -> System.out.println(n));


    }
}
