package a15_09_convertToUpperCase;

public class ConvertToUpperCase {
    public static void main(String[] args) {
        String[] marvelCharacters = {"Iron Man","Captain America","Hulk","Spider-Man","Thor","Black Widow","Wolverine","Deadpool","Doctor Strange","Black Panther"};

        ConvertToUpperCase converter = new ConvertToUpperCase();
        String[] upperCaseArray = converter.convertToUpperCase(marvelCharacters);
        System.out.print("[");
        for (int i = 0; i < upperCaseArray.length; i++) {
            System.out.print(upperCaseArray[i]);
            if (i < upperCaseArray.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public String[] convertToUpperCase(String[] array) {
        String[] result = new String[array.length];

        for (int i = 0; i < array.length; i++) {
            result[i] = array[i].toUpperCase();
        }

        return result;
    }
}
