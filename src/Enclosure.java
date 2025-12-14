public class Enclosure {
    private final String name;
    private final Animal[]animals;
    private int count=0;
    public Enclosure(String name,int length){
        this.name=name;
        this.animals=new Animal[length];
    }
    public String getName(){
        return name;
    }
    public void addAnimal(Animal animal){
        if(animals.length<=count) System.out.println("Enclosure is full");
        animals[count++]=animal;
        System.out.println(animal.getName()+" added to "+getName());
    }

    public void removeAnimal(Animal animal){
        for(int i=0;i<count;i++){
            if(animals[i]==animal){
                for(int j=i;j<count-1;j++){
                    animals[j]=animals[j+1];
                }
                animals[--count]=null;
                System.out.println(animal.getName()+" removed from "+getName());
                return;
            }
            System.out.println(animal.getName()+" not found in "+getName());
        }
    }

    public Animal[] getAnimals(){
        Animal[]temp=new Animal[count];
        for(int i=0;i<count;i++){
           temp[i]=animals[i];
        }
        return temp;
    }

    public void feedAll(Food food){
        System.out.println("Feeding animals in "+name+" :\n");
        for (int i = 0; i <count ; i++) {
            animals[i].eat(food);
        }
    }


}
