package algo.winddata;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

/**
 * Retrieves wind data from a weather station file.
 */
public class WindDataHandler {

    private final HashMap<LocalDate, List<Double>> windSpeedMap= new HashMap<>();
	/**
	 * Load wind data from file.
	 * @param filePath path to file with weather data
	 * @throws IOException if there is a problem while reading the file
	 */

	public void loadData(String filePath) throws IOException {
		List<String> fileData = Files.readAllLines(Paths.get(filePath));  //O(n)

            //hämta datum
            LocalDate date=LocalDate.parse(parts[0]); //+O(log n)

            //hämta vindhästighet(kolumn 5)
            double windSpeed=Double.parseDouble(parts[4]); //+O(log n)

            // skapa lista om datum saknas
            windSpeedMap.putIfAbsent(date, new ArrayList<>()); //+O(log n)

            //lägg till värdet i listan
            windSpeedMap.get(date).add(windSpeed); //+O(log n)
        //Total: 0(nlog n)


        // approved-status
            boolean speedApproved= parts[5].equals("1");

            boolean dirctionApproved= parts[5].equals("1");


        }

	}








	/**
	 * Search for average wind speed for dates. Result is sorted by date (ascending).
	 * When searching from 2000-01-01 to 2000-01-03 the result should be:
	 * 2000-01-01 average wind speed: 4.29 m/s
	 * 2000-01-02 average wind speed: 6.48 m/s
	 * 2000-01-03 average wind speed: 5.74 m/s
	 *
	 * @param dateFrom start date (YYYY-MM-DD) inclusive
	 * @param dateTo   end date (YYYY-MM-DD) inclusive
	 * @return average wind speed for each date, sorted by date
	 */
	public List<String> averageWindSpeed(LocalDate dateFrom, LocalDate dateTo) {
        List<String> result= new ArrayList<>();
        //kontrollera felaktigt datumintervall
    if(dateFrom.isAfter(dateTo)){
        return result;
    }

		//hämta alla datum i intervallet
        NavigableMap <LocalDate,List<Double>>  dateRange=
                windSpeedMap.subMap(dateFrom,true,dateTo,true);
        //Loopa genom varje datum
        for (Map.Entry<LocalDate,List <Double>> entry:dateRange.entrySet(){
            LocalDate date=entry.getKey();
        }
		return null;  //O(1)
	}

	/**
	 * Search for percentage of approved values (for both wind speed and wind direction) for dates.
	 * When searching from 2000-01-01 to 2000-01-03 the result should be:
	 * 2000-01-01: 33.33 % approved values
	 * 2000-01-02: 34.78 % approved values
	 * 2000-01-03: 34.78 % approved values
	 *
	 * @param dateFrom start date (YYYY-MM-DD) inclusive
	 * @param dateTo   end date (YYYY-MM-DD) inclusive
	 * @return approved values for each date, sorted by date
	 */
	public List<String> approvedValues(LocalDate dateFrom, LocalDate dateTo) {
        List<String> result = new ArrayList<>();

        //felaktig intervall
        if (dateFrom.isAfter(dateTo)) {
            return result;
        }

        //hämta datumintervall
        NavigableMap<LocalDate, Integer> dateRange = totalMap.subMap(dateFrom, true, dateTo, true);

        //loopa genom datum
        for (Map.Entry<LocalDate, Integer> entry : dateRange.entrySet()) {
            LocalDate date = entry.getKey();
            int total = entry.getValue();

            int approved = approvedMap.getOrDefault(date, 0);


		return null;  //O(1)
	}

	/**
	 * Search for highest wind speed for dates.
	 * When searching from 2000-01-01 to 2000-01-03 the result should be:
	 * 2000-01-01 05:00: 5.0 m/s
	 * 2000-01-02 11:00: 9.0 m/s
	 * 2000-01-03 17:00: 9.0 m/s
	 *
	 * @param dateFrom start date (YYYY-MM-DD) inclusive
	 * @param dateTo   end date (YYYY-MM-DD) inclusive
	 * @return highest wind speed for each date, sorted by date
	 */
	public List<String> highestWindSpeed(LocalDate dateFrom, LocalDate dateTo) {

		//TODO: Implement method
		return null;  //O(1)
	}
}