package crmtheater.layer.shared.domain.enums;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

public class EnumUtils {

    public static <T, E extends Enum<E> & ValueEnum<T>> E fromValue(
            Class<E> enumClass,
            T value) {
        return Arrays.stream(enumClass.getEnumConstants())
                .filter(item -> Objects.equals(item.getValue(), value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown enum value: " + value));
    }

    public static <T, E extends Enum<E> & ValueEnum<T>> Optional<E> findByValue(
            Class<E> enumClass,
            T value) {
        return Arrays.stream(enumClass.getEnumConstants())
                .filter(item -> Objects.equals(item.getValue(), value))
                .findFirst();
    }
}
