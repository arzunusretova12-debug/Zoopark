public class Food {
    private final String name;
    private final double kg;
    Food(String name, double kg) {
        this.name = name;
        this.kg = kg;
    }
    public String getName() {
        return name;
    }
    public double getKg() {
        return kg;
    }
    @Override
    public String toString(){
        return name+" "+kg;
    }
}
