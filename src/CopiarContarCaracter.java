import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;
public class CopiarContarCaracter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int caracteres = 0;

        System.out.println("Introduce el programa de inicio: (inicio.txt)");
        String inicio = sc.nextLine();

        System.out.println("Introduce el programa de fin: (fin.txt)");
        String fin = sc.nextLine();

        try(BufferedReader lector = new BufferedReader(new FileReader(inicio));
            BufferedWriter escritor = new BufferedWriter(new FileWriter(fin))){
            String linea;
            char c;

            while ((linea = lector.readLine()) != null) {
                for (int i = 0; i < linea.length(); i++) {
                    //recorre la linea y va escribinedo por caracter
                    c =linea.charAt(i);
                    escritor.write(c);
                    caracteres++;
                }
                escritor.write("\n");
            }

            //al acabar se muestra el numeero de caracteres coiados

            System.out.println("Numero de caracteres copiados: " + caracteres);

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}