package dio1;

public class Salesman extends User{
	
	private int amountSales;
	
	public Salesman(String name, String email, String password) {
		super(name, email, password, false);
		this.amountSales = 0;
	}
	
	public int amountSales() {
        return amountSales;
    }
	
	public void realizarVenda() {
        amountSales++;
        System.out.println("Venda realizada. Total de vendas: " + amountSales);
    }
	
	public void consultarVendas() {
        System.out.println("Quantidade de vendas: " + amountSales);
    }
}
