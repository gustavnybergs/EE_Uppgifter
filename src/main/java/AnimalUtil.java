public class AnimalUtil {

    // kollar vilken typ av djur det är
    public static void checkAnimalType(IAnimal animal) {

        // pattern matching - slipper casta manuellt
        if (animal instanceof IMammal mammal) {
            System.out.println("Det här är ett däggdjur!");
            mammal.makeSound();
        } else if (animal instanceof IReptile reptile) {
            System.out.println("Det här är en reptil!");
            reptile.makeSound();
        }
    }
}