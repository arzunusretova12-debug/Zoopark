public class Penguin extends Animal implements Swimming{
    public Penguin(String name,int age,int weight) {
        super(name,age,weight);
    }
    @Override
    public void sound() {
        System.out.println(getName()+" makes a pinguin sounds");
    }

    @Override
    public void eat(Food food) {
        System.out.println(getName()+" eats "+food.getName());
    }

    @Override
    public void swim() {
        System.out.println(getName()+" swimming");
    }
}
