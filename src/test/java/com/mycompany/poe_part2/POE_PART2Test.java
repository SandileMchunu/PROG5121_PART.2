/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.poe_part2;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author RC_Student_Lab
 */
public class POE_PART2Test {
    
    public POE_PART2Test() {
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
     * Test of main method, of class POE_PART2.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        POE_PART2.main(args);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of login method, of class POE_PART2.
     */
    @Test
    public void testLogin() {
        System.out.println("login");
        String administrator = "";
        String password = "";
        boolean expResult = true;
        boolean result = POE_PART2.login(administrator, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of sendMessage method, of class POE_PART2.
     */
    @Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        POE_PART2.sendMessage();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of saveMessageToJSON method, of class POE_PART2.
     */
    @Test
    public void testSaveMessageToJSON() {
        System.out.println("saveMessageToJSON");
        POE_PART2.saveMessageToJSON();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of showRecentlySentMessages method, of class POE_PART2.
     */
    @Test
    public void testShowRecentlySentMessages() {
        System.out.println("showRecentlySentMessages");
        POE_PART2.showRecentlySentMessages();
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }
    
}
