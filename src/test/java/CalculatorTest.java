import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CalculatorTest {

    @Mock
    Adder adder;

    @InjectMocks
    Calculator calculator;

    @BeforeEach
    void setUp() {
        doAnswer(invocationOnMock -> {
            int a = invocationOnMock.getArgument(0);
            int b = invocationOnMock.getArgument(1);

            return a + b;
        }).when(adder).add(anyInt(), anyInt());
    }

    @Test
    @DisplayName("Add Test")
    void addTest() {
        assertThat(calculator.add(1, 2)).isEqualTo(3);
        verify(adder, times(1)).add(1, 2);
    }

    @Test
    @DisplayName("Subtract Test")
    void subtractTest() {
        assertThat(calculator.subtract(1, 2)).isEqualTo(-1);
        verify(adder, times(1)).add(1, -2);
    }

    @Test
    @DisplayName("Multiply Test")
    void multiplyTest() {
        assertThat(calculator.multiply(2, 3)).isEqualTo(6);
        verify(adder, times(6)).add(anyInt(), anyInt());
    }

}
