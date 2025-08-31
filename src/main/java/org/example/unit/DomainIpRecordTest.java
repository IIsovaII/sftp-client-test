package org.example.unit;

import org.example.dto.DomainIpRecord;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class DomainIpRecordTest {
    @DataProvider
    public Object[][] domainIpData() {
        return new Object[][]{
                {"example.com", "192.168.1.1", "example.com - 192.168.1.1"},
                {"google.com", "8.8.8.8", "google.com - 8.8.8.8"},
                {"", "", " - "},
                {null, null, "null - null"},
                {"localhost", null, "localhost - null"},
                {null, "127.0.0.1", "null - 127.0.0.1"}
        };
    }

    @Test(dataProvider = "domainIpData")
    public void testConstructorAndToString(String domain, String ip, String expectedToString) {
        DomainIpRecord record = new DomainIpRecord(domain, ip);
        assertEquals(record.toString(), expectedToString);
    }

    @Test(dataProvider = "domainIpData")
    public void testSettersAndGetters(String domain, String ip, String expectedToString) {
        DomainIpRecord record = new DomainIpRecord();
        record.setDomain(domain);
        record.setIp(ip);

        assertEquals(record.getDomain(), domain);
        assertEquals(record.getIp(), ip);
    }

    @Test
    public void testDefaultConstructor() {
        DomainIpRecord record = new DomainIpRecord();
        assertNull(record.getDomain());
        assertNull(record.getIp());
    }

    @Test
    public void testMultipleInstances() {
        DomainIpRecord record1 = new DomainIpRecord("site1.com", "1.1.1.1");
        DomainIpRecord record2 = new DomainIpRecord("site2.com", "2.2.2.2");

        assertEquals(record1.toString(), "site1.com - 1.1.1.1");
        assertEquals(record2.toString(), "site2.com - 2.2.2.2");
    }
}
