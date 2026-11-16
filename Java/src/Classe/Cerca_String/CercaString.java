package Classe.Cerca_String;

public class CercaString {
    public static void main(String[] args) {
       
        //String text = "Bon dia, quin dilluns més...";
        String text = "nnnAAaaa";
        /*
        //Problema 1
        
        //Comptar quantes As hi ha al text
        int cont = 0;

        int index = 0;
        while (index < text.length()) {
            char c = text.charAt(index);
            if(c == 'A' || c == 'a'){
                cont++;
            }
            index ++;
        }
        System.out.println("Hi ha " + cont + "As.");
        */

        /*
        for(int i = 0; i < text.length(); i++){
            char ch = text.charAt(i);
            if(c == 'A' || c == 'a'){
                cont ++;
            }
        }
        System.out.println("Hi ha " + cont + "As.");
        */


        /*

        //Problema2 

        // el text conte una a?
        for(int i = 0; i < text.length(); i++){
            char ch = text.charAt(i);

            if(ch == 'a' || ch == 'A'){
                System.out.println("Si conte A");
                break;
            }
        }

        //verison classe
        boolean trobat = false;
        int index = 0;

        while (!trobat && index < text.length()) {
            char c = text.charAt(index);
            if(c == 'A' || c == 'a'){
                trobat = true;
            }
        }index++;
        if(trobat){
            System.out.println("Hi ha una A");
        }else{
            System.out.println("No hi ha cap A");
        }
        */

               
        // Problema 3
        // Comptar quantes lletres del text no són vocals

        String VOCALS = "AÁÀEÉÈIÍÌÏOÓÒÙUÜÚÄÖ";
        int comptadorNoVocals = 0;
        String textMajuscules = text.toUpperCase();

        for (int i = 0; i < textMajuscules.length(); i++) {
            char c = textMajuscules.charAt(i);
            
            if (!Character.isLetter(c)) {
                continue;
            }

            boolean esVocal = false;
            for(int j = 0; j < VOCALS.length();j++){
                if(!esVocal){
                    if (c == VOCALS.charAt(j)){
                        esVocal = true;
                    }
                }
            }
            if (!esVocal) {
                comptadorNoVocals++;
            }
        }

        System.out.println("Lletres que no són vocals: " + comptadorNoVocals);


    }
}
