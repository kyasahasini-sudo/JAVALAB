package javaexp2;

class Person {
    String name;
    Person friend;

    Person(String name) {
        this.name = name;
    }
}

public class MemoryTrace {
    public static void main(String[] args) {

        Person kyasa = new Person("Kyasa Hasini");
        System.out.println("Stack: kyasa -> Kyasa Hasini");
        System.out.println("Heap: Kyasa Hasini");

        Person bob = new Person("Bob");
        kyasa.friend = bob;

        System.out.println("Stack: kyasa -> Kyasa Hasini, bob -> Bob");
        System.out.println("Heap: Kyasa Hasini -> Bob");

        bob = null;
        System.out.println("bob = null");
        System.out.println("Bob is still linked to Kyasa Hasini");

        kyasa.friend = null;
        System.out.println("Bob can be garbage collected");

        kyasa = null;
        System.out.println("Kyasa Hasini can be garbage collected");
    }
}