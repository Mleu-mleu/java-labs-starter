package edu.course.lab05;

import java.util.ArrayList;
import java.util.List;

public final class CsvLineParser {

    private CsvLineParser() {
    }

    public static List<String> parseLine(String line, char delimiter) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    currentField.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (ch == delimiter && !inQuotes) {

                fields.add(currentField.toString());
                currentField.setLength(0);
            } else {
                currentField.append(ch);
            }
        }

        if (inQuotes) {
            throw new IllegalArgumentException("Unclosed double quote in line");
        }

        fields.add(currentField.toString());
        return fields;
    }
}
