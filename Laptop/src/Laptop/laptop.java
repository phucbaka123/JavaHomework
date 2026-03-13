package Laptop;

public class laptop {
    private String brand;
    private int battery;
    private boolean isOn;
    private static int laptopcount = 0;

    public laptop (String name, int bat, boolean ison){
        this.brand = name;
        this.battery = bat;
        this.isOn = ison;
        laptopcount++;
    }
    public static int getLaptopcount(){
        return laptopcount;
    }

    public void powerOn(boolean on){
        if (on == true){
            isOn = true;
        }
    }
    public void powerOff(boolean off){
        if (off == true){
            isOn = false;
        }

    }

    public void charge(int amount){
        battery = battery + amount;
    }
    public void use(int minute){
        int battery_lost = minute/10;
        battery = battery - battery_lost;
    }
    public String toString(){
        if (isOn == true){
            return "Brand name: " + brand + " " + "Battery: " + battery + ", Status: On";
        }
        else{
            return "Brand name: " + brand + " " + "Battery: " + battery + ", Status: Off";
        }

    }

}
