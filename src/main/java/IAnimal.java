public sealed interface IAnimal permits IMammal, IReptile {
    void makeSound();
}