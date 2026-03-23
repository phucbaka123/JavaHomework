package Animal;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
public class Lion extends Animal{
    protected String species = "Lion";
    protected int prideSize;
    enum role{
        male,
        female
    }
    protected role role;
    protected double mane_length;
    protected double hunt_success_rate;


    //Since I don't know what is going to appear in the arrivingAnimal.txt and animalNames.txt, so I gonna create my own
    //my own file for it
    public Lion(String name, int age, int weight, String species, String gender, String birth_season, String color,
                String park, String country, String laugh){
        super(name, age, weight, species, gender, birth_season, color,
                park, country, laugh);

        if (gender == "male"){
            this.role = role.male;
        } else if (gender == "female") {
            this.role = role.female;
        }
        this.prideSize = 1;
        this.mane_length = 0.0;
        this.hunt_success_rate = 0;
    }
    public Lion(Animal a){
        super(a.name, a.age, a.weight, a.species, a.gender, a.birth_season, a.color,
                a.park, a.country, a.laugh);
        if (gender == "male"){
            this.role = role.male;
        } else if (gender == "female") {
            this.role = role.female;
        }
        this.prideSize = 1;
        this.mane_length = 0.0;
        this.hunt_success_rate = 0;
    }
    public Lion(Animal a, String Random){
        super(a.name, a.age, a.weight, a.species, a.gender, a.birth_season, a.color,
                a.park, a.country, a.laugh);

        if(Random == "Random"){
            setRole();
            setHunt_success_rate();
            setMane_length();
            setPrideSize();
        }
        else {
            if (gender == "male") {
                this.role = role.male;
            } else if (gender == "female") {
                this.role = role.female;
            }
            this.prideSize = 1;
            this.mane_length = 0.0;
            this.hunt_success_rate = 0;
        }
    }


    public void setPrideSize(int size){
        this.prideSize = size;
    }
    public void setPrideSize(){
        int size = ThreadLocalRandom.current().nextInt(1, 21);
        this.prideSize = size;
    }

    public void setRole(String gender){
        if(gender == "male"){
            this.role = role.male;
        } else if (gender == "female") {
            this.role = role.female;
        }
    }
    public void setRole(){
        int index = ThreadLocalRandom.current().nextInt(1, 21);
        if(index%2 == 0){
            this.role = role.male;
        } else {
            this.role = role.female;
        }
    }

    public void setMane_length(double length){
        this.mane_length = length;
    }
    public void setMane_length(){
        double size = ThreadLocalRandom.current().nextDouble(4.0, 10.0);
        this.mane_length = size;
    }

    public void setHunt_success_rate(double rate){
        if(rate >= 0 && rate<=100){
            this.hunt_success_rate = rate;
        }
        else{
            this.hunt_success_rate = 0;
        }
    }
    public void setHunt_success_rate(){
        double rate = ThreadLocalRandom.current().nextDouble(1.0, 100.0);
        this.hunt_success_rate = rate;
    }

    public String getPrideSize() {
        if (this.prideSize == 1) {
            return this.prideSize + "lion";
        } else {
            return this.prideSize + "lions";
        }
    }

    public String getRole(){
        return this.role.toString();
    }

    public String getMane_length(){
        return this.mane_length + "inches";
    }

    public String getHunt_success_rate(){
        return this.hunt_success_rate + "%";
    }

    @Override
    public String Information(){
        if(birth_season == "unknown"){
            return "; " + name + "; " + age + " years old; unknown birth season" + "; " + color + "; "
                    + gender + "; " + weight + " pounds; from " + park + "; " + country + "."
                    + "\n" + "Pride size: " + prideSize + "; mane length: " + mane_length + "; role: " + gender
                    + "; hunting success rate: " + hunt_success_rate + ".\n";
        }
        return "; " + name + "; " + age + " years old; born in " + birth_season + "; " + color + "; "
                + gender + "; " + weight + " pounds; from " + park + "; " + country + "."
                + "\n" + "Pride size: " + prideSize + "; mane length: " + mane_length + "; role: " + gender
                + "; hunting success rate: " + hunt_success_rate + ".\n";
    }
}
