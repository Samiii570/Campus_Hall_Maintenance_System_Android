package com.example.campus_hall_maintenance_system;

import org.junit.Test;
import static org.junit.Assert.*;

import com.example.campus_hall_maintenance_system.data.SecurityUtils;

public class SecurityUtilsTest {
    @Test
    public void testSaltAndHashConsistency() {
        String password = "secret";
        String salt = SecurityUtils.generateSaltHex();
        assertNotNull(salt);
        String h1 = SecurityUtils.hashPasswordHex(password, salt);
        String h2 = SecurityUtils.hashPasswordHex(password, salt);
        assertEquals(h1, h2);
    }

    @Test
    public void testDifferentSaltsProduceDifferentHashes() {
        String password = "secret";
        String s1 = SecurityUtils.generateSaltHex();
        String s2 = SecurityUtils.generateSaltHex();
        assertNotEquals(s1, s2);
        String h1 = SecurityUtils.hashPasswordHex(password, s1);
        String h2 = SecurityUtils.hashPasswordHex(password, s2);
        assertNotEquals(h1, h2);
    }
}
