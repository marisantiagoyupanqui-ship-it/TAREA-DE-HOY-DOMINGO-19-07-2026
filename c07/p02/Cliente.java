package c07.p02;

public class Cliente extends Persona{

    private int numeroDeCliente;

    public Cliente(){
        setNombre("");
        setApellidoPaterno("");
        setApellidoMaterno("");
        numeroDeCliente = 0;
    } // Fin del constructor

    public int getNumeroDeCliente(){
        return numeroDeCliente;
    } // Fin del método getNumeroDeCliente

    public void setNumeroDeCliente(
            int pNumeroDeCliente){
        numeroDeCliente = pNumeroDeCliente;
    } // Fin del método setNumeroDeCliente

    public void imprimirCampos() {
        System.out.println( "Cliente:" +
                "\n\tnombre = " + getNombre() +
                "\n\tapellidoPaterno = " +
                getApellidoPaterno() +
                "\n\tapellidoMaterno = " +
                getApellidoMaterno() +
                "\n\tnumeroDeCliente = " +
                numeroDeCliente );
    } // Fin del método imprimirCampos

} // Fin de la clase Cliente