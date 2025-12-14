public class Vet {
    private final String name;
    public Vet(String name) {
        this.name = name;
    }
    public void checkup(Animal animal){
        System.out.println("Vet "+name+" checks "
                +animal.getName()+" "
                +animal.getAge()+" "
                +animal.getWeight());
    }
}
