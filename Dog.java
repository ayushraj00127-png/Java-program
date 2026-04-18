abstract class Animal{
    abstract void sound();
}
class Dog extends Animal{
    public static void main(String[] args){
    Dog dog = new Dog();
    dog.sound();
    }
    void sound(){
        System.out.println("Woof");
    }
}