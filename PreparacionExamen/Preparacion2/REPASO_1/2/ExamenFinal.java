import java.util.Scanner;

public class ExamenFinal {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Introdueix número de notes:");
        int num = sc.nextInt();

        while (num < 1) {
            System.out.println("Introdueix número de notes:");
            num = sc.nextInt();
        }

        // se rellena con omplirVector
        int[] notes = new int[num];
        omplirVector(notes);

        //declarar vector de decimales
        double[] values = {12.5,8.75,15.0,8.75,-3.59,0,21.25,12.5,6.9,18.5,8.75,39.9};

        int option;
        double[] arrayDouble = new double[values.length];

        sc.nextLine();
        System.out.print("Frase: ");
        String frase = sc.nextLine();

        //crear una instancia
        ExamenFinal e = new ExamenFinal();

        do {
            System.out.println();
            menu();
            option = sc.nextInt();

            switch (option) {
                case 1:
                    mostra(notes);
                    break;
                case 2:
                    System.out.printf("Mitjana es: %.2f%n", calculaMitjana(notes));
                    if (comptaAprovats(notes) > 1) {
                        System.out.println("Hi ha " + comptaAprovats(notes) + " aprovats");
                    } else if (comptaAprovats(notes) == 1) {
                        System.out.println("Hi ha " + comptaAprovats(notes) + " aprovat");
                    } else {
                        System.out.println("No hi ha aprovats");
                    }
                    break;
                case 3:
                    System.out.println("La nota mes alta esta en la posicio: " + posicioMaxim(notes));
                    break;
                case 4:
                    System.out.printf("posicio a modificar: ");
                    int posicio = sc.nextInt();
                    System.out.printf("valor modificat: ");
                    int valor = sc.nextInt();
                    boolean modificat = modificaNota(notes, posicio, valor);
                    if (modificat) {
                        notes[posicio] = valor;
                        System.out.println("Modificat correctament");
                    } else {
                        System.out.println("No s'ha pogut modificar");
                    }
                    break;
                case 5:
                    int[] array = invertirVector(notes);
                    System.out.print("[");
                    for (int i = 0; i < array.length; i++) {
                        System.out.print(array[i]);
                        if (i < array.length - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.println("]");
                    break;
                case 6:
                    System.out.println("Segundo max: " + segonMaxim(values));
                    break;
                case 7:
                    System.out.println("Minimo:");
                    double min = sc.nextDouble();
                    System.out.println("Maximo:");
                    double max = sc.nextDouble();
                    arrayDouble = valorsEnRang(values, min, max);
                    if (arrayDouble == null) {
                        System.out.println("Rang invalid");
                    } else {
                        System.out.print("[");
                        for (int i = 0; i < arrayDouble.length; i++) {
                            System.out.print(arrayDouble[i]);
                            if (i < arrayDouble.length - 1) {
                                System.out.print(", ");
                            }
                        }
                        System.out.println("]");
                    }
                    break;
                case 8:
                    System.out.println("Numero:");
                    double number = sc.nextDouble();
                    System.out.println("El valor mes propre es: " + trobaMesProper(values, number));
                    break;
                case 9:
                    System.out.println("Divisor:");
                    int divisor = sc.nextInt();
                    arrayDouble = divideix(values, divisor);
                    if (divisor == 0) {
                        System.out.println("Cannot divide by zero");
                    } else {
                        System.out.print("[");
                        for (int i = 0; i < arrayDouble.length; i++) {
                            System.out.print(arrayDouble[i]);
                            if (i < arrayDouble.length - 1) {
                                System.out.print(", ");
                            }
                        }
                        System.out.println("]");
                    }
                    break;
                case 10:
                    arrayDouble = arrodoneixUnDecimal(values);
                    System.out.print("[");
                    for (int i = 0; i < arrayDouble.length; i++) {
                        System.out.print(arrayDouble[i]);
                        if (i < arrayDouble.length - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.println("]");
                    break;
                case 11:
                    int[] signes = comptaSignes(values);
                    System.out.println("Zeros: " + signes[0] + ", Positius: " + signes[1] + ", Negatius: " + signes[2] + ".");
                    break;
                case 12:
                    System.out.println("Hi ha " + e.comptaVocals(frase) + " vocals.");
                    System.out.println("Text sense vocals: " + e.senseVocals(frase));
                    break;
                case 13:
                    if (e.esPalindrom(frase)) {
                        System.out.println("Es palindrom");
                    } else {
                        System.out.println("No es palindrom");
                    }
                    break;
                case 14:
                    if (e.comptaParaules(frase) <= 1) {
                        System.out.println("Hay " + e.comptaParaules(frase) + " palabra en este texto");
                    } else {
                        System.out.println("Hay " + e.comptaParaules(frase) + " palabras en este texto");
                    }
                    break;
                case 15:
                    int[] vocal = e.comptaCadaVocal(frase);
                    System.out.println("a: " + vocal[0] + " e: " + vocal[1] + " i: " + vocal[2] + " o: " + vocal[3] + " u: " + vocal[4]);
                    break;
                case 16:
                    char[] v = new char[frase.length()];
                    e.ompleVector(v, frase);
                    e.mostraVector(v);
                    break;
                case 17:
                    sc.nextLine();
                    System.out.println("Frase para cambiar:");
                    String textNuevo = sc.nextLine();
                    frase = textNuevo;
                    System.out.println("Frase cambiada!");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option. Choose again:");
                    break;
            }
        } while (option != 0);


    }
    public static void menu() {
        System.out.println("NOTAS");
        System.out.println("1.Mostrar las notas");
        System.out.println("2.Calcular la media y contar los aprobados");
        System.out.println("3.Posición de la nota máxima");
        System.out.println("4.Modificar una nota (pide posición y valor)");
        System.out.println("5.Mostrar las notas en orden inverso");
        System.out.println("DECIMALES");
        System.out.println("6.Buscar el segundo valor más grande");
        System.out.println("7.Crear un vector con los valores de un rango (pide mínimo y máximo)");
        System.out.println("8.Buscar el valor más cercano a un número");
        System.out.println("9.Dividir los valores entre un entero");
        System.out.println("10.Redondear los valores a un decimal");
        System.out.println("11.Contar ceros, positivos y negativos");
        System.out.println("TEXTO");
        System.out.println("12.Contar vocales y mostrar el texto sin vocales");
        System.out.println("13.Comprobar si la frase es palíndromo");
        System.out.println("14.Contar las palabras");
        System.out.println("15.Contar cada vocal por separado");
        System.out.println("16.Copiar la frase en un vector de caracteres y mostrarlo");
        System.out.println("17.Cambiar la frase");
        System.out.println("0.Salir");
    }

    public static void omplirVector(int[] notes) {
        int nota = 0;
        for (int i = 0; i < notes.length; i++) {
            System.out.println("Introdueix nota a la posició [" + i + "]");
            nota = sc.nextInt();
            while (nota < 0 || nota > 10) {
                System.out.println("Introdueix nota a la posició [" + i + "]");
                nota = sc.nextInt();
            }
            notes[i] = nota;
        }
    }
    public static void mostra(int[] notes) {
        for (int i = 0; i < notes.length; i++) {
            System.out.println("Valor cel·la[" + i + "] -->" + notes[i]);
        }
    }
    public static double calculaMitjana(int[] notes) {
        double suma = 0;
        int cont = 0;
        for (int i = 0; i < notes.length; i++) {
            suma += notes[i];
            cont++;
        }
        return suma / notes.length;
    }
    public static int comptaAprovats(int[] notes) {
        int cont = 0;
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] >= 5) {
                cont++;
            }
        }
        return cont;
    }
    public static int posicioMaxim(int[] notes) {
        int notaAlta = 0;
        int pos = 0;
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] > notaAlta) {
                notaAlta = notes[i];
                pos = i;
            } else if (notes[i] == notaAlta) {
                pos = i;
            }
        }
        return pos;
    }
    public static boolean modificaNota(int[] notes, int posicio, int valor) {
        if (posicio >= notes.length || posicio < 0 || valor < 0 || valor > 10) {
            return false;
        } else {
            return true;
        }
    }
    public static int[] invertirVector(int[] notes) {
        int[] inv = new int[notes.length];
        for (int i = 0; i < notes.length; i++) {
            inv[i] = notes[notes.length - 1 - i];
        }
        return inv;
    }
    public static void mostraDecimals(double[] array) {
        if (array.length == 0) {
            System.out.println("[]");
        } else {
            System.out.print("[");
            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i]);
                if (i < array.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print("]");
        }
    }
    public static double segonMaxim(double[] array) {
        double max = array[0];
        double segundoMax = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                segundoMax = max;
                max = array[i];
            } else if (array[i] < max && segundoMax < array[i]) {
                segundoMax = array[i];
            }
        }
        return segundoMax;
    }
    public static double[] valorsEnRang(double[] array, double min, double max) {
        if (min > max) {
            return null;
        } else {
            int comptador = 0;
            for (int i = 0; i < array.length; i++) {
                if (array[i] >= min && array[i] <= max) {
                    comptador++;
                }
            }
            double[] valor = new double[comptador];
            int pos = 0;
            for (int i = 0; i < array.length; i++) {
                if (array[i] >= min && array[i] <= max) {
                    valor[pos++] = array[i];
                }
            }
            return valor;
        }
    }

    public static double trobaMesProper(double[] array, double number) {
        double prop = array[0];
        for (int i = 0; i < array.length; i++) {
            if (Math.abs(array[i] - number) < Math.abs(prop - number)) {
                prop = array[i];
            } else if ((array[i] - number) == 0) {
                prop = array[i];
                break;
            }
        }
        return prop;
    }
    public static double[] divideix(double[] array, int divisor) {
        double[] div = new double[array.length];
        int pos = 0;
        if (divisor == 0) {
            return null;
        } else {
            for (int i = 0; i < array.length; i++) {
                div[pos++] = array[i] / divisor;
            }
        }
        return div;
    }
    public static double[] arrodoneixUnDecimal(double[] array) {
        double[] dec = new double[array.length];
        int pos = 0;
        for (int i = 0; i < array.length; i++) {
            dec[pos++] = Math.round(array[i] * 10.0) / 10.0;
        }
        return dec;
    }
    public static int[] comptaSignes(double[] array) {
        int contPos = 0;
        int contNeg = 0;
        int contZero = 0;
        int[] contador = new int[3];
        for (int i = 0; i < array.length; i++) {

            if (array[i] < 0) {
                contNeg++;
            } else if (array[i] > 0) {
                contPos++;
            } else {
                contZero++;
            }
        }
        contador[2] = contPos;
        contador[1] = contNeg;
        contador[0] = contZero;
        return contador;
    }
    public static boolean esVocal(char c) {
        c = Character.toLowerCase(c);
        String vocals = "aeiouàèéíòóúü";
        if (Character.isLetter(c)) {
            for (int i = 0; i < vocals.length(); i++) {
                char voc = vocals.charAt(i);
                if (c == voc) {
                    return true;
                }
            }
        }
        return false;
    }
    public int comptaVocals(String frase) {
        int cont = 0;
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if (esVocal(c)) {
                cont++;
            }
        }
        return cont;
    }
    public String senseVocals(String frase) {
        String textoSinVocal = "";
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if (!esVocal(c)) {
                textoSinVocal += c;
            }
        }
        return textoSinVocal;
    }
    public boolean esPalindrom(String frase) {
        String neta = frase.toLowerCase().replace(" ", "");
        for (int i = 0; i < neta.length() / 2; i++) {
            if (neta.charAt(i) != neta.charAt(neta.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
    public int comptaParaules(String frase) {
        int cont = 0;
        boolean enPalabra = false;
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if (Character.isLetter(c) && !enPalabra) {
                cont++;
                enPalabra = true;
            } else if (!Character.isLetter(c)) {
                enPalabra = false;
            }
        }
        return cont;
    }
    public void ompleVector(char[] v, String frase) {
        int pos = 0;
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            v[pos++] = c;
        }
    }
    public void mostraVector(char[] v) {
        System.out.print("[");
        for (int i = 0; i < v.length; i++) {
            System.out.print(v[i]);
            if (i < v.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public int[] comptaCadaVocal(String frase) {
        int[] vocal = new int[5];
        // pos0 a, pos1 e, pos2 i, pos3 o, pos4 u
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if (c == 'a' || c == 'A') {
                vocal[0]++;
            }
            if (c == 'e' || c == 'E') {
                vocal[1]++;
            }
            if (c == 'i' || c == 'I') {
                vocal[2]++;
            }
            if (c == 'o' || c == 'O') {
                vocal[3]++;
            }
            if (c == 'u' || c == 'U') {
                vocal[4]++;
            }
        }
        return vocal;
    }
}