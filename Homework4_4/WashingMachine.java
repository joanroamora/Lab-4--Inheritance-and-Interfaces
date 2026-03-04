package HomeworkFour;

public class WashingMachine implements Appliance{
    private int loadCapacity;

    //CONSTRUCTOR
    public WashingMachine(int loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    //GETTER
    public int getLoadCapacity() {
        return loadCapacity;
    }

    @Override
    public void performFunction(){
        System.out.println("Starting wash cycle with load capacity: " + loadCapacity + " kg.");
    }

}
