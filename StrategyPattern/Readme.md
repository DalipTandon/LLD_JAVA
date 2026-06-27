# Strategy Design Pattern

The Strategy pattern is a **behavioral design pattern** that defines a family of algorithms, encapsulates each one in a separate class, and makes them interchangeable. The client can swap strategies without changing its own code.

## Core idea

Instead of a class implementing multiple behaviors directly (or subclasses overriding methods repeatedly), behavior is extracted into its own hierarchy of strategy classes. The main class simply holds a reference to a strategy and delegates to it.

## Why it exists — the problem it solves

Consider a `Vehicle` base class with a `drive()` method. Without Strategy, you have two bad options:

**Option 1 — put all logic in the base class:**
```java
public void drive() {
    if (type == "sports") { ... }
    else if (type == "offroad") { ... }
    // grows forever
}
```
Every new vehicle type requires modifying existing code — violates the **Open/Closed Principle**.

**Option 2 — override in every subclass:**
```java
class SportsVehicle extends Vehicle {
    public void drive() { /* sports logic */ }
}
class SportsSUV extends Vehicle {
    public void drive() { /* same sports logic copy-pasted */ }
}
```
Leads to **code duplication** — if sports drive logic changes, you update it in multiple places.

## How Strategy solves it

Extract the varying behavior into an interface:
```java
public interface DriveStrategy {
    void drive();
}
```

Implement each variation once:
```java
public class SportDriveStrategy implements DriveStrategy {
    public void drive() { System.out.println("Sports drive"); }
}

public class NormalDriveStrategy implements DriveStrategy {
    public void drive() { System.out.println("Normal drive"); }
}
```

The `Vehicle` class delegates to whichever strategy it holds:
```java
public class Vehicle {
    protected DriveStrategy driveStrategy;

    protected Vehicle(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public void drive() {
        driveStrategy.drive(); // delegates
    }
}
```

Now `SportsVehicle` and `SportsSUV` both just pass in `SportDriveStrategy` — zero duplication.

## Key benefits

- **No duplication** — each algorithm written once, reused across any number of classes
- **Open/Closed** — add a new drive behavior by adding a new strategy class, nothing existing changes
- **Runtime swappable** — you can hot-swap behavior: `vehicle.driveStrategy = new OffRoadDriveStrategy()`
- **Single Responsibility** — each strategy class has one job

## When to use it

- Multiple classes differ only in their behavior
- You need to switch algorithms at runtime
- You want to eliminate conditionals (`if/else`, `switch`) that select behavior