/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package series.manager;

import java.util.ArrayList;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author abule
 */
public class SeriesIT {
    
    public SeriesIT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of SearchSeries method, of class Series.
     */
    
    @Test
    public void testSearchSeries() {
        System.out.println("SearchSeries");
        String tempId = "101";
        ArrayList<SeriesModel> seriesList = new ArrayList<>();
        Series instance = new Series();
        SeriesModel object = new SeriesModel("101",  "Extreme Sports", "12", "10");
        seriesList.add(object);
        int expResult = 0;
        int result = instance.SearchSeries(tempId, seriesList);
        System.out.println("expected result: "+expResult+"\nresult: "+result);
        assertEquals(expResult, result);
    }
    /**
     * Test of SearchSeries method where series not found, of class Series
     */
    @Test
    public void testSearchSeries_SeriesNotFound(){
        System.out.println("SearchSeries");
        String tempId = "101";
        ArrayList<SeriesModel> seriesList = new ArrayList<>();
        Series instance = new Series();
        int expResult = -1;
        int result = instance.SearchSeries(tempId, seriesList);
        System.out.println("expected result: "+expResult+"\nresult: "+result);
        assertEquals(expResult, result);
    }

    /**
     * Test of UpdateSeries method, of class Series.
     */
    @Test
    public void testUpdateSeries() {
        System.out.println("UpdateSeries");
        String tempId = "101";
        ArrayList<SeriesModel> seriesList = new ArrayList<>();
        String seriesId = "101";
        String seriesName = "Extreme Sports";
        String seriesAge = "12";
        String seriesNumberOfEpisodes = "10";
        seriesList.add(new SeriesModel(seriesId, seriesName, seriesAge, seriesNumberOfEpisodes));
        Series instance = new Series();
        boolean expResult = true;
        boolean result = instance.UpdateSeries(tempId, seriesList, seriesName, seriesAge, seriesNumberOfEpisodes);
        System.out.println("expected result: "+expResult+"\nresult: "+result);
        assertEquals(expResult, result);
    }

    /**
     * Test of DeleteSeries method, of class Series.
     */
    @Test
    public void testDeleteSeries() {
        System.out.println("DeleteSeries");
        String tempId = "101";
        ArrayList<SeriesModel> seriesList = new ArrayList<>();
        seriesList.add(new SeriesModel("101", "Extreme Sports", "12", "10"));
        String confirmation = "y";
        Series instance = new Series();
        boolean expResult = true;
        boolean result = instance.DeleteSeries(tempId, seriesList, confirmation);
        System.out.println("expected result: "+expResult+"\nresult: "+result);
        assertEquals(expResult, result);
    }
    /**
     * Test of DeleteSeries method where series not found, of class series
     */
    @Test
    public void testDeleteSeries_SeriesNotFound(){
        System.out.println("DeleteSeries");
        String tempId = "101";
        ArrayList<SeriesModel> seriesList = new ArrayList<>();
        String confirmation = "y";
        Series instance = new Series();
        boolean expResult = false;
        boolean result = instance.DeleteSeries(tempId, seriesList, confirmation);
        System.out.println("expected result: "+expResult+"\nresult: "+result);
        assertEquals(expResult, result);
    }

    /**
     * Test of SeriesAgeRestriction method, of class Series.
     */
    @Test
    public void testSeriesAgeRestriction_AgeValid() {
        System.out.println("SeriesAgeRestriction");
        String age = "12";
        Series instance = new Series();
        boolean expResult = true;
        boolean result = instance.SeriesAgeRestriction(age);
        System.out.println("expected result: "+expResult+"\nresult: "+result);
        assertEquals(expResult, result);
    }
    /**
     * Test of SeriesAgeRestriction method where age is invalid, of class Series
     */
    @Test
    public void testSeriesAgeRestriction_AgeInvalid(){
        System.out.println("SeriesAgeRestriction");
        String age = "20";
        Series instance = new Series();
        boolean expResult = false;
        boolean result = instance.SeriesAgeRestriction(age);
        System.out.println("expected result: "+expResult+"\nresult: "+result);
        assertEquals(expResult, result);
    }
    /**
     * Test of SeriesNumberOfEpisodesValidation to check if the correct input was entered for number of episodes where input is valid
     */  
    @Test
    public void testSeriesNumberOfEpisodesValidation_NumberValid(){
        System.out.println("SeriesNumberOfEpisodes");
        String numberOfEpisodes = "10";
        Series instance = new Series();
        boolean expResult = true;
        boolean result = instance.SeriesNumberOfEpisodesValidation(numberOfEpisodes);
        System.out.println("expected result: "+expResult+"\nresult: "+result);
        assertEquals(expResult, result);
    }
    /**
     * Test of SeriesNumberOfEpisodesValidation to check if the correct input was entered for number of episodes where input is invalid
     */
    @Test
    public void testSeriesNumberOfEpisodesValidation_NumberInvalid(){
        System.out.println("SeriesNumberOfEpisodes");
        String numberOfEpisodes = "-1";//works for non-integer values too
        Series instance = new Series();
        boolean expResult = false;
        boolean result = instance.SeriesNumberOfEpisodesValidation(numberOfEpisodes);
        System.out.println("expected result: "+expResult+"\nresult: "+result);
        assertEquals(expResult, result);
    }
}
