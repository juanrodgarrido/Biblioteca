public class Revista extends ItemBiblioteca{

private int numeroEdicion;

public Revista(String titulo, boolean estadoPrestado, int numeroEdicion){
    super(titulo, estadoPrestado);
    this.numeroEdicion = numeroEdicion;
}

    @Override
    double calcularMulta(int diasRetraso) {
        return diasRetraso;
    }

    @Override
    int getDiasMaximosPrestamo() {
        return 7;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }


}
