package algo.winddata;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.ArrayList;

/**
 * Retrieves wind data from a weather station file.
 */
public class WindDataHandler {
    private final TreeMap<LocalDate, List<Double>> windSpeedMap= new TreeMap<>();
    private final TreeMap<LocalDate, Integer> totalMeasurmentsMap= new TreeMap<>();
    private final TreeMap<LocalDate, Integer> approvedMeasurementsMap= new TreeMap<>();



	/**
	 * Load wind data from file.
	 * @param filePath path to file with weather data
	 * @throws IOException if there is a problem while reading the file
	 */

	public void loadData(String filePath) throws IOException {
		List<String> fileData = Files.readAllLines(Paths.get(filePath));  //O(n)
        for (String data:fileData){ //+O(n)

            String[] parts=data.split(";"); // O(1)

            LocalDate date= LocalDate.parse(parts[0]); //0(1)
            double windSpeed=Double.parseDouble(parts[4]); //O(1)


            // skapa lista om datum saknas
            windSpeedMap.putIfAbsent(date, new ArrayList<>()); // O(log n)

            //lägg till värdet i listan
            windSpeedMap.get(date).add(windSpeed); //O(log n)+ O(1)


        // approved-status
            boolean speedApproved= parts[3].equals("G"); //O(1)
            boolean directionApproved= parts[5].equals("G"); //O(1)


        // total antal värden
        totalMeasurmentsMap.put(date,totalMeasurmentsMap.getOrDefault(date,0)+1); //O(log n)
            //"Räkna hur många mätningar som finns för varje datum"

        //approved värden
        if (speedApproved && directionApproved){
            approvedMeasurementsMap.put(date,approvedMeasurementsMap.getOrDefault(date,0)+1); //O(log n)
           }
        }
	}
   // O(n)+O(n)*0(log n)=O(n log n)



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
        List<String> result= new ArrayList<>(); //O(1)

        //kontrollera felaktigt datumintervall
    if(dateFrom.isAfter(dateTo)){ //O(1)
        return result;
    }

		//hämta alla datum i intervallet
        NavigableMap <LocalDate,List<Double>>  dateRange=
                windSpeedMap.subMap(dateFrom,true,dateTo,true); //O(log n )

        //Loop genom varje datum
        for (Map.Entry<LocalDate,List <Double>> entry:dateRange.entrySet()){ //O(K)
            LocalDate date=entry.getKey(); //O(1)
            List<Double> speeds= entry.getValue(); //O(1)

            double sum=0;  //O(1)

            for(double speed:speeds){
                sum += speed; //O(m)
            }
            double average =sum/speeds.size(); //O(1)

            result.add(date +"Average wind speed:" + String.format("%2f", average) + "m/s"); //O(1)
        }
		return result;  //O(1)
	}
    //O(log n) + O(k) * O(m) =O (log n + k*m )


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
        List<String> result = new ArrayList<>();//O(1)

        //felaktig intervall
        if (dateFrom.isAfter(dateTo)) { //O(1)
            return result; //O(1)
        }

        //hämta datumintervall
        NavigableMap<LocalDate, Integer> dateRange = totalMeasurmentsMap.subMap
                (dateFrom, true, dateTo, true);//O(log n)


        //loopa genom datum
        for (Map.Entry<LocalDate, Integer> entry : dateRange.entrySet()) { //O(K)
            LocalDate date = entry.getKey(); //O(1)
            int total = entry.getValue(); //O(1)

            int approved = approvedMeasurementsMap.getOrDefault(date, 0); //O(log n)

            double procent = (approved * 100.0) / total; //O(1)

            result.add(date + ":" + String.format("%.2f", procent) + "%approved values"); //O(1)
        }
        return result;  //O(1)
    }

    //O(log n)+ O(k)·O(log n) = O(k·log n)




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
        List<String> result= new ArrayList<>(); //O(1)
        //felaktigt intervall
        if(dateFrom.isAfter(dateTo)){ //O(1)
            return result; //O(1)
        }

        //Hämta datumintervall
        NavigableMap<LocalDate,List<Double>> dateRange=
                windSpeedMap.subMap(dateFrom,true,dateTo,true); //O(log n)

        //loopa genom varje datum
        for(Map.Entry<LocalDate,List<Double>> entry: dateRange.entrySet()){ //O(K)
            LocalDate date= entry.getKey(); //O(1)
            List <Double>speeds=entry.getValue(); //O(1)
            double maxSpeed=0; //O(1)

            //Hitta högsta hastighet
            for(double speed:speeds) { //O(m)
                if (speed > maxSpeed) { //O(1)
                    maxSpeed = speed; //O(1)
                }
            }
           result.add(date+ ":" + String.format("%.1f",maxSpeed)+ "m/s"); //O(1)
        }

		return result;  //O(1)
	}
}
// O(log n) + O(k)·O(m) = O(log n + k·m)
