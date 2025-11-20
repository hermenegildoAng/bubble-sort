import java.util.Arrays;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BubbleSort {

    public static BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
    public static String entrada;

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        
        for (int i = 0; i < n - 1; i++) {
            boolean cambios = false; 
            
            for (int j = 0; j < n - i - 1; j++) {
                
                if (arr[j] > arr[j + 1]) {
                    
                    int aux = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = aux;
                    cambios = true;
                }
            }
            
            
            if (!cambios) {
                break;
            }
        }
    }

    public static void imprimir(int[] arreglo) {
        System.out.println(Arrays.toString(arreglo));
    }


    
    public static void main(String[] args)throws IOException {
        
        Files files = new Files(); 

        String fileNameInput;
        String fileNameOutput;
        int[] arregloDesordenado;

        System.out.println("----------------------------------------");
        System.out.print("Escribe el nombre del archivo para ordenar: ");
        fileNameInput = bufer.readLine();

        
        arregloDesordenado = files.fileToIntArray(fileNameInput);
        
        

       
        imprimir(arregloDesordenado);
        
       
        System.out.println("ordenar archivo");
        bubbleSort(arregloDesordenado);

        System.out.println(" Arreglo ordenado:");
        imprimir(arregloDesordenado);

        
        System.out.println("----------------------------------------");
        System.out.print("Escribe el nombre del archivo para guardarlo ya ordenado ");
        fileNameOutput = bufer.readLine();
        
        files.writeIntArrayToFile(fileNameOutput, arregloDesordenado);


    
}
}