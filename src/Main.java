

void main() {

    Scanner sn = new Scanner(System.in);
    GestorMediateca gestor1 = new GestorMediateca();
    boolean checker = false;

    int eleccion = 0;

    while (!checker) {
        System.out.println("""
                ****** MENÚ PRINCIPAL ******
                1. Mostrar la lista de productos\s
                2. Añadir un producto\s
                3. Modificar un título\s
                4. Prestar un producto\s
                5. Devolver un producto\s
                6. Salir
                ***********************""");

        boolean trycatch = false; //Declaro aquí el boolean para que en cada vuelta se ponga en false, si no lo hiciese solo podría cambiar el valor de eleccion una vez
        while (!trycatch) { //Envuelvo el try catch en un while interno para que no salte el menú principal cada vez que el usuario inserta algo que no sea un dígito
            try {
                eleccion = sn.nextInt();
                sn.nextLine(); //Limpiamos el buffer
                trycatch = true;
            } catch (InputMismatchException e) {
                System.out.println("Escribe un número válido");
                sn.nextLine(); //Limpio el buffer
            }
        }
        switch (eleccion) {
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
                break; //En realidad no hace falta el break del default pero le da consistencia

        }
    }

    sn.close();
}
