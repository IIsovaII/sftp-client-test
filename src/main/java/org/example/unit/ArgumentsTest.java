package org.example.unit;

import org.example.dto.Arguments;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

public class ArgumentsTest {
    @Test
    public void testArgumentsClass() {
        Arguments args = new Arguments("host", 1234, "user", "pass");

        assertEquals(args.getHost(), "host");
        assertEquals(args.getPort(), 1234);
        assertEquals(args.getUsername(), "user");
        assertEquals(args.getPassword(), "pass");
    }

    @Test
    public void testArgumentsEquality() {
        Arguments args1 = new Arguments("host", 1234, "user", "pass");
        Arguments args2 = new Arguments("host", 1234, "user", "pass");

        assertEquals(args1.getHost(), args2.getHost());
        assertEquals(args1.getPort(), args2.getPort());
        assertEquals(args1.getUsername(), args2.getUsername());
        assertEquals(args1.getPassword(), args2.getPassword());
    }

    @Test
    public void testArgumentsInequality() {
        Arguments args1 = new Arguments("host1", 1234, "user", "pass");
        Arguments args2 = new Arguments("host2", 1234, "user", "pass");

        assertNotEquals(args1.getHost(), args2.getHost());
    }
}
