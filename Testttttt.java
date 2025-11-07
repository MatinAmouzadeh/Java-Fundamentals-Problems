package matin;
//import com.github.mfathi91.time.PersianDate;
import java.time.LocalDate;

public class Testttttt {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        //PersianDate persian = PersianDate.fromGregorian(today);

        System.out.println("Gregorian: " + today);
        //System.out.println("Persian: " + persian);
    }
}

