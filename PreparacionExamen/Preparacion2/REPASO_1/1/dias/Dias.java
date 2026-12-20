public class Dias {
    public static void main(String[]args){
		String[] array = {"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
		
		System.out.println("El primero es: " + array[0]);
		System.out.println("El ultimo es: " + array[array.length-1]);
		System.out.println("La cantidad es: " + array.length);
		int cont = 0;
		for(String dia:array){// int dia; dia < array.length; dia++
			cont ++;
		}
		System.out.println("Total(con for): " + cont);
	}
}
