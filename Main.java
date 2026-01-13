abstract class Animal{
    protected String name;
    public Animal(String name){
        this.name = name;
    }
    public abstract void makeSound();

    private int age;
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        if (age>=0) this.age=age;
            else{
                System.out.println("Age cannot be negative");
            }
    }
}


class Dog extends Animal{
    public Dog(String name){
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name+"says: Woof!");
    }

    public void fetch(){
        System.out.println(name+" is fetching");
    }
}


class Cat extends Animal{
    public Cat(String name){
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name+"says: Meeow!");
    }

    public void scratch(){
        System.out.println(name+" is scratching a post!");
    }

}

public class Main{
    public static void main(String[] args){
        Animal[] pets={
            new Dog("Buddy"),
            new Cat("Whiskers")
        };

        for (Animal pet: pets){
            pet.makeSound();
            pet.setAge(3);
            System.out.println(pet.name+" is "+pet.getAge()+" years old");

            if (pet instanceof Dog){
                ((Dog)pet).fetch();
            }
            if (pet instanceof Cat){
                ((Cat)pet).scratch();
            }
        }
    }
}