public class Padre{
    protected String nombre;
    protected String edad;

    public Padre(String nombre,String edad){
        this.nombre=nombre;
        this.edad=edad;
    }

    public void hacerSonido(){
        System.out.println("Padre");
        System.out.println("Nombre "+this.nombre);
        System.out.println("Edad"+this.edad);
    }
}