package c05.p07;

class Operaciones {

    public void mostrarDatos( int numero ){
        System.out.println( "Parámetros: int" );
    } // Fin del método mostrarDatos

    public void mostrarDatos( String texto ){
        System.out.println(
                "Parámetros: String");
    } // Fin del método mostrarDatos

    public void mostrarDatos( int numero,
                              String texto){
        System.out.println(
                "Parámetros: int, String");
    } // Fin del método mostrarDatos

    public void mostrarDatos( String texto,
                              int numero ){
        System.out.println(
                "Parámetros: String, int" );
    } // Fin del método mostrarDatos

} // Fin de la clase Operaciones