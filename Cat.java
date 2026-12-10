package grupp8djurhem;

public class Cat extends Animal {
    private String name;
    private int age;

    private String breed;


    //Zero parametet constractor
    public Cat() {

    }

    // thre parametet constractor
    public Cat(String name, int age, String breed) {
     super(name, age);
        this.breed = breed;
    }


    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        if (breed != null && !breed.equals("")) {
            this.breed = breed;
        }
    }
    @Override
    public String run(){
        return "cat can run";
    }
    @Override
    public String toString(){
        return "Cat has: "+ getName() +" Cat has: " + getAge() + "Cat has "+ getBreed();
    }


}
