public class Libro extends ItemBiblioteca{


    private String autor;

    public Libro(String titulo, boolean estadoPrestado, String autor){
        super(titulo, estadoPrestado);
        this.autor = autor;
    }


    @Override
    double calcularMulta(int diasRetraso) {
        return (double) diasRetraso /2;
    }

    @Override
    int getDiasMaximosPrestamo() {
        return 14;
    }

    @Override
    public String getTipo() {
        return "Libro";
    }
}
