package gestion;
/*
 *Autor federico ojeda programador contratado por la biblioteca
 */

public class GestionBiblioteca{
  
    public String NBiblioteca = ""; 
    private int CDLibros = 0;
    public boolean BibliotecaAbierta = true;

    public GestionBiblioteca(String NBiblioteca){
      this.NBiblioteca = NBiblioteca;

    }
     //incremento 
     private void Registro(){
      CDLibros++;
    }

      public void Nombre(){
        System.out.println(" El nombre de la Biblioteca es " + NBiblioteca);
     }

     public void EstadodBiblioteca(){
      BibliotecaAbierta = true; 
      System.out.println("La biblioteca esta abierta ");
     } 

     public void CerrarBiblioteca(){
       BibliotecaAbierta = false;
     }
  }