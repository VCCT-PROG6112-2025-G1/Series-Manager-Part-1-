/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package series.manager;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author abule
 */
public class SeriesManager {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //-------------REFERENCES--------------------------
        /***************************************************************************************
        *    Title: Java Programming
        *    Author: Farrel, J
        *    Date: 2023
        *    Code version: 2.0
        *    Availability: java-programming-mindtap-course-list-10
        ***************************************************************************************
        *    Title: W3Schools
        *    Author: W3Schools Team
        *    Date: 2024
        *    Code version: 2.0
        *    Availability: https://www.w3schools.com/java/
        ***************************************************************************************
        *    Title: ChatGPT
        *    Author: OpenAI
        *    Date: 2025
        *    Code version: 2.0
        *    Availability: https://chatgpt.com/share/68b99681-4d44-800e-a382-608dc84d96a9
        ***************************************************************************************/
        
        // A shared list that will store all the series captured by the application
        ArrayList<SeriesModel> seriesList = new ArrayList<>();
        
        Scanner scanner = new Scanner(System.in);
        Series series = new Series();
        
        boolean invalid_input = true;
            //Application Start
        System.out.println("*".repeat(60)
                           +"\nLATEST SERIES - 2025\n"
                           +"*".repeat(60)
                           +"\nEnter (1) to launch menu or any other key to exit");
        
        // Prompt user for initial choice
        String key = scanner.next();
        scanner.nextLine();
        
