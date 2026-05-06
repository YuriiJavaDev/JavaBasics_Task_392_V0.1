package com.yurii.pavlenko.app;

import com.yurii.pavlenko.sensor.models.IntArrayRecord;

/**
 * Application demonstrating how external changes to an array
 * affect a record holding that array's reference.
 */
public class SensorLauncherApp {

    public static void main(String[] args) {
        // Create the initial array of sensor readings
        int[] readings = {10, 20, 30};

        // Pass the array to the record object.
        // The record now holds a reference to the 'readings' array.
        IntArrayRecord container = new IntArrayRecord(readings);

        // Change the first element of the original array
        readings[0] = 99;

        // Access the array through the record and print the first element.
        // It will be 99, because the record and the 'readings' variable
        // point to the same object in memory.
        System.out.println(container.values()[0]);
    }
}