// Домашка вторник

public class Shako{
    static public void main(String arg[]){
        String a = "i hate codding and this work";
        String[] words = a.split(" ");

        for(int i= words.length - 1; i>=0; i--){
        System.out.print(words[i] + " ");        
       }
 
        /*String a = "I love coding";

        for (int i = a.length() - 1; i >= 0; i--) {
            System.out.print(a.charAt(i));
        }*/
    }
}