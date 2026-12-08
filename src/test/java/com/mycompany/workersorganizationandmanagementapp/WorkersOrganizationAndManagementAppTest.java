/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.workersorganizationandmanagementapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author faizr
 */
public class WorkersOrganizationAndManagementAppTest {
    public WorkersOrganizationAndManagementApp instance;
    public WorkersOrganizationAndManagementAppTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        instance=new WorkersOrganizationAndManagementApp();
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of viewRankedAvailableWorkers method, of class WorkersOrganizationAndManagementApp.
     */
    @org.junit.jupiter.api.Test
    public void testViewRankedAvailableWorkers() throws Exception {
        System.out.println("viewRankedAvailableWorkers");
        String result = instance.viewRankedAvailableWorkers("Cleaning");
        assertTrue(result.contains("Ahmed"));
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testViewRankedNotAvailableWorkers() throws Exception {
        System.out.println("viewRankedNotAvailableWorkers");
        String result = instance.viewRankedAvailableWorkers("Painting");
        assertEquals("No available workers", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of receiveOrder method, of class WorkersOrganizationAndManagementApp.
     */
    @org.junit.jupiter.api.Test
    public void testReceiveOrder() throws Exception {
        System.out.println("receiveOrder");
        String result = instance.receiveOrder(101);
        assertTrue(result.contains("Order received successfully"));
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testPendingOrder() throws Exception {
        System.out.println("pendingOrder");
        String result = instance.receiveOrder(102);
        assertEquals("Request is not confirmed", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testNotFoundOrder() throws Exception {
        System.out.println("notFoundOrder");
        String result = instance.receiveOrder(354);
        assertEquals("Order not found", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testCompletedOrder() throws Exception {
        System.out.println("completedOrder");
        String result = instance.receiveOrder(103);
        assertEquals("Order closed. Customer can rate the worker", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    } 
    @org.junit.jupiter.api.Test
    public void testCancelledOrder() throws Exception {
        System.out.println("cancelledOrder");
        String result = instance.receiveOrder(104);
        assertEquals("Order is cancelled", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testInvalidOrder() throws Exception {
        System.out.println("inProgressOrder");
        String result = instance.receiveOrder(106);
        assertEquals("Invalid order status", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    /**
     * Test of rateWorkerPerformance method, of class WorkersOrganizationAndManagementApp.
     */
    @org.junit.jupiter.api.Test
    public void testValidRateWorkerPerformance() throws Exception {
        System.out.println("validRateWorkerPerformance");
        String result = instance.rateWorkerPerformance(103, 5, "Good");
        assertEquals("Rating submitted successfully", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testInvalidRateWorkerPerformance() throws Exception {
        System.out.println("invalidRateWorkerPerformance");
        String result = instance.rateWorkerPerformance(103, 7, "Good");
        assertEquals("Invalid rating", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testIncompleteRateWorkerPerformance() throws Exception {
        System.out.println("incompleteRateWorkerPerformance");
        String result = instance.rateWorkerPerformance(101, 4, "Good");
        assertEquals("Order is not completed", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testNotFounfRateWorkerPerformance() throws Exception {
        System.out.println("notFoundRateWorkerPerformance");
        String result = instance.rateWorkerPerformance(999, 4, "Good");
        assertEquals("Order not found", result);
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    /**
     * Test of viewReport method, of class WorkersOrganizationAndManagementApp.
     */
    @org.junit.jupiter.api.Test
    public void testViewReportWorker() throws Exception {
        System.out.println("viewReport");
        String result = instance.viewReport();
        assertTrue(result.contains("Ahmed"));
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testViewReportRating() throws Exception {
        System.out.println("viewReport");
        String result = instance.viewReport();
        assertTrue(result.contains("Average Rating"));
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    @org.junit.jupiter.api.Test
    public void testViewReportOrders() throws Exception {
        System.out.println("viewReport");
        String result = instance.viewReport();
        assertTrue(result.contains("Completed Orders"));
        System.out.println("Test passed");
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
}
