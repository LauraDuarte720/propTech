package co.edu.uniquindio.com.proptech.utils;

import co.edu.uniquindio.com.proptech.domain.enums.OperationType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommissionCalculatorTest {
    @Test
    void calculatesCommissionByOperationType() {
        assertEquals(3_000.0, CommissionCalculator.calculate(OperationType.SALE, 100_000.0));
        assertEquals(8_000.0, CommissionCalculator.calculate(OperationType.RENT, 100_000.0));
        assertEquals(8_000.0, CommissionCalculator.calculate(OperationType.CONTRACT_RENEWAL, 100_000.0));
        assertEquals(0.0, CommissionCalculator.calculate(OperationType.DEAL_CANCELLATION, 100_000.0));
    }

    @Test
    void returnsZeroForMissingOrNonPositivePropertyValue() {
        assertEquals(0.0, CommissionCalculator.calculate(OperationType.SALE, null));
        assertEquals(0.0, CommissionCalculator.calculate(OperationType.SALE, 0.0));
        assertEquals(0.0, CommissionCalculator.calculate(OperationType.RENT, -1.0));
    }
}
