/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package TestClass;

import com.mycompany.prjguis9.mealOrder;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class OrderTest {
    
    @Test
    public void testCalculateTotalMealPrice(){
        mealOrder order = new mealOrder("Pizza", 30, 3);
        double expected =  30*3 + (90*0.15);
        double actual = order.calcTotal(30, 3);
        assertEquals(expected, actual, "idk");
    }
    @Test
    public void testValidateDataValid(){
        mealOrder order = new mealOrder("Pizza", 30, 3);
        assertTrue(order.validateData("Pizza", 30, 3), "true");
    }
    @Test
    public void testValidateDataEmptyName(){
        mealOrder order = new mealOrder("Pizza", 30, 3);
        assertFalse(order.validateData("", 30, 3), "flase");
    }
    @Test
    public void testValidateDataNegativePrice(){
        mealOrder order = new mealOrder("Pizza", 30, 3);
        assertFalse(order.validateData("Pizza", 3, -30), "fasle");
    }
    @Test
    public void testValidateDataZero(){
        mealOrder order = new mealOrder("Pizza", 30, 3);
        assertFalse(order.validateData("Pizza", 0, -30), "fasle");
    }
    @Test
    public void TestGetMeal(){
        mealOrder order = new mealOrder("Pizza", 30, 3);
        String expected =  "Pizza";
        String actual = order.getMeal();
        assertEquals(expected, actual, "name = name");
    }
    @Test
    public void TestGetPriceFail(){
        mealOrder order = new mealOrder("Pizza", 30, 3);
        double expected =  30;
        double actual = order.getPrice();
        assertNotEquals(expected, actual, "num != num");
    }
}
