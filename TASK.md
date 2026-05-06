### You're writing part of a system for processing streaming sensor data. Sometimes the data comes in the form of a set of numeric values ​​that can change over time, but the "container" for this data should be a simple, immutable record.

#### - Create a record class that contains just one component—an array of integers.

#### - In the main program, create a regular array of three elements, such as [10, 20, 30], and pass it to your record class.

#### - Then change the value of the first element of the original array to something else, such as 99. Finally, get the first element of the array from your record object and print it. This will demonstrate how changes to the outer array are reflected in the contents of the record object, even though the record itself is immutable.

```java
// Demo: record is immutable by structure, but can store a reference to a mutable array.
public class SensorLauncherApp {
    public static void main(String[] args) {
        // Create the initial array of sensor readings
        int[] readings = {10, 20, 30};

        // Pass the array to the record object (the same array reference is maintained)
        IntArrayRecord container = new IntArrayRecord(readings);

        // Change the first element of the initial array
        readings[0] = 99;

        // Take the first element from the array inside record and print it
        System.out.println(container.values()[0]); // Expected output: 99
    }
}
```
