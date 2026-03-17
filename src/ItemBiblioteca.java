import java.util.concurrent.ThreadLocalRandom;

public abstract class ItemBiblioteca {

    private int id;
    private String titulo;
    private boolean estadoPrestado = false;



    public ItemBiblioteca(String titulo, boolean estadoPrestado){
        this.id = ThreadLocalRandom.current().nextInt((int) Math.pow(2, 4), (int) Math.pow(2, 8));
        this.titulo = titulo;
        this.estadoPrestado = estadoPrestado;
    }


    public int getId() {
        return id;
    }


    public String getTitulo() {
        return titulo;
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
        return "[" + getTipo() + "] ID: " + id + " | Titulo: " + titulo + " | Estado: " + estado;
    }

    abstract double calcularMulta(int diasRetraso);

    abstract int getDiasMaximosPrestamo();

    public abstract String getTipo();
}
