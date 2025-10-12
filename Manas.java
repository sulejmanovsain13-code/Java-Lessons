// Домашка

public class Manas{
	public static boolean isPalindrome(String word) {
        String reversed = new StringBuilder(word).reverse().toString();
        return word.equals(reversed);}

	static public void main(String arh[]){
		String a = "казак топот дом level мир bmb grty";
		String[] words = a.split(" ");

		for(int i=0; i<words.length; i++){
			if (isPalindrome(words[i])){
				System.out.println(words[i]);
			}
		}
	}
}
 



