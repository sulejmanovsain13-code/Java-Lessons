// Домашка

public class Salam {
    public static void main(String[] args) {

        char[] chisla = {'1','2','3','4','5','6','7','8','9','0','1','3','9','4','7'};

        if (chisla.length < 13) {
            System.out.println(" Ошибка: должно быть минимум 13 цифр! ");
          return;  
        }

        int summa = 0;
        for (int i = 0; i < chisla.length; i++) {
            if (!Character.isDigit(chisla[i])) { // Маленькую подсказку с инета взял Агай))))
                System.out.println(" Ошибка:Недопустимый символ '" + chisla[i] + "'!");
                return;
            }
            summa = summa + chisla[i] - '0';
        }

        System.out.println("Сумма цифр: " + summa);
    }
}