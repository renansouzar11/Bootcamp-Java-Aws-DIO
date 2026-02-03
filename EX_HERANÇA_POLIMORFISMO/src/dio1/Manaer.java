package dio1;

public class Manaer extends User {

	public Manaer(String name, String email, String password) {
        super(name, email, password, true);
    }

    public void financialReport() {
        System.out.println("Relatório financeiro gerado.");
    }

    public void consultSales() {
        System.out.println("Consultando vendas do sistema.");
    }
}