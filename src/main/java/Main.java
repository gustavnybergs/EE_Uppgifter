public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testar Records ===\n");

        // skapar två studenter med samma värden
        Student student1 = new Student("Alice", 25);
        Student student2 = new Student("Alice", 25);
        Student student3 = new Student("Bob", 30);

        // kollar om det finns getters
        System.out.println("Name: " + student1.name());
        System.out.println("Age: " + student1.age());

        // testar toString
        System.out.println("\ntoString(): " + student1);

        // testar equals
        System.out.println("\nstudent1.equals(student2): " + student1.equals(student2));
        System.out.println("student1.equals(student3): " + student1.equals(student3));

        // försökte hitta setter men finns inte
        // student1.setName("Changed"); // funkar inte

        // måste skapa nytt objekt istället för att ändra
        Student updatedStudent = new Student("Alice Updated", student1.age());
        System.out.println("\nUpdated: " + updatedStudent);

        System.out.println("\n=== Slutsats Records ===");
        System.out.println("Records har getters men inga setters");
        System.out.println("De är immutable så man kan inte ändra värden");


        // switch grejer
        System.out.println("\n\n=== Testar Switch ===\n");

        int day = 3;

// nya sättet - mycket kortare, ingen break behövs
        String result = switch (day) {
            case 1 -> "Måndag";
            case 2 -> "Tisdag";
            case 3 -> "Onsdag";
            case 4 -> "Torsdag";
            case 5 -> "Fredag";
            default -> "Helg";
        };

        System.out.println("Enhanced switch: " + result);

        /*
        // testar sealed classes
        System.out.println("\n\n=== Testar Sealed Classes ===\n");

        Animal dog = new Dog();
        Animal cat = new Cat();

        dog.makeSound();  // Woof!
        cat.makeSound();  // Meow!

        // Bird bird = new Bird(); // går inte att skapa - inte i permits listan!

        System.out.println("\nSealed classes begränsar vilka som får ärva");
        System.out.println("Bara Dog och Cat får implementera Animal");
        */


        // testar sealed interface hierarki
        System.out.println("\n\n=== Testar Sealed Hierarki & Pattern Matching ===\n");

        IAnimal dog = new Dog();
        IAnimal cat = new Cat();
        IAnimal snake = new Snake();

        AnimalUtil.checkAnimalType(dog);
        System.out.println();
        AnimalUtil.checkAnimalType(cat);
        System.out.println();
        AnimalUtil.checkAnimalType(snake);

        System.out.println("\nSealed interfaces kan ha sub-interfaces");
        System.out.println("Pattern matching gör instanceof mycket smidigare");
    }
}