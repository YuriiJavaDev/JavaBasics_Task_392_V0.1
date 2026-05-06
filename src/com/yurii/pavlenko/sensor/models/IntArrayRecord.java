package com.yurii.pavlenko.sensor.models;

/**
 * A record that stores sensor readings in an array.
 * Note: Records provide shallow immutability. The reference to the array
 * is final, but the array elements themselves can be modified.
 */
public record IntArrayRecord(int[] values) {
}