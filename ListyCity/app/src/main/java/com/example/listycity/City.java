package com.example.listycity;

import java.util.Objects;

/**
 * Copyright 2025 Avery Dancocks
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * PURPOSE:
 * This class defines a city object
 *
 * @author Avery Dancocks
 * @version 1.0
 * @since 2025-10-15
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Constructs a city object using the provided
     * city and province arguments.
     *
     * @param city String of the city name
     * @param province String of the city province
     */
    public City(String city, String province){
        this.city = city;
        this.province = province;
    }
    /**
     * Returns the name of a city object
     *
     * @return name of city - String
     */
    public String getCityName(){
        return this.city;
    }

    /**
     * Returns the province of a city object
     *
     * @return name of province - String
     */
    public String getProvinceName(){
        return this.province;
    }

    /**
     * Allows us to compare the current city's name (this.city) with the name
     * of the other city (city.getCityName()).
     *
     * @return
     *      0 if names are equal.
     *      Positive integer if current city lexicographically comes before the other city.
     *      Negative integer if current city lexicographically comes after the other city.
     */
    @Override
    public int compareTo(City c) {
        City city = (City) c;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    /*Taken from: https://www.infoworld.com/article/2256967/comparing-java-objects-with-equals-and-hashcode.html
        Authored by: Rafeal del Nero
        Taken by: Avery Dancocks
        Taken on: 10/15/25
    */
    /**
     * Allows us to compare the attributes of the current city with the
     * attributes of a given city.
     *
     * @return whether or not the attributes of the objects are equal - Boolean
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        City that = (City) o;
        return this.city.equals(that.city) &&
                this.province.equals(that.province);
    }

    /*Taken from: https://stackoverflow.com/questions/24433184/overriding-hashcode-with-a-class-with-two-generics-fields
        Authored by: Holger
        Taken by: Avery Dancocks
        Taken on: 10/17/25
    */
    /**
     * Returns an integer hash code for the city.
     *
     * @return hash code for the city object - Integer
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
