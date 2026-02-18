package org.practica.travel.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public class HotelId {

        private UUID id;

        private HotelId(UUID value) {
            this.id = value;
        }

        public static HotelId of(UUID value) {
            if (value == null) {
                throw new IllegalArgumentException("Value cannot be null");
            }
            return new HotelId(value);
        }

        public static HotelId generate() {
            return new HotelId(UUID.randomUUID());
        }

        public UUID getId() {
            return id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof HotelId)) return false;
            HotelId that = (HotelId) o;
            return Objects.equals(getId(), that.getId());
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(getId());
        }
    }


