package com.techelevator;

import org.junit.jupiter.api.*;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class VendingMachineTest{

    @Test
    void testFeedMoney_happypath_goodAmount(){
        VendingMachine vendingMachine = new VendingMachine(new HashMap<>());
        double answer = vendingMachine.FeedMoney("3.0");
        Assertions.assertEquals(3.0,answer);
    }
    @Test
    void testFeedMoney_Zeropath(){
        VendingMachine vendingMachine =new VendingMachine(new HashMap<>());
        double answer = vendingMachine.FeedMoney("0");
        Assertions.assertEquals(0,answer);
    }
    @Test
    void testFeedMoney_nullpath(){
        VendingMachine vendingMachine = new VendingMachine(new HashMap<>());
        double answer = vendingMachine.FeedMoney(null);
        Assertions.assertEquals(0,answer);
    }
    @Test
    void testFeedMoney_negativeMoney(){
        VendingMachine vendingMachine = new VendingMachine(new HashMap<>());
        double answer = vendingMachine.FeedMoney("-1");
        Assertions.assertEquals(0,answer);
    }

    @Test
    void testReturnMoney_happypath_return5_dollars(){
        VendingMachine vendingMachine = new VendingMachine(new HashMap<>());
        vendingMachine.FeedMoney("5");

        Map<String, Integer> changeReturned = vendingMachine.returnMoney();

        Assertions.assertEquals(20, changeReturned.get("quarters"));
        Assertions.assertEquals(0, changeReturned.get("dimes"));
        Assertions.assertEquals(0, changeReturned.get("nickels"));
    }
    @Test
    void  testReturnMoney_Zeropath(){
        VendingMachine vendingMachine = new VendingMachine(new HashMap<>());
        vendingMachine.FeedMoney("0");
        Map<String, Integer> changeReturned = vendingMachine.returnMoney();
        Assertions.assertEquals(0, changeReturned.get("quarters"));
        Assertions.assertEquals(0, changeReturned.get("dimes"));
        Assertions.assertEquals(0, changeReturned.get("nickels"));
    }
    @Test
    void  testReturnMoney_negativeMoney_path(){
        VendingMachine vendingMachine = new VendingMachine(new HashMap<>());
        vendingMachine.FeedMoney("-2");
        Map<String, Integer> changeReturned = vendingMachine.returnMoney();
        Assertions.assertEquals(0, changeReturned.get("quarters"));
        Assertions.assertEquals(0, changeReturned.get("dimes"));
        Assertions.assertEquals(0, changeReturned.get("nickels"));
    }
    @Test
    void testReturnMoney_nullpath(){
        VendingMachine vendingMachine = new VendingMachine(new HashMap<>());
        vendingMachine.FeedMoney(null);
        Map<String, Integer> changeReturned = vendingMachine.returnMoney();
        Assertions.assertEquals(0, changeReturned.get("quarters"));
        Assertions.assertEquals(0, changeReturned.get("dimes"));
        Assertions.assertEquals(0, changeReturned.get("nickels"));
    }
    @Test
    void testSelectProduct_happypath(){
        Map<String,Product> Inventory = new HashMap<>();

        Chip chip = new Chip("a1","Potato Crisps", 1.50);
        Inventory.put("a1",chip);

        VendingMachine vendingMachine = new VendingMachine(Inventory);
        vendingMachine.FeedMoney("5");

        String answer = vendingMachine.selectProduct("a1");

        Assertions.assertEquals(3.50,vendingMachine.getCurrentBalance());
        Assertions.assertEquals(4,chip.getQuantity());
    }
    //rest of selectproduct has manual testingwithin method
    @Test
    void  testSalesReportCreated(){
        VendingMachine vendingMachine = new VendingMachine(new HashMap<>());
        File report = vendingMachine.salesReport();
        assertTrue(report.exists(), "Sales Report should have been created");
    }

}