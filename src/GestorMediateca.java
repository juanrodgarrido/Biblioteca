
import java.util.ArrayList;
import java.util.Scanner;


public class GestorMediateca {
    private ArrayList<ItemBiblioteca> lista;

    public GestorMediateca(){
        this.lista = new ArrayList<>();
        productosIniciales();
    }

    public void addItem(Scanner sn){
        boolean checker = false;
        int eleccion = 0;
        while(!checker){
            System.out.println("¿Qué quieres añadir? \n 1. Libro \n 2. Revista \n 3. DVD \n 4. Volver atrás");
            eleccion = pedirNumero(sn);
        switch(eleccion){
            case 1:
                addLibro(sn);
                checker = true; //Podría quitar esta línea para que una vez añadas un libro sigas en el menú de añadir, pero me tiene más sentido que vuelva al menú principal
                break;
            case 2:
                addRevista(sn);
                checker = true;
                break;
            case 3:
                addDvd(sn);
                checker = true;
                break;
            case 4:
                checker = true;
                break;
            default:
                System.out.println("Opción incorrecta, por favor, elige una de la lista");
            }
        }
    }

    public void modificarTitulo(Scanner sn){
        ItemBiblioteca producto = buscarId(sn);

        if(producto != null){
            System.out.println("Escribe el nuevo título:");
            producto.setTitulo(sn.nextLine());
            System.out.println("Título cambiado");
        }else{
            System.out.println("No se ha encontrado el producto");
        }


    }

    public void prestarItem(Scanner sn){

        ItemBiblioteca producto = buscarId(sn);

        if(producto == null){
            System.out.println("No se ha encontrado el producto");
            return;
        }

        if(!producto.isEstadoPrestado()){
            producto.setEstadoPrestado(true);
            System.out.println("Producto prestado correctamente. Días restantes para devolverlo: "+producto.getDiasMaximosPrestamo());
        }else{
            System.out.println("El producto ya está prestado!");
        }

    }

    public void devolverItem(Scanner sn){
        ItemBiblioteca producto = buscarId(sn);

        if(producto == null){
            System.out.println("No se ha encontrado el producto");
            return;
        }

        if(producto.isEstadoPrestado()){
            System.out.println("Cuantos días llevas con el producto?");
            int diasPrestamo = pedirNumero(sn);
            int cuentaDeuda = diasPrestamo - producto.getDiasMaximosPrestamo();
            if(cuentaDeuda > 0){
                System.out.println("Te has pasado por "+cuentaDeuda+" días, lo que implica una multa de: "+producto.calcularMulta(cuentaDeuda)+"€");
            }
            producto.setEstadoPrestado(false);
            System.out.println("Has devuelto el producto correctamente");
        }else{
            System.out.println("El producto no está prestado actualmente");
        }
    }

    private ItemBiblioteca buscarId(Scanner sn){ //Metodo interno para encontrar un producto por su ID
        System.out.println("¿Cúal es el ID del producto?");
        int idBuscar = pedirNumero(sn);
        for(ItemBiblioteca producto : this.lista){
            if(idBuscar == producto.getId()){
                return producto;
            }
        }

        return null; //Si salimos del bucle y no encontramos el producto devolvemos null

    }

    private void addLibro(Scanner sn){

        String titulo = preguntarTitulo(sn);
        System.out.println("¿Cúal es el autor?");
        String autor = sn.nextLine();

        this.lista.add(new Libro(titulo, autor));
    }

    private void addDvd(Scanner sn){

        String titulo = preguntarTitulo(sn);
        System.out.println("¿Cúal es el director?");
        String director = sn.nextLine();

        this.lista.add(new Dvd(titulo, director));
    }

    private void addRevista(Scanner sn){

        String titulo = preguntarTitulo(sn);
        System.out.println("¿Cúal es el numero de edición?");
        int numEdicion = pedirNumero(sn);

        this.lista.add(new Revista(titulo, numEdicion));
    }

    private String preguntarTitulo(Scanner sn){ //Metodo interno para preguntar el título, haciendo que el programa sea más modular ya que lo usaremos en varios metodos.
        System.out.println("¿Cúal es el título?");
        return sn.nextLine();
    }

    private int pedirNumero(Scanner sn){ //Metodo interno para pedir un numero entero. Me ahorro tener que construir toda esta estructura cada vez que quiera pedir un numero volviendo el programa más modular

        boolean checker = false;
        int eleccion = 0;

        while(!checker){
            try{
                eleccion = Integer.parseInt(sn.nextLine()); //Uso nextLine() y parseo para evitar la falta de salto de linea del nextInt()
                checker = true;
            }catch(NumberFormatException e){ //Utilizo el try catch para comprobar que el usuario no introduce texto, ya que daría error al parsear
                System.out.println("Debes poner un numero válido");
            }
        }

        return eleccion;
    }


    public void mostrarCatalogo(){
        for(ItemBiblioteca producto : this.lista){
            System.out.println(producto);
        }
    }

    private void productosIniciales(){
        this.lista.add(new Revista("El corazon", 6));
        this.lista.add(new Dvd("Harry Potter",  "J.K. Rowling"));
        this.lista.add(new Libro("El señor de los Anillos", "J.R.R. Tolkien"));
    }
}
