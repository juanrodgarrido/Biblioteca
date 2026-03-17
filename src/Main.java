

void main() {

    Scanner sn = new Scanner(System.in);
    GestorMediateca gestor1 = new GestorMediateca();
    boolean checker = false;

    while(!checker){
        System.out.println("""
                    ****** MENÚ PRINCIPAL ******
                    1. Mostrar la lista de productos\s
                    2. Añadir un producto\s
                    3. Modificar un título\s
                    4. Prestar un producto\s
                    5. Devolver un producto\s
                    6. Salir
                    ***********************""");

        int eleccion = sn.nextInt();
        sn.nextLine(); //Limpiamos el buffer
        switch(eleccion){
            case 1:
                gestor1.mostrarCatalogo();
                break;
            case 2:
                gestor1.addItem(sn);
                break;
            case 3:
                gestor1.modificarTitulo(sn);
                break;
            case 4:
                gestor1.prestarItem(sn);
                break;
            case 5:
                gestor1.devolverItem(sn);
                break;
            case 6:
                checker = true;
                System.out.println("SALIENDO DEL PROGRAMA");
                break;
            default:
                System.out.println("Elige una opción de la lista");
        }
    }
}
