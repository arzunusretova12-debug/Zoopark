public class Bird extends Animal implements Flying{
    public Bird(String name,int age,double weight){
        super(name,age,weight);
    }

    @Override
    public void sound() {
        System.out.println(getClass()+" chirps");
    }



    @Override
    public void eat(Food food) {
        System.out.println(getName()+" pecks "+food.getName());

    }

    @Override
    public void fly() {
        System.out.println(getName()+" flies");
    }
}
