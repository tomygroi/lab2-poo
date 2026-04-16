public class Main {
    public static void main(String[] args) {

        Cuenta cuenta1 = new Cuenta("Juan", "12345", 0.02, 1000);
        Cuenta cuenta2 = new Cuenta("Maria", "67890", 0.02, 500);
        cuenta1.ingreso(200);
        System.out.println("Saldo cuenta1 después de ingreso: " + cuenta1.getSaldo());

        cuenta1.extraccion(300);
        System.out.println("Saldo cuenta1 después de extracción: " + cuenta1.getSaldo());

        boolean resultado = cuenta1.transferencia(cuenta2, 400);

        if (resultado) {
            System.out.println("Transferencia realizada");
        } else {
            System.out.println("No se pudo realizar la transferencia");
        }

        System.out.println("Saldo cuenta1: " + cuenta1.getSaldo());
        System.out.println("Saldo cuenta2: " + cuenta2.getSaldo());
    }
}