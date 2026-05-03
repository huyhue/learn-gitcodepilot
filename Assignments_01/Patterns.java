// Implement the Singleton design pattern with lazy initialization and thread-safety
class Singleton {
    // Volatile keyword ensures that multiple threads handle the instance variable correctly
    private static volatile Singleton instance = null;

    // Private constructor to prevent instantiation from outside the class
    private Singleton() {
    }

    // Double-checked locking method definition to provide thread-safety
    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Hello from the Thread-Safe Singleton!");
    }
}

// ==============================================================================

// Implement the Factory design pattern to create different types of Shape objects (e.g., Circle, Square)

// 1. Generate the Shape interface
interface Shape {
    void draw();
}

// 2. Generate concrete classes (Circle, Square)
class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("Inside Circle::draw() method.");
    }
}

class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Inside Square::draw() method.");
    }
}

// 3. Generate the ShapeFactory class
class ShapeFactory {
    // Use getShape method to get an object of the requested shape type
    public Shape getShape(String shapeType) {
        if (shapeType == null) {
            return null;
        }
        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("SQUARE")) {
            return new Square();
        }
        return null;
    }
}

// ==============================================================================

// Main class to demonstrate both patterns
public class Patterns {
    public static void main(String[] args) {
        System.out.println("--- Testing Singleton Pattern ---");
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();
        
        singleton1.showMessage();
        // Demonstrate they represent the exact same memory instance
        System.out.println("singleton1 == singleton2? : " + (singleton1 == singleton2));

        System.out.println("\n--- Testing Factory Pattern ---");
        ShapeFactory shapeFactory = new ShapeFactory();

        // Get an object of Circle and call its draw method.
        Shape shape1 = shapeFactory.getShape("CIRCLE");
        if (shape1 != null) {
            shape1.draw();
        }

        // Get an object of Square and call its draw method.
        Shape shape2 = shapeFactory.getShape("SQUARE");
        if (shape2 != null) {
            shape2.draw();
        }
    }
}
