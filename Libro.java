package gestion;

//Autor federico ojeda 

public class Libro {
 
    private String titulo = ""; 
    private String autor = "";
    private int  año = 0;
    private int isbn = 0;
    
    /*Aca esta mi constructor y crea el libro uso el this para hacer referencia a mis variables
    * no puse nada en el parentesis de mi constructor libro 
    */ 
    public Libro(String titulo, String autor, int año, int isbn){
     this.titulo = "";
     this.autor = "";
     this.año = 0;
     this.isbn = 0;
    }
  // estos son mis metodos 
  public void NombreDTitulo(){
    System.out.println("El nombre del titulo es" + titulo);
  }
  
   public void NombreDAutor(){
    System.out.println("El nombre del autor es" + autor);
  }
   
   public void AñoDLanzamiento(){
    System.out.println("El año de lanzamiento fue " + año);
  }
  
   public void Isbndato(){
    System.out.println("El isbn es de" + isbn);
  }

}
