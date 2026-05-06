## Immutability of record classes.

### 1. Record Classes and Immutability

**Immutability** is the property of an object that its *state* cannot be changed after creation. In other words: once an object is created, you cannot change its internal data. That's it! It's set in stone.

Imagine a train ticket. Once it's printed, you can't change the date or departure location (well, unless you're doing some clever Photoshop tricks). A ticket is an immutable object. If you want a different ticket, you buy a new one.

In programming, such objects are called **immutable objects**. They protect the program from accidental changes, making the code safer and more predictable.

#### Characteristics of an immutable object

- All object fields are **final** (they can only be assigned once, usually in the constructor).
- No setters (methods that change the field values).
- All methods that return internal data either return copies, or the data itself is immutable.

Record classes in Java were designed specifically to make creating immutable data structures simple and painless.

#### Why is a record immutable?

- All record components are final. When you declare a record, the compiler automatically makes all its fields private final. This means that after the object is created, you cannot change its fields.
- No setters. You cannot add a setX(int x) method to a record class—the compiler will not allow you to change the field's value after the object is created.
- The constructor assigns values only once. All values are set only at object creation.

**Example**

```java
public record Point(int x, int y) {
}

    Point p = new Point(5, 10);
    // p.x = 7; // Compilation error: field x is private and final
    // p.x(7); // Error: no setter!
    System.out.println(p.x()); // 5
```

Attempting to modify a field or call a non-existent setter results in a compilation error. **Java** strictly enforces the immutability contract.

### 2. Advantages of Immutable Objects

**Multithreading Safety**

In multithreaded programs (and most programs are now!), immutable objects are like a bulletproof vest. If an object can't be modified, different threads can safely read it without fear of someone else changing the data. No need to synchronize access or worry about data races.

**Fact:** Many classes in the Java standard library that are actively used in multithreaded scenarios are either immutable or specifically protected from modification.

**Simplier Code Understanding**

If an object is immutable, you can be sure that if you pass it to another method or class, it won't change "behind your back." This makes code much easier to read and debug. No need to guess who might have changed a field where—no one could!

**Convenient to use as keys in collections**

Immutable objects are great for use as keys in collections like HashMap or HashSet. Why? Because their equals and hashCode depend only on fields that don't change. This means an object won't "get lost" in the collection because its state has changed.

**Fewer hidden bugs**

A mutable object can be easily corrupted by accidentally passing a reference to the wrong object. An immutable object is like a printed book: no one can tear out or rewrite a page.

### 3. Comparison with Regular Classes

Let's compare the behavior of a regular class and a record class. For example, let's take a simple model of a point on a plane.

#### Regular Class (mutable)

```java
public class PointClass {
    private int x;
    private int y;
    
    public PointClass(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
}
```

You can create an object and then change its state as much as you like:

```java
    PointClass p = new PointClass(1, 2);
    p.setX(10); // p.x is now 10
```

#### Record Class (immutable)

```java
public record Point(int x, int y) {
}
```

Create an object—and that's it, it's forever the same as it was created:

```java
    Point p = new Point(1, 2);
    // p.x = 10; // Error! Field cannot be accessed
    // p.x(10); // Error! No setter
```

#### Table: Behavior Comparison

| | **Regular Class** | **Record Class** |
| --- | --- | --- |
| Fields | any | only **private final** |
| Setters | can be added | cannot be added |
| Mutability | mutable | immutable |
| Autogeneration | no | yes (**equals, hashCode, toString**) |

### 4. Practice: How to Use Record Class Immutability

Let's try using the record class in a small example. Let's say we have a banking application and want to store transaction information:

```java
public record Transaction(String fromAccount, String toAccount, double amount) {
}
```

Create an object:

```java
Transaction t = new Transaction("12985", "61870", 4350.0);
    System.out.println(t);
    // Transaction[fromAccount=12345, toAccount=67890, amount=1500.0]
```

Let's try "transferring" money to another account:

```java
    // t.toAccount = "1111"; // Error! Field is final, access denied
    // t.toAccount("1111"); // Error! No setter
```

If we need a different transaction, create a new object:

```java
    Transaction t2 = new Transaction(t.fromAccount(), "1111", t.amount());
```

**Important:** Immutability doesn't mean "inconvenient." It's simply a different workflow: if we need new state, create a new object.

### 5. Immutability Features: Things to Remember

#### Immutability is not always absolute!

A Record class guarantees that its **fields** will not change. However, if a field is a reference to a mutable object (such as an array or a regular class), the contents of that object can be changed.

**Array Example**

```java
public record DataHolder(int[] data) {
}

    int[] arr = {1, 2, 3};
    DataHolder holder = new DataHolder(arr);
    arr[0] = 99;
    System.out.println(holder.data()[0]); // 99! The array has changed
```

**Conclusion:** If you want true immutability, use only immutable types (**String, Integer,** other **records**, etc.) or make copies of mutable objects inside the canonical constructor of the record class. For example:

```java
    int[] copy = Arrays.copyOf(data, data.length);
```

### 6. How to Make a Regular Class Immutable

If you want to make a regular class immutable, you'll have to manually:

- Mark all fields as **private final**,
- Don't add setters,
- Initialize all fields only through the constructor,
- If a field is a mutable object, make a defensive copy.

**Example**

```java
public final class User {
    private final String name;
    private final int age;
    
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String name() {
        return name;
    }
    public int age() {
        return age;
    }
}
```

You'll agree, with a record class this is easier and shorter:

```java
public record User(String name, int age) {
}
```

### 7. Common Mistakes When Working with Immutable Record Classes

**Mistake №1: Trying to modify a field after creation.**

Beginners often try to write **p.x = 42;** or **p.x(42);** for a record object. But the compiler immediately says, "That's not allowed! The field is final; there's no setter."

**Mistake №2: Using mutable objects as record components.**

If you add a **List, **Map,** array, or other mutable object to a **record**, the record itself won't protect you from changes to the object's contents. For example, if you have a **record User(List<String> hobbies)**, someone could add or remove an item from the list, changing the state of your record object. To avoid this, use immutable collections (**List.copyOf, Collections.unmodifiableList**) or make copies of collections inside the record constructor.

**Mistake №3: Misunderstanding immutability.**

Some people think that if an object is a **record**, it is protected from any changes. In fact, if the fields are references to mutable objects, their contents can be changed, which will lead to unexpected bugs.
