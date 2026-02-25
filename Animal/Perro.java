public class Perro extends Animal{

    protected String raza;
    
    public Perro(String nombre, int edad, String raza){
        super(nombre, edad);

        this.raza = raza;
    }
    @Override 
    public void hacerSonido(){
        System.out.println("El nombre es:" + nombre);
        System.out.println("La edad es: " + edad + "años");
        System.out.println("La raza es: " + raza);
        System.out.println("Sonido: Guau Guau");
    }

    
}