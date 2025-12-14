public class Mammal extends Animal{
    private boolean carnivore;
    public Mammal(String name,int age,double weight,boolean carnivore){
        super(name,age,weight);
        this.carnivore=carnivore;
    }
public boolean isCarnivore(){
        return carnivore;
}
    @Override
    public void sound() {
        System.out.println(getName()+" makes a mammal sounds");
    }

    @Override
    public void eat(Food food) {
        System.out.println(getName()+" eats "+food.getName());
    }
}
