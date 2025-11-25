package usuarios;

import articulos.Articulo;

public class Administrador extends Usuario {
    public enum Rol {JEFE, VENDEDOR}
    private Rol rol;

    public Administrador(String nombreUsuario, String contrasenya, int id, int anyoNacimiento, Rol rol) {
        super(nombreUsuario, contrasenya, id, anyoNacimiento);
        this.rol = rol;
    }

    public Administrador() {
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public void asignarArticulo(Cliente cliente, Articulo articulo) {
        cliente.setArticulo(articulo);
    }

    public void retirarArticulo(Cliente cliente) {
        cliente.setArticulo(null);
    }

    @Override
    public String toString() {
        return "Administrador " + this.getNombreUsuario() + "(" + this.getId() + ")";
    }
}