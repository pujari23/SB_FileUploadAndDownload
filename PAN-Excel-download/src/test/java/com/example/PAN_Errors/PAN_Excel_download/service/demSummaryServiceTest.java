

        package com.example.PAN_Errors.PAN_Excel_download.service;
    
    import com.example.PAN_Errors.PAN_Excel_download.repository.FetchQuarter;
    import com.example.PAN_Errors.PAN_Excel_download.repository.PANDetailsRepository;
import com.example.PAN_Errors.PAN_Excel_download.entity.Quarter;
    import org.junit.jupiter.api.Test;
    import org.junit.jupiter.api.extension.ExtendWith;
    import org.mockito.InjectMocks;
    import org.mockito.Mock;
    import org.mockito.junit.jupiter.MockitoExtension;
    import java.util.Arrays;
    import java.util.List;
    import static org.mockito.Mockito.*;
    import static org.junit.jupiter.api.Assertions.*;
    
    @ExtendWith(MockitoExtension.class)
    public class demSummaryServiceTest {
    
        @Mock
       // private PANDetailsRepository mockRepository; // Replace with your actual repository
        private FetchQuarter mockRepository;
    
        @InjectMocks
        private demSummaryService service;
    
        @Test
        void testGetDistinctQuartersByFinancialYear_validYear() {
            Quarter q1 = mock(Quarter.class);
            when(q1.name()).thenReturn("Q1");
           // Quarter q2 = mock(Quarter.class);
           // when(q2.name()).thenReturn("Q2");
            List<Quarter> mockQuarters = Arrays.asList(q1);
            when(mockRepository.findDistinctQuartersByFinancialYear("2024-25"))
            .thenReturn(mockQuarters);
    
            List<Quarter> result = service.getDistinctQuartersByFinancialYear("2024-25");
            assertNotNull(result);
            assertEquals(1, result.size());
            assertEquals("Q1", result.get(0).name());
        }
    
        @Test
        void testGetDistinctQuartersByFinancialYear_invalidYear() {
            when(mockRepository.findDistinctQuartersByFinancialYear(null))
            .thenThrow(new IllegalArgumentException("Financial year is required"));
    
            assertThrows(IllegalArgumentException.class, () -> {
                service.getDistinctQuartersByFinancialYear(null);
            });
    
            when(mockRepository.findDistinctQuartersByFinancialYear("invalid"))
            .thenThrow(new IllegalArgumentException("Invalid financial year"));
    
            assertThrows(IllegalArgumentException.class, () -> {
                service.getDistinctQuartersByFinancialYear("invalid");
            });
        }
    
}
