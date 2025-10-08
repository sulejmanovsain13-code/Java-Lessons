// Домашка 
public class Salam{
	static public void main(String arg[]){
		String name = "salam aleykum";
        char[] symbol = new char[name.length()];

        for (int i = 0; i < name.length(); i++) {
            symbol[i] = name.charAt(i);
        }

        for (int i = 0; i < name.length(); i++) {
            if (symbol[i] >= 'a' && symbol[i] <= 'z') {
                symbol[i] = (char) (symbol[i] - 32);
            }
        }

        for (int i = 0; i < name.length(); i++) {
            if (symbol[i] != ' ') {
                System.out.print(symbol[i]);
            }
	    }
	}
}