package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    /**
     * The city name.
     */
    private String city;

    /**
     * The province name.
     */
    private String province;

    /**
     * Creates a city object using city and province names.
     *
     * @param city This is the city name.
     * @param province This is the province name.
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name.
     *
     * @return Return the city name.
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the province name.
     *
     * @return Return the province name.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city with another city using city name.
     *
     * @param city This is the other city object.
     * @return Return comparison result based on city name.
     */
    @Override
    public int compareTo(City city) {
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Checks whether two city objects are equal by city and province values.
     *
     * @param object This is the object to compare.
     * @return Return true if both city and province are equal, otherwise false.
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof City)) {
            return false;
        }
        City other = (City) object;
        return Objects.equals(city, other.city) && Objects.equals(province, other.province);
    }

    /**
     * Gets the hash code based on city and province.
     *
     * @return Return the hash code value.
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
