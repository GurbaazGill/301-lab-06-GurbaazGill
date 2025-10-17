package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    /** The name of the city */
    private String city;

    /** The name of the province */
    private String province;

    /**
     * Constructor for City
     * @param city The city name
     * @param province The province name
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name
     * @return The name of the city
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Gets the province name
     * @return The name of the province
     */
    String getProvinceName(){
        return this.province;
    }


    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City otherCity = (City) o;
        return city.equals(otherCity.city) && province.equals(otherCity.province);
    }

    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}