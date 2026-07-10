package matin;

import java.time.LocalDate;
import com.github.mfathi91.time.PersianDate;

public class javaFx {
	  public static void main(String[] args) {
	        LocalDate today = LocalDate.now();
	        PersianDate persian = PersianDate.fromGregorian(today);

	        System.out.println("Gregorian: " + today);
	        System.out.println("Persian:   " + persian);
	    }
	
	
}
