package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public record CSVFileDto(String[] headers, List<String[]> rows) {
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CSVFileDto other)) {
            return false;
        }
        if (!Objects.deepEquals(this.headers, other.headers)) {
            return false;
        }
        return Objects.deepEquals(this.rows.toArray(), other.rows.toArray());
    }

    @Override
    public int hashCode() {
        int result = Arrays.hashCode(headers);
        for (String[] row : rows) {
            result = 31 * result + Arrays.hashCode(row);
        }
        return result;
    }

    @Override
    public String toString() {
        return "CSVFileDto{" + "headers=" + Arrays.toString(headers) + ", rows=" + rows.stream().map(Arrays::toString).collect(Collectors.joining(", ", "[", "]")) + '}';
    }
}
