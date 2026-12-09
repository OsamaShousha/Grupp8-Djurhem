package grupp8djurhem;

public abstract class Dog {
    private String name;
    private int age;
    


    public Dog(){

    }


    public Dog(String name, int age){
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




        @Override
        public String toString(){
         return "Dog has: "+ getName() +" Dog has: " + getAge();
        }



    }

