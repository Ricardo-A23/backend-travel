package org.practica.travel.domain.valueobject;

import org.practica.travel.domain.exception.InvalidArgumentException;

import java.util.Objects;
import java.util.regex.Pattern;

public final class Phone {

    private static final Pattern REGEX_PHONE = Pattern.compile("^\\d{10}$");
    private final String value;

    public Phone(String value) {
        this.value = value;
    }

    public static Phone of(String value) {
        if(value ==  null) {
            throw new InvalidArgumentException("Phone value cannot be null");
        }


        if(!REGEX_PHONE.matcher(value).matches()) {
            throw new InvalidArgumentException("Phone value is not a valid phone number");
        }

        return new Phone(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Phone phone)) return false;
        Phone p = (Phone) o;
        return value.equals(p.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getValue());
    }
}
