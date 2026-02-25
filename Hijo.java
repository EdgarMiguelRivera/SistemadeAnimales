public class Hijo extends Padre{
    protected String raza;

    public Hijo(String nombre,String edad,String raza){
        super(nombre,edad);
        this.raza=raza;
    }

    @Override
    public void hacerSonido(){
        System.out.println("..............");  
        System.out.println("Hijo");
        System.out.println("Nombre "+this.nombre);
        System.out.println("Edad"+this.edad);
        System.out.println("Raza"+this.raza);
        System.out.println("El animal hace un sonido");
    }
}