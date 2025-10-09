public sealed interface Animal permits Dog, Cat {
    void makeSound();
}