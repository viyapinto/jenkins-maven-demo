
package com.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AppTest {

    @Test
    public void addsTwoNumbers() {
        assertEquals(31, App.add(10, 20));
    }

    @Test
    public void addsNegativeNumbers() {
        assertEquals(-5, App.add(-2, -3));
    }
}