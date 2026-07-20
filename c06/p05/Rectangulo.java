package c06.p05;

public class Rectangulo {
    private int base;
    private int altura;

    public Rectangulo() {
        base = 1;
        altura = 1;
    } // Fin del constructor

    public Rectangulo(int pBase, int pAltura) {
        base = pBase;
        altura = pAltura;
    } // Fin del constructor

    public void imprimirCampos() {
        System.out.println( "Base: " + base );
        System.out.println( "Altura: " + altura);
        System.out.println();
    } // Fin del método imprimirCampos

} // Fin de la clase Rectangulo