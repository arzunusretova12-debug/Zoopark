public abstract class Animal {
    private String name;
    private int age;
    double weight;
    public  Animal(String name,int age,double weight){
        this.name=name;
        this.age=age;
        this.weight=weight;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public double getWeight(){
        return weight;
    }
    public abstract void sound();
    public abstract void eat(Food food);
    public void sleep(){
        System.out.println(name+" sleeping");
    }
    @Override
    public String toString(){
        return getClass().getSimpleName()+" "+name+" "+age;
    }
}
