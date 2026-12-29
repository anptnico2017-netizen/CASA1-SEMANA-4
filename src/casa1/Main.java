package casa1;

public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Usuario("jperez", "jperez@correo.com");
        Usuario u2 = new Usuario("mrojas", "mrojas@correo.com");
        Usuario u3 = new Usuario("lvera", "lvera@correo.com");
        Usuario u4 = new Usuario("dquispe", "dquispe@correo.com");

        System.out.println(u1.resumen());
        System.out.println(u2.resumen());
        System.out.println(u3.resumen());
        System.out.println(u4.resumen());
        System.out.println("Total de usuarios: " + Usuario.getContadorUsuarios());
    }
}
