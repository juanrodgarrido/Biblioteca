import java.util.concurrent.ThreadLocalRandom;

public abstract class ItemBiblioteca {

    private int id;
    private String titulo;
    private boolean estadoPrestado; //Se inicializa en false por defecto



    public ItemBiblioteca(String titulo){ //Al no poner en el constructor el estadoPrestado será false para cualquier objeto que se cree
        this.id = ThreadLocalRandom.current().nextInt((int) Math.pow(2, 4), (int) Math.pow(2, 8)); //No es la forma más optima de crear un ID único ya que se pueden repetir pero es cómodo en este caso
        this.titulo = titulo;

    }


    public int getId() {
        return id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean isEstadoPrestado() {
        return estadoPrestado;
    }

    public void setEstadoPrestado(boolean estadoPrestado) {
        this.estadoPrestado = estadoPrestado;
    }

    @Override
    public String toString() {
        String estado = estadoPrestado ? "Prestado" : "Disponible";
        return "[" +getTipo()+"] ID: " + id + " | Titulo: " + titulo + " | Estado: " + estado;
    }

    public abstract double calcularMulta(int diasRetraso);

    public abstract int getDiasMaximosPrestamo();

    public abstract String getTipo();
}