        // Main switch to check if user wants to enter the menu
        switch (key) {
            case "1" -> {//Display menu options
                boolean TF = true;
                while(TF){
                    System.out.println("""
                                       Please select one of the following menu items:
                                       (1) Capture a new series.
                                       (2) Search for a series.
                                       (3) Update series age restriction.
                                       (4) Delete a series.
                                       (5) Print series report - 2025.
                                       (6) Exit Application.""");
                    
                    // Input validation for menu choice
                    invalid_input = true;
                    int menu_choice = 0;
                    while(invalid_input){//checks if user enters correct value for menu options
                        menu_choice = scanner.nextInt();
                        if(menu_choice<1||menu_choice>6){
                            System.out.println("Invalid input!");
                        }else{
                            invalid_input = false;
                        }
                    }
                    scanner.nextLine();//clears scanner buffer should the user enter a value like "1 1"
                    
                    // Handle menu choices
                    switch (menu_choice) {
                        //Capture a new series 
                        case 1 -> {
                            System.out.println("*".repeat(60)
                                    +"\nCAPTURE A NEW SERIES\n"
                                    +"*".repeat(60)
                            );

                            System.out.print("Enter the series id: ");
                            String tempSeriesId = scanner.nextLine();
                            System.out.print("Enter the series name: ");
                            String tempSeriesName = scanner.next();
                            scanner.nextLine();
                            System.out.print("Enter the series age restriction: ");
                            String tempSeriesAge = scanner.next();
                            scanner.nextLine();
                            
                            // Validate age restriction input
                            while (!(series.SeriesAgeRestriction(tempSeriesAge))) {
                                System.out.print("You have entered an incorrect series age!!!\nPlease re-enter the series age:  ");
                                tempSeriesAge = scanner.next();
                                scanner.nextLine();
                            }
                            
                            // Validate number of episodes input
                            System.out.print("Enter the number of episodes for " + tempSeriesName + ": ");
                            String tempSeriesNumberOfEpisodes = scanner.next();
                            scanner.nextLine();
                            
                            if(!series.SeriesNumberOfEpisodesValidation(tempSeriesNumberOfEpisodes)){
                                while(!series.SeriesNumberOfEpisodesValidation(tempSeriesNumberOfEpisodes)){//if user enters incorrect input for number of episodes 
                                    System.out.print("You have entered an incorrect number of episodes!!!\nPlease re-enter the number of episodes: ");
                                    tempSeriesNumberOfEpisodes = scanner.next();
                                    scanner.nextLine();
                                }
                            }
                            // Create a new Series object and add it to the seriesList
                            seriesList.add(series.CaptureSeries(tempSeriesId, tempSeriesName, tempSeriesAge, tempSeriesNumberOfEpisodes));
                            System.out.println("Series processed successfully!!!\nEnter (1) to launch menu or any other key exit");
                            // Prompt to continue or exit
                            key = scanner.next();
                            scanner.nextLine();
                            switch(key){
                                case "1" ->{}
                                default ->{
                                    //exit application
                                    series.ExitSeriesApplication();
                                }
                            }
                        }
                        case 2 -> {
                            //Search for a series
                            System.out.print("Enter the series id to search: ");
                            String tempId = scanner.next();
                            scanner.nextLine();
                            int searching = series.SearchSeries(tempId, seriesList);
                            if(searching>=0){
                                // Display details if found
                                System.out.println("-".repeat(60)
                                    + "\nSERIES ID: " + seriesList.get(searching).SeriesId
                                    + "\nSERIES NAME: " + seriesList.get(searching).SeriesName
                                    + "\nSERIES AGE RESTRICTION: " + seriesList.get(searching).SeriesAge
                                    + "\nSERIES NUMBER OF EPISODES: " + seriesList.get(searching).SeriesNumberOfEpisodes
                                    + "\n"
                                    +"-".repeat(60)
                                );
                            }else{
                                // Series not found
                                System.out.println("-".repeat(60)
                                    +"\nSeries with Series Id: "
                                    + tempId
                                    + " was not found!\n"
                                    + "-".repeat(60)
                                );
                            }
                            
                            // Prompt to continue or exit
                            System.out.println("Enter (1) to launch menu or any other key to exit");
                            
                            key = scanner.next();
                            scanner.nextLine();
                            
                            switch(key){
                                case "1" ->{}
                                default ->{
                                    series.ExitSeriesApplication();
                                }
                            }
                        }
                        case 3 -> {
                            //Update  a series
                            System.out.print("Enter the series id to update: ");
                            String tempId = scanner.next();
                            scanner.nextLine();
                            int searching = series.SearchSeries(tempId, seriesList);
                            if(searching>=0){
                                // Collect updated details
                                System.out.print("Enter the series name: ");
                                String tempSeriesName = scanner.next();
                                scanner.nextLine();
                                System.out.print("Enter the series age restriction: ");
                                String tempSeriesAge  = scanner.next();
                                scanner.nextLine();
                                
                                
                                // Validate age restriction
                                while (!(series.SeriesAgeRestriction(tempSeriesAge))) {
                                    System.out.print("You have entered an incorrect series age!!!\nPlease re-enter the series age:  ");
                                    tempSeriesAge = scanner.next();
                                    scanner.nextLine();
                                }
                                
                                // Validate number of episodes
                                System.out.print("Enter the number of episodes: ");
                                String tempSeriesNumberOfEpisodes = scanner.next();   
                                scanner.nextLine();
                                if(!series.SeriesNumberOfEpisodesValidation(tempSeriesNumberOfEpisodes)){
                                    while(!series.SeriesNumberOfEpisodesValidation(tempSeriesNumberOfEpisodes)){//if user enters incorrect input for number of episodes 
                                        System.out.print("You have entered an incorrect number of episodes!!!\nPlease re-enter the number of episodes: ");
                                        tempSeriesNumberOfEpisodes = scanner.next();
                                        scanner.nextLine();
                                    }
                                }
                                
                                
                                // Perform update if valid
                                if(series.UpdateSeries(tempId, seriesList, tempSeriesName, tempSeriesAge, tempSeriesNumberOfEpisodes)){
                                    System.out.println("Series successfully updated!");
                                }
                            }else{
                                System.out.println("-".repeat(60)
                                + "\nSeries with Series Id: "
                                + tempId
                                + " was not found!\n"
                                + "-".repeat(60));
                            }
                            
                            // Prompt to continue or exit
                            System.out.println("Enter (1) to launch menu or any other key to exit");
                            key = scanner.next();
                            scanner.nextLine();
                            switch(key){
                                case "1" ->{}
                                default ->{
                                    series.ExitSeriesApplication();
                                }
                            }
                        }
                        case 4 -> {
                            //Delete a series
                            System.out.print("Enter the series id to delete: ");
                            String tempId = scanner.next();
                            scanner.nextLine();
                            
                            if(series.SearchSeries(tempId, seriesList)>=0){
                                System.out.println("Are you sure you want to delete series " + tempId + " from the system? Yes (y) to delete.");
                                String confirmation = scanner.nextLine();
                                series.DeleteSeries(tempId, seriesList, confirmation);
                            }
                            
                            // Prompt to continue or exit
                            System.out.println("Enter (1) to launch menu or any other key to exit");
                            key = scanner.next();
                            scanner.nextLine();
                            switch(key){
                                case "1" -> {}
                                default ->{
                                    series.ExitSeriesApplication();
                                }
                                        
                            }
                        }
                        case 5 -> {
                            //Print series report
                            if(seriesList.isEmpty()){
                                System.out.println("-".repeat(60)
                                                   +"\nNO SERIES CAPTURED\n"
                                                   +"-".repeat(60));
                            }else{
                                series.SeriesReport(seriesList);
                            }
                            
                            // Prompt to continue or exit
                            System.out.println("Enter (1) to launch menu or any other key to exit");
                            key = scanner.next();
                            scanner.nextLine();
                            switch(key){
                                case "1" -> {}
                                default ->{
                                    series.ExitSeriesApplication();
                                }
                                        
                            }
                        }
                        case 6 -> {
                            //exit application
                            series.ExitSeriesApplication();
                        }
                        default -> {
                            // Shouldn’t ever happen due to input validation above
                        }
                    }
                }
            }
            default -> {
                //Exit if user didn’t enter "1" at start
                series.ExitSeriesApplication();
            }
            
        }
    }

}
