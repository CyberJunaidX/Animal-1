public abstract class Animal {


    private String name;
    private int age;
    private double weight;
    public Animal() {
        this.name = "Burney";
        this.age = 0;
        this.weight = 0.0;


    }
    public Animal(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;


    }
    public Animal(String name) {
        this.name = name;
        this.age = 0;
        this.weight = 1.0;



    }
    public abstract void eat();
    public abstract String getVoice();
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }


    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }


    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    @Override
    public String toString() {
        return "Animal(" + "name=>" + name + ", age=>" + age + ", weight=>" + weight + ')';

    }
}

 class  Mammal extends Animal {

    private boolean hasFur;

    public Mammal() {
        super();
        this.hasFur = true;
    }

    public Mammal(String name, int age, double weight, boolean hasFur) {
        super(name, age, weight);
        this.hasFur = hasFur;
    }

    public Mammal(String name) {
        super(name);
        this.hasFur = true;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (Mammal) is eating.");
    }

    @Override
    public String getVoice() {
        return "Generic mammal sound";
    }

    public boolean hasFur() {
        return hasFur;
    }

    public void setHasFur(boolean hasFur) {
        this.hasFur = hasFur;
    }

    @Override
    public String toString() {
        return super.toString() + ", Fur: " + hasFur;
    }
}
 class Dog extends Mammal {

    public Dog() {
        super();
    }

    public Dog(String name, int age, double weight, boolean hasFur) {
        super(name, age, weight, hasFur);
    }

    public Dog(String name) {
        super(name);
    }

    @Override
    public void eat() {
        System.out.println(getName() + " the Dog is eating dog food.");
    }

    @Override
    public String getVoice() {
        return "Woof!";
    }

    public void sniff() {
        System.out.println(getName() + " is sniffing around.");
    }
}
class Bird extends Animal {

    private String featherColor;

    public Bird() {
        super();
        this.featherColor = "blue";
    }

    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name) {
        super(name);
        this.featherColor = "blue";
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (Bird) is pecking food.");
    }

    @Override
    public String getVoice() {
        return "Chirp!";
    }

    public String getFeatherColor() {
        return featherColor;
    }

    public void setFeatherColor(String featherColor) {
        this.featherColor = featherColor;
    }

    @Override
    public String toString() {
        return super.toString() + ", Feathers: " + featherColor;
    }
}
class Pigeon extends Bird {

    public Pigeon() {
        super();
    }

    public Pigeon(String name, int age, double weight, String featherColor) {
        super(name, age, weight, featherColor);
    }

    public Pigeon(String name) {
        super(name);
    }

    @Override
    public void eat() {
        System.out.println(getName() + " the Pigeon is eating grains.");
    }

    @Override
    public String getVoice() {
        return "Coo!";
    }

    public void fly() {
        System.out.println(getName() + " is flying.");
    }
}
class Fish extends Animal {

    private String waterType;

    public Fish() {
        super();
        this.waterType = "freshwater";
    }

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(String name) {
        super(name);
        this.waterType = "freshwater";
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (Fish) is eating algae.");
    }

    @Override
    public String getVoice() {
        return "... (fish has no sound)";
    }

    public String getWaterType() {
        return waterType;
    }

    public void setWaterType(String waterType) {
        this.waterType = waterType;
    }

    @Override
    public String toString() {
        return super.toString() + ", Water: " + waterType;
    }
}
class Blowfish extends Fish {

    public Blowfish() {
        super();
    }

    public Blowfish(String name, int age, double weight, String waterType) {
        super(name, age, weight, waterType);
    }

    public Blowfish(String name) {
        super(name);
    }

    @Override
    public void eat() {
        System.out.println(getName() + " the Blowfish is eating plankton.");
    }

    @Override
    public String getVoice() {
        return "Blub blub!";
    }

    public void inflate() {
        System.out.println(getName() + " has inflated itself!");
    }
}
class Main {
    public static void main(String[] args) {

        Animal[] animals = new Animal[6];

        animals[0] = new Dog("Rex", 5, 20.0, true);
        animals[1] = new Pigeon("Pio", 2, 0.4, "White");
        animals[2] = new Blowfish("Spike", 1, 0.5, "saltwater");
        animals[3] = new Dog("Max");
        animals[4] = new Pigeon();
        animals[5] = new Fish("Nemo", 1, 0.3, "freshwater");

        for (Animal a : animals) {
            System.out.println("\n" + a.toString());
            System.out.println("Voice: " + a.getVoice());
            a.eat();

            if (a instanceof Dog d) d.sniff();
            if (a instanceof Pigeon p) p.fly();
            if (a instanceof Blowfish b) b.inflate();
        }
    }
}




