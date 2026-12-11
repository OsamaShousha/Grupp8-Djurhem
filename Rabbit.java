package grupp8djurhem;

public class Rabbit extends Animal {

    private String color;

    //Zero parametet constractor
    public Rabbit() {

    }

    // thre parametet constractor
    public Rabbit(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    @Override
    public String run() {
        return "Rabbit hops away";
    }


    @Override
    public String run() {
        return "Rabbit can run";
    }

    @Override
    public String toString(){
        return "Rabbit has: "+ getName() +" Rabbit has: " + getAge() +"Rabbit has "+ getColor();
    }

}
