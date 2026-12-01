package edu.course.lab05;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class TempDirPreparationTest {
    @TempDir
    Path tempDir;

    @Test
    void readValidNumbersFromTempFile() throws IOException{
        Path file = tempDir.resolve("valid_number.txt");
        Files.write(file, List.of("10", "20"), StandardCharsets.UTF_8);
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        assertEquals(List.of("10", "20"), lines);
        List<Integer> numbers = new ArrayList<>();
        for (String line : lines){
            numbers.add(Integer.parseInt(line));
        }
        assertEquals(List.of(10, 20), numbers);
    }

    @Test
    void badLineThrowsNumberFormatExcepion() throws IOException{
        Path file = tempDir.resolve("numbers.txt");
        Files.write(file, List.of("10", "bad", "20"), StandardCharsets.UTF_8);
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        assertThrows(NumberFormatException.class, () -> {
            for (String line : lines){
                Integer.parseInt(line);
            }
        });
    }


}
