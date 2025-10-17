package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        // Check that Edmonton is in the list
        assertTrue(cityList.hasCity(mockCity()));

        // Check that a city not in the list returns false
        City city = new City("Calgary", "Alberta");
        assertFalse(cityList.hasCity(city));

        // Add Calgary and check again
        cityList.add(city);
        assertTrue(cityList.hasCity(city));
    }

    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = new City("Calgary", "Alberta");
        cityList.add(city);

        // List should have 2 cities
        assertEquals(2, cityList.getCities().size());

        // Delete Calgary
        cityList.delete(city);

        // List should now have 1 city
        assertEquals(1, cityList.getCities().size());

        // Calgary should not be in the list anymore
        assertFalse(cityList.hasCity(city));
    }

    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Vancouver", "British Columbia");

        // Trying to delete a city that doesn't exist should throw exception
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList();

        // Should have 1 city (Edmonton from mockCityList)
        assertEquals(1, cityList.countCities());

        // Add more cities
        City city1 = new City("Calgary", "Alberta");
        City city2 = new City("Vancouver", "British Columbia");
        cityList.add(city1);
        cityList.add(city2);

        // Should now have 3 cities
        assertEquals(3, cityList.countCities());

        // Delete one city
        cityList.delete(city1);

        // Should now have 2 cities
        assertEquals(2, cityList.countCities());
    }
}
