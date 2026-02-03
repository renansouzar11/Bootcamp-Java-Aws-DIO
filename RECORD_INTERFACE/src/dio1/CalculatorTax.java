package dio1;

@FunctionalInterface
public interface CalculatorTax {
	// recebe um produto e devolve o valor do imposto
    double calculator(Product produto);
    
	// Lambda substitui classes e Cada regra é independente
	CalculatorTax food =
	        product -> product.value() * 0.01;

	CalculatorTax health =
			product -> product.value() * 0.015;

	CalculatorTax clothing =
			product -> product.value() * 0.025;

	CalculatorTax culture =
			product -> product.value() * 0.04;
}
