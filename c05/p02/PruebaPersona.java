package c05.p02;

class PruebaPersona {
    public static void main(String[] args) {
        Persona personal = new Persona();

        // Se imprimen los valores iniciales del objeto "personal"
        personal.imprimirCampos();
        System.out.println();

        // Se asignan valores a los campos del objeto "personal"
        personal.nombre = "Alex";
        personal.apellidoPaterno = "Torres";
        personal.apellidoMaterno = "Flores";
        personal.edad = 20;
        personal.peso = 56;

        // Se imprimen los valores del objeto "personal"
        personal.imprimirCampos();

    } // Fin del método main
} // Fin de la clase PruebaPersona