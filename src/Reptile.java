public class Reptile extends Animal{
    public Reptile(String name,int age,double weight){
        super(name,age,weight);
    }
    @Override
    public void sound() {
        System.out.println(getName()+" hisses ");
    }

    @Override
    public void eat(Food food) {
        System.out.println(getName()+" swallows "+food.getName());
    }
}
