package laboratorio.Escenario1;

public class Panaderia {

    public static void main(String[] args) {

        SimpleList<String> shift = new SimpleList<>();

        shift.addLast("001");
        shift.addLast("002");
        shift.addLast("003");
        shift.addLast("004");
        shift.addLast("005");
        shift.addLast("006");
        shift.addLast("007");

        shift.mostrar();

        String turno = shift.verProximo();
        if (turno != null) {
            System.out.println("Próximo a atender: " + turno);
        }

        while (!shift.isEmpty()) {
            shift.remove();
            shift.mostrar();
        }
    }
}