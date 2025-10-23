
//Rachit Sanjel
import java.util.Scanner;

public class zodiac_finder {
   public static void main(String[] args) {
      // create a scanner before use it
      Scanner input = new Scanner(System.in);

      

      // Read two input from the user

      int month = 0;
      int day = 0;

      boolean validMonth = true;
      boolean validDay = true;

      System.out.println("What is your birth month (1-12)");
      month = input.nextInt();

      // check the month
      if (month < 1 || month > 12) {
         System.out.println("invalid month");
         System.exit(1);

      }

      System.out.println("What is your birth day (1-31)");
      day = input.nextInt();

      // check the day
      int maxDay = 31;
      if (month == 4 || month == 5 || month == 9 || month == 11) {
         maxDay = 30;
      }
      if (month == 2) {
         maxDay = 29;
      }
      if (validMonth && (day < 1 || day > maxDay)) {
         System.out.println("Invalid Day");
         validDay = false;
         System.exit(1);
      }
      // looking for zodiac
      if ((month == 3 || month == 4) && ((month == 3 && day >= 21) || (month == 4 && day <= 19))) {
         System.out.println("Arie");
      } else if ((month == 4 || month == 5) && ((month == 4 && day >= 20) || (month == 5 && day <= 20))) {
         System.out.println("Taurus");
      }

      else if ((month == 5 || month == 6) && ((month == 5 && day >= 21) || (month == 6 && day <= 20))) {
         System.out.println("Gemini");
      } else if ((month == 6 || month == 7) && ((month == 6 && day >= 21) || (month == 7 && day <= 22))) {
         System.out.println("Cancer");
      } else if ((month == 7 || month == 8) && ((month == 7 && day >= 23) || (month == 8 && day <= 22))) {
         System.out.println("Leo");
      } else if ((month == 8 || month == 9) && ((month == 8 && day >= 23) || (month == 9 && day <= 22))) {
         System.out.println("Virgo");
      } else if ((month == 9 || month == 10) && ((month == 9 && day >= 23) || (month == 10 && day <= 22))) {
         System.out.println("Libra");
      } else if ((month == 10 || month == 11) && ((month == 10 && day >= 23) || (month == 11 && day <= 21))) {
         System.out.println("Scorpio");
      } else if ((month == 11 || month == 12) && ((month == 11 && day >= 22) || (month == 12 && day <= 21))) {
         System.out.println("Sagittarius");
      } else if ((month == 12 || month == 1) && ((month == 12 && day >= 22) || (month == 1 && day <= 19))) {
         System.out.println("capricon");
      } else if ((month == 1 || month == 2) && ((month == 1 && day >= 20) || (month == 2 && day <= 18))) {
         System.out.println("Aquarius");
      } else if ((month == 2 || month == 3) && ((month == 2 && day >= 19) || (month == 3 && day <= 20))) {
         System.out.println("Pisces");
      }

   }
}
