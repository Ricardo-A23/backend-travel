package org.practica.travel.domain.model;

import org.practica.travel.domain.exception.InvalidArgumentException;
import org.practica.travel.domain.valueobject.Email;
import org.practica.travel.domain.valueobject.HotelId;
import org.practica.travel.domain.valueobject.Phone;

import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private final HotelId hotelId;
    private String name;
    private String city;
    private String state;
    private String country;
    private Email email;
    private Phone phone;
    //PENDIENTE LISTA DE HABITACIONES
    private final List<Integer> ratings;

    private Hotel(HotelId hotelId, String name, String city, String state,
                  String country, Email email, Phone phone, List<Integer> ratings) {
        this.hotelId = hotelId;
        this.name = name;
        this.city = city;
        this.state = state;
        this.country = country;
        this.email = email;
        this.phone = phone;
        this.ratings = ratings;
    }

    //PENDIENTE
    public static Hotel crear(HotelId hotelId, String name, String city, String state,
                              String country, Email email, Phone phone){
        validName(name);
        validCity(city);
        validState(state);
        validCountry(country);
        validHotelId(hotelId);
        validEmail(email);
        validPhone(phone);

        return new Hotel(hotelId, name, city, state, country, email, phone, new ArrayList<>());
    }

    //GETTERS
    public HotelId getHotelId() {return hotelId;}

    public String getName() {return name;}

    public String getCity() {return city;}

    public String getState() {return state;}

    public String getCountry() {return country;}

    public Email getEmail() {return email;}

    public Phone getPhone() {return phone;}


    //SETTER PERSONALIZADOS
    public void changeName(String name) {
        validName(name);
        this.name = name;
    }

    public void changeCity(String city) {
        validCity(city);
        this.city = city;
    }

    public void changeState(String state) {
        validState(state);
        this.state = state;
    }

    public void changeEmail(Email email) {
        validEmail(email);
        this.email = email;
    }

    public void changePhone(Phone phone) {
        validPhone(phone);
        this.phone = phone;
    }

    //METODOS
    public void addRating(int rating){
        if(rating < 1 || rating > 5){
            throw new InvalidArgumentException("Invalid rating");
        }
        ratings.add(rating);
    }

    public double calculateAverageRating(){
        return ratings.stream().mapToDouble(Integer::doubleValue).average().orElse(0.0);
    }

    /*PENDIENTE METODOS DE ROOMS
    -addRoom
    -removeRoom
    -getAvailableRoom
     */

    //VALIDACIONES
    private static void validName(String name){
        if (name == null || name.isEmpty()){
            throw new InvalidArgumentException(name);
        }
    }

    private static void validCity(String city){
        if (city == null || city.isEmpty()){
            throw new InvalidArgumentException(city);
        }
    }

    private static void validState(String state){
        if (state == null || state.isEmpty()){
            throw new InvalidArgumentException(state);
        }
    }

    private static void validCountry(String country){
        if (country == null || country.isEmpty()){
            throw new InvalidArgumentException(country);
        }
    }

    private static void validHotelId(HotelId hotelId){
        if (hotelId == null){
            throw new InvalidArgumentException("invalid hotelId");
        }
    }

    private static void validEmail(Email email){
        if (email == null){
            throw new InvalidArgumentException("invalid email");
        }
    }

    private static void validPhone(Phone phone){
        if (phone == null){
            throw new InvalidArgumentException("invalid phone");
        }
    }

}
