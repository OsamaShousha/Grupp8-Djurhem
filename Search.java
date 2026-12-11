package grupp8djurhem;

import java.util.List;

public class Search {

    public static void searchByName(List<Animal> animals, String searchWord) {

        System.out.println("Search: " + searchWord);

        int count = 0;

        for (Animal animal : animals) {
            if (animal.getName().toLowerCase().contains(searchWord.toLowerCase())) {
                System.out.println(animal);
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No animals found.");
        }
    }
}