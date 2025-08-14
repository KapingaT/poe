import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;


public class Series extends Seriesmodel{
    public Series(String SeriesId, String SeriesName, String SeriesAge,
                  String SeriesNumberOfepisodes) {
        super(SeriesId, SeriesName, SeriesAge, SeriesNumberOfepisodes);
    }
    public class Serie(){
        private final ArrayList<String> seriesList = new ArrayList<>();


    public static void captureSeries(Scanner scanner) {
        System.out.print("Enter a new series: ");
        String seriesName = scanner.nextLine();
        seriesList.add(seriesName);
        System.out.println("Series captured: " + seriesName);
    }
}
public static void searchSeries(Scanner scanner) {
    System.out.print("Search for a series: ");
    String searchName = scanner.nextLine();
    if (seriesList.contains(searchName)) {
        System.out.println("Found: " + searchName);
    } else {
        System.out.println("Series not found.");
    }
}

    public String UpdateSeries(){}

    public void deleteSeries(Scanner scanner) {
        System.out.print("Enter series to delete: ");
        String deleteName = scanner.nextLine();
        if (seriesList.remove(deleteName)) {
            System.out.println("Series deleted: " + deleteName);
        } else {
            System.out.println("Series not found.");
        }
         public String SeriesReport; ( SeriesId ,SeriesName,  SeriesAge,
                SeriesNumberOfepisodes ) {
            System.out.println("*******************************");
            System.out.println("Series");
            System.out.println("*******************************");
            System.out.println("SERIES ID"+getSeriesId());
            System.out.println("SEIES NAME:"+getSeriesName());
            System.out.println("SERIES AGE"+getSeriesAge());
            System.out.println("NUMBER OF EPISODES "+getSeriesNumberOfepisodes());
            System.out.println("*******************************");

            public String ExitseriesApplication()


        }

    }}