import java.sql.Array;
import java.sql.SQLOutput;
import java.util.*;
public class ArrayListTutorial {
    private ArrayList<Integer> ArrayList = new ArrayList<>();
    protected int count = 0;
    public ArrayListTutorial(){}

    public void ReadNumber(){
        Scanner scanner = new Scanner(System.in);

        int input;

        System.out.println("Enter numbers (enter -1 to stop): ");

        while(true){
            input = scanner.nextInt();
            if(input == - 1){
                break;
            }
            ArrayList.add(input);
            count++;
        }
    }
    public int Count(){
        return count;
    }
    public int Sum(){
        int sum = 0;
        for (int i = 0;i < ArrayList.size(); i++){
            sum = sum + ArrayList.get(i);
        }
        return sum;
    }
    public double Average(){
        int sum = Sum();
        double average = sum/ArrayList.size();
        return average;
    }
    public void removevalues(int input){
        for (int i = 0; i < ArrayList.size(); i++){
            if (ArrayList.get(i) == input){
                ArrayList.remove(i);
            }
            i--;
        }
    }

}
