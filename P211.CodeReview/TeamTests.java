

/* 
 * Author: Mahika Mahapatra 
 * Email: mmahapatra2@wisc.edu 
 * Assignment: Program P211.CodeReview
 * Course: Compsci400 Date: 4/12/2026
 * Citations: (worked on by myself)
 */

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class has opaque-box tests for the BackendInterface implementations,
 * and can be run against any implementation of the backendInterface.
 */
public class TeamTests {
    
    /**
     * This test tests that loadGraphData correctly loads nodes into the graph,
     * and that getListOfAll returns a non-empty list after loading.
     * Also tests that loading a new file clears the old data first.
    */
    @Test
    public void testLoadGraphDataAndGetListOfAll() throws Exception {//calls loadGraphData which throws IOException (can do try/catch instead)
        
        BackendInterface backend = new Backend(new Graph_Placeholder()); //create new backend instance
        //load europeanRail dot file
        backend.loadGraphData("europeanRail.dot");

         //list of all locations should not be empty after file loaded
        List<String> locations = backend.getListOfAll();
        assertFalse(locations.isEmpty()); 

        //load same file again to test that old data is actually cleared
        backend.loadGraphData("europeanRail.dot");
        List<String> locationsAfterReload = backend.getListOfAll();

        assertEquals(locations.size(), locationsAfterReload.size()); //size should be the same as the first load, not doubled

    }

    /**
     * This test tests that findLocationsOnShortestPath returns an empty list
     * when either the start or end location does not exist in the graph.
    */
    @Test
    public void testFindLocationsOnShortestPathInvalidInputs() throws Exception { //calls loadGraphData which throws IOException
        //create new backend instance
        BackendInterface backend = new Backend(new Graph_Placeholder());
  
        backend.loadGraphData("europeanRail.dot");///load the graph data

        //test with a start location that does not exist in the graph
        List<String> result1 = backend.findLocationsOnShortestPath("CityDoesNotExist", "London");
        assertTrue(result1.isEmpty()); //return empty list bc no such path exists

        
        //test with an end location that does not exist in the graph
        List<String> result2 = backend.findLocationsOnShortestPath("London", "CityDoesNotExist");
        assertTrue(result2.isEmpty());//return empty list bc no such path exists

         //test with both locations that do not exist in the graph
        List<String> result3 = backend.findLocationsOnShortestPath("CityDoesNotExist", "CityDoesNotExist");
        assertTrue(result3.isEmpty());//return empty list bc no such path exists

    }    

    /**
     * This test tests that findTimesOnShortestPath returns an empty list
     * when either the start or end location does not exist in the graph.
     */
    @Test
    public void testFindTimesOnShortestPathInvalidInputs() throws Exception {
        //create new backend instance
        BackendInterface backend = new Backend(new Graph_Placeholder());
        
        //load the graph data
        backend.loadGraphData("europeanRail.dot");

        //this tests with a start location that does not exist in the graph
        List<Double> result1 = backend.findTimesOnShortestPath("CityDoesNotExist", "London");
        assertTrue(result1.isEmpty()); //return empty list bc no such path exists

        //tests with an end location that does not exist in the graph
        List<Double> result2 = backend.findTimesOnShortestPath("London", "CityDoesNotExist");
        assertTrue(result2.isEmpty());//return empty list bc no such path exists
    }

  
























    
}
