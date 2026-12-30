package gestion;

import java.util.Scanner;
import gestion.GestionBiblioteca;
import gestion.Libro;

public class Biblioteca {
 public static void main(String[] args) {
   
   Scanner entrada = new Scanner(System.in);
    
     System.out.print("Cual es el nombre de la biblioteca");
      String NBiblioteca = entrada.nextLine();
     
      GestionBiblioteca mensaje = new GestionBiblioteca(NBiblioteca);
      mensaje.Nombre();
      mensaje.EstadodBiblioteca();
    
     System.out.print("Cual es el nombre del titulo ");
     String titulo = entrada.nextLine();
      

     System.out.print("Cual es el nombre del autor ");
      String autor = entrada.nextLine();

     System.out.print("Cual es el año de lanzamiento ");
     int año = entrada.nextInt();

     System.out.print("Cual es el ISBN ");
     int isbn = entrada.nextInt();
     
      Libro mensajero = new Libro(titulo, autor, año, isbn);
      mensajero.NombreDTitulo();
      mensajero.NombreDAutor();
      mensajero.AñoDLanzamiento();
      mensajero.Isbndato();
     
      entrada.close();
 }
}
