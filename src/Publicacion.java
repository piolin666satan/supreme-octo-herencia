public class Publicacion {
    protected String titulo;
    protected String autor;


    public Publicacion(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public void mostrarFicha() {
        System.out.println("Título del libro es: " + this.titulo + "y el Autor es: " + this.autor);
    }
    //le decimos this para decirle que es el de esta clase en especifico
}