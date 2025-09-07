package com.healthcare.hooks;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.base;

public class hooks extends base {

    @Before
    public void beforeScenario() {
        // Setup is handled inside step definition (optional here)
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

