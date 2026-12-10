package grupp8djurhem;

public abstract class Animal {
    private String name;
    private int age;



    public Animal(){

    }


    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void setName(String name){
        if (name != null && !name.equals("")){
            this.name = name;
        }

    }

    public void setAge(int age){
        if(age > 0 && age < 14){
            this.age = age;
        }
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String say() {
        return "Animal makes a sound";
    }


    public abstract String run();

    @Override
    public String toString() {
        return "Name: " + getName() + ", Age: " + getAge();
    }



}

