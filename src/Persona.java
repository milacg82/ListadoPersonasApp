public class Persona {
    private int id;
    private String nombre;
    private String telefono;
    private String email;
    private static int numeroPersonas = 0;

    //Constructor vacio
    public Persona (){
        this.id = ++Persona.numeroPersonas;
    }
    //Contructores con argumentos
    public Persona (String nombre, String telefono, String email){
        this(); //Se llama al constructor vacio
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    public int getId(){
        return id;
    }

    public void setIdd(int id){
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
//Para que nos imprima los datos y no la dirección de memoria sobrescribimos el método toString de la super clase
    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Persona persona1 = new Persona("Juan Perez", "123456789", "juan@gmail.com");
        System.out.println(persona1);
    }
}
