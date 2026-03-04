package HomeworkFour;

public class ApplianceTest {
    public static void main(String[] args) {

        Appliance mw1 = new Microwave(800);
        Appliance wm1 = new WashingMachine(7);
        Appliance rf1 = new Refrigerator(4);

        Appliance [] appliances = {mw1,wm1,rf1};

        for ( Appliance app : appliances){
            System.out.println(app.getClass().getSimpleName());
            app.performFunction();
        }

    }
}
