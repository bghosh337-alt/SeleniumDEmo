package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	// Method to generate a random number up to 1000
	public int getRandomNumber() {
		Random random = new Random();
		int randomCount = random.nextInt(1000);
		return randomCount;
	}

	// Method to get the current date in "dd-MM-yyyy" format
	public String getCurrentDate() {
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String currentDate = sim.format(date);
		return currentDate;

	}

	// Method to get an expected date (30 days ahead) in "dd-MM-yyyy" format
	public String getExpectedDate() {
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String expecteddate = sim.format(cal.getTime());
		return expecteddate;
	}

	public char randomAlphabet() {
		char letter;
		Random rand = new Random();
		if (rand.nextBoolean()) {
			letter = (char) ('a' + rand.nextInt(26));
		} else {
			letter = (char) ('A' + rand.nextInt(26));
		}
		return letter;

	}

}