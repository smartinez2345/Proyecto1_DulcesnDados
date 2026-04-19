package consola;
public abstract class Usuario {
    protected int id;
    protected String nombre;
    protected String email;
    protected String password;

    public Usuario(int id, String nombre, String email, String password) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    }

    public boolean login(String emailInput, String passwordInput) {
        return this.email.equals(emailInput) && this.password.equals(passwordInput);
    }
    
    
    public String getNombre() { return nombre; }
}


public class Cliente extends Usuario {
    private int puntosFidelidad;

    public Cliente(int id, String nombre, String email, String password) {
        super(id, nombre, email, password);
        this.puntosFidelidad = 0;
    }

    public void agregarPuntos(int puntos) {
        this.puntosFidelidad += puntos;
    }
    
    public int getPuntosFidelidad() { return puntosFidelidad; }
}