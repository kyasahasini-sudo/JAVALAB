package javaexp2;

public class MemoryTrace {
    static final class Person {
        final String name;
        final int age;
        Person friend;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }

    static void greet(Person guest) {
        System.out.println("3. greet frame: guest -> " + guest.name);
        System.out.println("   Hello, " + guest.name);
    }

    public static void main(String[] args) {
        Person alice = new Person("Alice", 21);
        System.out.println("1. main: alice -> Alice; heap: Alice");

        Person bob = new Person("Bob", 24);
        alice.friend = bob;
        System.out.println("2. main: alice -> Alice, bob -> Bob");
        System.out.println("   heap: Alice.friend -> Bob");

        greet(bob);
        System.out.println("4. greet frame has returned");

        bob = null;
        System.out.println(
            "5. main: bob -> null; Bob remains reachable through alice.friend"
        );

        alice.friend = null;
        System.out.println("6. main: alice -> Alice; Alice.friend -> null");
        System.out.println("   Bob is eligible for garbage collection");

        alice = null;
        System.out.println(
            "7. main: alice -> null; Alice is eligible for garbage collection"
        );
    }
}