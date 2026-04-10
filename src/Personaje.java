import java.io.IOException;
import java.util.Scanner;
public class Personaje {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        TextFileWriter writer = new  //este si tiene el escanner integrado el del otro lado no lo tiene
                TextFileWriter("personaje.txt");
        String nombre, ano, caracteristicas, objetos, actual, muerte;

        System.out.println("Ficha del tiempo de tu personaje favorito");

        System.out.println("Cual es tu personaje favorito");

        nombre=scanner.nextLine();

        System.out.println("cual es el anio de nacimiento del personaje");

        ano= scanner.nextLine();

        System.out.println("cuales son las cosas caracteristicas de tu personaje");

        caracteristicas= scanner.nextLine();

        System.out.println("cuales son los objetos que mas puede caracterizar a tu personaje");

        objetos= scanner.nextLine();

        System.out.println("en la actualidad con que valores o dones podrias describir a tu perosnaje");

        actual= scanner.nextLine();

        System.out.println("si tu perosnaje sigue vivo como cree que seria su final o en el caso de que este muerto como fue su final");

        muerte= scanner.nextLine();

        scanner.close();
        try {
            writer.openFile();

            writer.writeToFile("ficha del tiempo de personaje\n\n");

            writer.writeToFile("personaje favorito " + nombre + "\n");

            writer.writeToFile("fecha de nacimiento " + ano + "\n");

            writer.writeToFile("cosas caracteristicas del personaje " + caracteristicas + "\n");

            writer.writeToFile("objetos caractreristicos del personaje " + objetos + "\n");

            writer.writeToFile("que valores o dones caracterizan a tu perosnaje " + actual + "\n");

            writer.writeToFile("el final de tu personaje fue o seria " + muerte + "\n");

            System.out.println("datos del personaje correctamente guardados en Personaje.txt");

        } catch (IOException e) {
            System.err.println("error" + e.getMessage());
        }finally {
            try {
                writer.closeFile();
            }catch (IOException e){
                System.err.println("error al cerrar" + e.getMessage());

            }


















        }


    }

}
