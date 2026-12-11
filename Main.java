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
        addAnimal(animals, new Cat("Luna", 3, "Ragdoll"));
        updateAnimal(animals, 1, "Misse-Bus", 5, "Perser");
        updateAnimal(animals, 1, "Albert", 25, "Null");
        removeAnimal(animals, 0);
        removeAnimal(animals, 1);
    }
    public static void addAnimal(List<Animal> animals, Animal animal) {
        if (animal != null) {
            animals.add(animal);
            System.out.println("Lade till: " + animal);
        }
    }

    public static void updateAnimal(List<Animal> animals, int index, String newName, int newAge, String extra) {
        if (index < 0 || index >= animals.size()) {
            System.out.println("Finns inget djur på plats " + index);
            return;
        }

        Animal animal = animals.get(index);
        animal.setName(newName);
        animal.setAge(newAge);

        if (animal instanceof Cat cat && extra != null && !extra.isEmpty()) {
            cat.setBreed(extra);
        } else if (animal instanceof Rabbit rabbit && extra != null && !extra.isEmpty()) {
            rabbit.setColor(extra);
        }

        System.out.println("Uppdaterade: " + animal);
    }

    public static void removeAnimal(List<Animal> animals, int index) {
        if (index < 0 || index >= animals.size()) {
            System.out.println("Finns inget djur på plats " + index);
            return;
        }

        Animal removed = animals.remove(index);
        System.out.println("Tog bort: " + removed);
    }
}