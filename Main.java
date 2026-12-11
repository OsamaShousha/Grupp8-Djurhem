package grupp8djurhem;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] arg) {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog("Rex", 4));
        animals.add(new Cat("Misse", 2, "Bondkatt"));
        animals.add(new Rabbit("Skutt", 1, "Vit"));

        System.out.println("\n=== Search test ===");

        Search.searchByName(animals, "Rex");
        Search.searchByName(animals, "MIS");
        Search.searchByName(animals, "e");
        Search.searchByName(animals, "Horse");

        for (Animal animal : animals) {
            System.out.println(animal);
            System.out.println(animal.run());
        }
    }
}
