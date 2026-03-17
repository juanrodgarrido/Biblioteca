public class Dvd extends ItemBiblioteca {

    private String director;


    public Dvd(String titulo, boolean estadoPrestado, String director){
        super(titulo, estadoPrestado);
        this.director = director;
    }


    @Override
    double calcularMulta(int diasRetraso) {
        return diasRetraso*2;
    }

    @Override
    int getDiasMaximosPrestamo() {
        return 3;
    }

    @Override
    public String getTipo() {
        return "DVD";
    }
}
