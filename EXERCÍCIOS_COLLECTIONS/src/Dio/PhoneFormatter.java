package Dio;

import java.util.Optional;

public class PhoneFormatter {
	
	// método público que será usado pela Main
    public static Optional<String>formatar(String entry) {
		
    	//Remove tudo que NÃO é número
    	String numbers = entry.replaceAll("\\D", "");
    	
    	//Decide com base na quantidade de dígitos
    	switch (numbers.length()) {
    		case 8:
    			return Optional.of(formatarFixoSemDDD(numbers));
    		case 10:
    			return Optional.of(formatarFixoComDDD(numbers));
    		case 9:
    			return Optional.of(formatarCelularSemDDD(numbers));
    		case 11:
    			return Optional.of(formatarCelularComDDD(numbers));
    		default:
    			return Optional.empty();
    		
    	}
    }
    
    private static String formatarFixoSemDDD(String n) {
    	return n.substring(0,4)+ "-"+ n.substring(4);
    }
    private static String formatarFixoComDDD(String n) {
    	return "(" + n.substring(0,2) + ")"
    			+ n.substring(2,6) + "-"
    			+ n.substring(6);
    }
    private static String formatarCelularSemDDD(String n) {
    	return n.substring(0,5)+ "-"+ n.substring(5);
    }
    private static String formatarCelularComDDD(String n) {
    	return "(" + n.substring(0,2) + ")"
    			+ n.substring(2,7) + "-"
    			+ n.substring(7);
    }
}
