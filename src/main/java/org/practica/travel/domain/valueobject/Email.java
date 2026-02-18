package org.practica.travel.domain.valueobject;

import org.practica.travel.domain.exception.InvalidArgumentException;

import java.util.Objects;
import java.util.regex.Pattern;

public final class Email {

    private static final Pattern REGEX_EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private final String value;

    public Email(String value) {
        this.value = value;
    }

    public static Email of(String value) {
        if (value == null){
            throw new InvalidArgumentException("Email value cannot be null");
        }

        if(!REGEX_EMAIL.matcher(value).matches()){
            throw new InvalidArgumentException("Invalid email address");
        }
        return new Email(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Email email)) return false;
        Email e = (Email) o;
        return e.value.equals(value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getValue());
    }
}
