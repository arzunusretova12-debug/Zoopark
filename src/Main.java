public class Main {
    public static void main(String[] args) {
Animal lion=new Mammal("leo",2,100,true);
Animal elephant=new Mammal("elephant",4,5000,false);
Animal snake=new Reptile("snake",3,4);
Animal parrot=new Bird("parrot",3,1);
Animal penguin=new Penguin("penguin",2,10);

Enclosure savanna=new Enclosure("Savanna",5);
Enclosure aviary=new Enclosure("aviary",10);
Enclosure polar=new Enclosure("polar",15);

savanna.addAnimal(lion);
savanna.addAnimal(elephant);
savanna.addAnimal(snake);
aviary.addAnimal(parrot);
polar.addAnimal(penguin);

Vet vet=new Vet("Dr. Ali");

Food meat=new Food("Meat",40);
Food fruits=new Food("Fruits",10);
Food sardina=new Food("Sardina",19);

System.out.println();

vet.checkup(lion);
vet.checkup(elephant);
vet.checkup(snake);
vet.checkup(parrot);
vet.checkup(penguin);

System.out.println();

savanna.feedAll(meat);
System.out.println("\n");
aviary.feedAll(fruits);
System.out.println("\n");
polar.feedAll(sardina);
System.out.println("\n");
((Flying)parrot).fly();

System.out.println();

((Swimming)penguin).swim();

System.out.println();

System.out.println("Heyvanlarin siyahisi:\n");
for(Animal s:savanna.getAnimals()){
    System.out.println(s.toString());}


for(Animal a:aviary.getAnimals()){
    System.out.println(a.toString());}


for(Animal p:polar.getAnimals()){
    System.out.println(p.toString());
}
    }
}