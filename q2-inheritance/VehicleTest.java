// Name: Jason Awuku Afari
// Student ID: 22433455
// Question 2: Inheritance

public class VehicleTest{

    public static void main (String[] args){
        Vehicle[] fleet = {
                new Trotro("GE-5532-24", 15, 2.00,"Madina-Circle"),
                new Taxi("GW-2136-23",5.00,true),
                new IntercityBus("GX-7695-24",50,30.00,"STC"),
                new VipBus("GA-5390-21",40,30.00,"VIP Jeoun", true)
        };
        double km = 20;
        System.out.println("Fares for a " +km + "km trip");

        for (Vehicle v: fleet){
            System.out.println(v.getDetails());
            System.out.println(String.format("Fare: GHS %.2f", v.calculateFare(km)));
            System.out.println();
        }
    }
}