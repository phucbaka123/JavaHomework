//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    int x = 5;

    public static void main(String[] args) {
        Main myObj1 = new Main();  // Object 1
        Main myObj2 = new Main();  // Object 2

        ArrayTutorial at = new ArrayTutorial(10);

        int sum = at.Sum();
        double avg = at.Avg();
        String print = at.Print();
        System.out.println("Print: " + print);
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);


    }
}
