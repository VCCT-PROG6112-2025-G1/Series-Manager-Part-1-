/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package series.manager;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author abule
 */
public class Series {

    Scanner scanner = new Scanner(System.in);
    
    //Creates a new SeriesModel object and assigns its properties.
    public SeriesModel CaptureSeries(String SeriesId, String SeriesName, String SeriesAge, String SeriesNumberOfEpisodes) {
        SeriesModel series = new SeriesModel();
        series.SeriesId = SeriesId;
        series.SeriesName = SeriesName;
        series.SeriesAge = SeriesAge;
        series.SeriesNumberOfEpisodes = SeriesNumberOfEpisodes;
        return series;
    }

    //Searches the series list for a series with the given ID
    public int SearchSeries(String tempId, ArrayList<SeriesModel> seriesList) {
        int counter = 0;
        for (SeriesModel model : seriesList) {
            if (model.SeriesId.equals(tempId)) {
                return counter;
            }
            counter++;
        }
        return -1;
    }

    //Update an existing series' details if found in the list
    public boolean UpdateSeries(String tempId, ArrayList<SeriesModel> seriesList, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        int searching = SearchSeries(tempId, seriesList);
        if(searching>=0){
            seriesList.get(searching).SeriesName = seriesName;
            seriesList.get(searching).SeriesAge = seriesAge;
            seriesList.get(searching).SeriesNumberOfEpisodes = seriesNumberOfEpisodes;
            return true;
        }
        return false;
        
    }

    //Deletes a series from the list if found and if user confirms.
    public boolean DeleteSeries(String tempId, ArrayList<SeriesModel> seriesList, String confirmation) {
        
        switch(confirmation){
            case "y" -> {
                if(SearchSeries(tempId, seriesList)>=0){
                    int seriesToRemove = 0;
                    for (int i = 0; i < seriesList.size(); i++) {
                        if (seriesList.get(i).SeriesId.equals(tempId)) {
                            seriesToRemove = i;
                        }
                    }
                    seriesList.remove(seriesToRemove);
                    System.out.println("-".repeat(60)
                            + "\nSeries with Series Id: "
                            + tempId
                            + " was deleted!\n"
                            + "-".repeat(60));
                    return true;
                }else{
                   System.out.println("-".repeat(60)
                    + "\nSeries with Series Id: "
                    + tempId
                    + " was not found!"
                    + "-".repeat(60));
                   return false;
                }
            }
            default ->{
                System.out.println("=".repeat(60)
                            + "\nSeries with Series Id: "
                            + tempId
                            + " WAS NOT deleted!"
                            + "-".repeat(60));
                return false;
            }
        }
    }

    //Prints a formatted report of all series stored in the system.
    public void SeriesReport(ArrayList<SeriesModel> seriesList) {
        int counter = 0;
        for (SeriesModel model : seriesList) {
            counter++;
            System.out.println("Series " + counter
                    +"\n"
                    + "-".repeat(60)
                    + "\nSERIES ID: " + model.SeriesId
                    + "\nSERIES NAME: " + model.SeriesName
                    + "\nSERIES AGE RESTRICTION: " + model.SeriesAge
                    + "\nNUMBER OF EPISODES: " + model.SeriesNumberOfEpisodes
                    +"\n"
                    + "-".repeat(60));
        }
    }

    //Exits the application completely
    public void ExitSeriesApplication() {
        System.out.println("Exiting...");
        System.exit(0);
    }
    
    //Validates that a given age restriction is within an allowed range.Currently valid range: 2 to 18 (inclusive).
    public boolean SeriesAgeRestriction(String age) {
        if (Integer.parseInt(age) >= 2 && Integer.parseInt(age) <= 18) {
            return true;
        } else {
            return false;
        }
    }
    //Validates that the number of episodes is numeric and greater than 0.
    public boolean SeriesNumberOfEpisodesValidation(String numberOfEpisodes){
        if (!numberOfEpisodes.matches("\\d+")) {
        return false;
    }

    // Then check if the number is greater than 0
    int num = Integer.parseInt(numberOfEpisodes);
    return num > 0;
    }
    
}
