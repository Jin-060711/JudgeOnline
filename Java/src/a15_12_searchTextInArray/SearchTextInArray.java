package a15_12_searchTextInArray;

import java.util.Scanner;

public class SearchTextInArray {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] movies = {"Spirited Away","My Neighbor Totoro","Princess Mononoke","Howl's Moving Castle","Your Name","A Silent Voice","Akira","Ghost in the Shell","Weathering With You","The Girl Who Leapt Through Time","Paprika","The Garden of Words","My Hero Academia","Castle in the Sky"};

        SearchTextInArray searcher = new SearchTextInArray();

        int option = 0;

        while (option < 1 || option > 3) {
            System.out.println("1. Find first position");
            System.out.println("2. Find all positions");
            System.out.println("3. Find all elements");
            System.out.println("Option:");
            option = sc.nextInt();
        }

        sc.nextLine();

        System.out.print("Enter text to find: ");
        String text = sc.nextLine();

        if (option == 1) {
            int position = searcher.findFirstPosition(movies, text);
            System.out.println(position);
        } else if (option == 2) {
            int[] positions = searcher.findAllPositions(movies, text);

            System.out.print("[");
            for (int i = 0; i < positions.length; i++) {
                System.out.print(positions[i]);
                if (i < positions.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        } else {
            String[] elements = searcher.findAllElements(movies, text);

            System.out.print("[");
            for (int i = 0; i < elements.length; i++) {
                System.out.print(elements[i]);
                if (i < elements.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }

        sc.close();
    }

    public int findFirstPosition(String[] array, String text) {
        String textLower = text.toLowerCase();

        for (int i = 0; i < array.length; i++) {
            if (array[i].toLowerCase().contains(textLower)) {
                return i;
            }
        }
        return -1;
    }

    public int[] findAllPositions(String[] array, String text) {
        String textLower = text.toLowerCase();

        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i].toLowerCase().contains(textLower)) {
                count++;
            }
        }

        int[] positions = new int[count];
        int index = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i].toLowerCase().contains(textLower)) {
                positions[index] = i;
                index++;
            }
        }

        return positions;
    }

    public String[] findAllElements(String[] array, String text) {
        String textLower = text.toLowerCase();

        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i].toLowerCase().contains(textLower)) {
                count++;
            }
        }

        String[] elements = new String[count];
        int index = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i].toLowerCase().contains(textLower)) {
                elements[index] = array[i];
                index++;
            }
        }

        return elements;
    }
}