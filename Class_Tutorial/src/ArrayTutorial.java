import java.util.Random;
import java.util.*;
public class ArrayTutorial {
    int n;
    int [] firstarray;
    Random random = new Random();

    public ArrayTutorial(int input) {
        n = input;
        firstarray = new int[n];
        for (int i = 0; i < n; i++) {
            firstarray[i] = random.nextInt(100) + 1;
        }

    }
    public String Print(){
        String print = "";
        for (int i = 0; i < firstarray.length;i++){
            print = print + String.valueOf(firstarray[i]);
            if (i != firstarray.length - 1){
                print = print + ", ";
            }
        }
        print = print + ".";
        return print;
    }
    public int Sum(){
        int sum = 0;
        for (int i = 0; i < firstarray.length;i++){
            sum = sum + firstarray[i];
        }
        return sum;
    }
    public int Avg(){
        int avg;
        int sum = Sum();
        return avg = sum/firstarray.length;
    }
    public int Largest(){
        int largest = firstarray[0];
        for (int i = 0; i < firstarray.length;i++){
            if (firstarray[i] > largest){
                largest = firstarray[i];
            }
        }
        return largest;
    }
    public int Evennumber(){
        int even = 0;
        for (int i = 0; i < firstarray.length;i++){
            if (firstarray[i]%2 == 0){
                even++;
            }
        }
        return even;
    }



}
