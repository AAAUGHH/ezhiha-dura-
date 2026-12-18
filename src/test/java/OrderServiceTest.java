import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class OrderServiceTest {
    private final OrderService service = new OrderService();

    @Test
    void appliesVipDiscountByValue() {
        assertEquals(90.0, service.discount(new String("VIP"), 100.0));
    }

    @Test
    void leavesRegularAndNullCustomerTypesUnchanged() {
        assertEquals(100.0, service.discount("REGULAR", 100.0));
        assertEquals(100.0, service.discount(null, 100.0));
    }

    @Test
    void calculatesAverageAndRejectsZeroCount() {
        assertEquals(40, service.average(120, 3));
        assertThrows(IllegalArgumentException.class, () -> service.average(120, 0));
    }

    @Test
    void createsLabels() {
        assertEquals("Item 0 Item 1 Item 2 ", service.createLabels(3));
        assertEquals("", service.createLabels(0));
    }

    @Test
    void trimsCustomerNameAndRejectsNull() {
        assertEquals("Customer", service.customerName(" Customer "));
        assertThrows(IllegalArgumentException.class, () -> service.customerName(null));
    }
}
