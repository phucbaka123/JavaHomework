//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutt

package Laptop;

public class Main {
    static void main(String[] args){
        laptop laptop1 = new laptop("Dell", 100, true);

        laptop1.powerOn(true);
        laptop1.powerOff(true);
        laptop1.use(10);

        System.out.println(laptop1);
        System.out.println(laptop.getLaptopcount());

    }
}
