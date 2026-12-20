public class Temperatiura {
    public static void main(String[] args){
		int[] temp = {18, 22, 25, 19, 30, 27, 21};
		int suma = 0;
		int tempMax = temp[0];
		int tempMin = temp[0]; 
		int contador = 0;
		
		for(int i = 0; i < temp.length; i++){
			suma += temp[i];
			tempMax = Math.max(tempMax,temp[i]);
			tempMin = Math.min(tempMin,temp[i]);
			contador ++;
		}
		double media = (double)suma / contador;
		System.out.printf("suma %d,media aproximada %.2f,máxima %d,mínima %d.%n",suma,media,tempMax,tempMin);
	}
}
