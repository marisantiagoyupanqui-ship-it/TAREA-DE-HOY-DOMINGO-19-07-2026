package c05.p01;

class PruebaPersona {
    public static void main(String[] args) {
        Persona personal = new Persona();

        // Se imprimen los valores iniciales del objeto "personal"
        System.out.println("Nombre: " + personal.nombre);
        System.out.println("Ap. Paterno: " + personal.apellidoPaterno);
        System.out.println("Ap. Materno: " + personal.apellidoMaterno);
        System.out.println("Edad: " + personal.edad);
        System.out.println("Peso: " + personal.peso);

        // Se asignan valores a los campos del objeto "personal"
        personal.nombre = "Alex";
        personal.apellidoPaterno = "Torres";
        personal.apellidoMaterno = "Flores";
        personal.edad = 20;
        personal.peso = 56;

        // Se imprimen los valores del objeto "personal"
        System.out.println();
        System.out.println("Nombre: " + personal.nombre);
        System.out.println("Ap. Paterno: " + personal.apellidoPaterno);
        System.out.println("Ap. Materno: " + personal.apellidoMaterno);
        System.out.println("Edad: " + personal.edad);
        System.out.println("Peso: " + personal.peso);

    } // Fin del método main
} // Fin de la clase PruebaPersona