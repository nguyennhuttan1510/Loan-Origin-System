package com.example.Loan.loan.service;

import com.example.Loan.loan.dto.ApplicationFormDataResponse;
import com.example.Loan.loan.mapper.LoanApplicationMapper;
import com.example.Loan.loan.mapper.LoanApplicationStructMapper;
import com.example.Loan.loan.mapper.UnderwritingMapper;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.repository.LoanApplicationRepository;
import com.example.Loan.product.service.LoanProductService;
import com.example.Loan.kafka.producer.LoanEventPublisher;
import com.example.Loan.userservice.client.UserServiceClient;
import com.example.Loan.userservice.dto.BorrowerInfoResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApplicationServiceGetFormDataTest {

    @Mock LoanApplicationRepository loanApplicationRepository;
    @Mock UserServiceClient userServiceClient;
    @Mock LoanProductService loanProductService;
    @Mock LoanApplicationMapper loanApplicationMapper;
    @Mock LoanEventPublisher loanEventPublisher;
    @Mock LoanApplicationStructMapper loanApplicationStructMapper;
    @Mock UnderwritingMapper underwritingMapper;

    @InjectMocks ApplicationService applicationService;

    @Test
    void getApplicationFormData_includesBorrowerInfo_whenBorrowerIdPresent() {
        UUID borrowerId = UUID.randomUUID();
        Application app = Application.builder()
                .id(1L)
                .applicationNumber("APP-2026-0001")
                .borrowerId(borrowerId)
                .age(30)
                .gender(Application.Gender.MALE)
                .status(Application.ApplicationStatus.DRAFT)
                .build();

        BorrowerInfoResponse mockBorrower = BorrowerInfoResponse.builder()
                .userCode(borrowerId.toString())
                .username("nguyenvana")
                .email("nguyenvana@example.com")
                .fullName("Nguyễn Văn A")
                .phoneNumber("0901234567")
                .nationalId("001099012345")
                .national("VN")
                .userType("END_USER")
                .active(true)
                .build();

        when(loanApplicationRepository.findById(1L)).thenReturn(Optional.of(app));
        when(userServiceClient.getByCode(borrowerId)).thenReturn(mockBorrower);

        ApplicationFormDataResponse result = applicationService.getApplicationFormData(1L);

        assertNotNull(result.getBorrower(), "borrower must not be null when borrowerId is present");
        assertEquals("Nguyễn Văn A", result.getBorrower().getFullName());
        assertEquals("nguyenvana@example.com", result.getBorrower().getEmail());
        assertEquals("0901234567", result.getBorrower().getPhoneNumber());
        assertEquals("001099012345", result.getBorrower().getNationalId());
        assertEquals(borrowerId.toString(), result.getBorrowerId());
        assertEquals(1L, result.getId());
        assertEquals("APP-2026-0001", result.getApplicationNumber());
        verify(userServiceClient).getByCode(borrowerId);
    }

    @Test
    void getApplicationFormData_borrowerNull_whenBorrowerIdMissing() {
        Application app = Application.builder()
                .id(2L)
                .applicationNumber("APP-2026-0002")
                .borrowerId(null)
                .age(25)
                .gender(Application.Gender.FEMALE)
                .status(Application.ApplicationStatus.DRAFT)
                .build();

        when(loanApplicationRepository.findById(2L)).thenReturn(Optional.of(app));

        ApplicationFormDataResponse result = applicationService.getApplicationFormData(2L);

        assertNull(result.getBorrower(), "borrower must be null when borrowerId is null");
        assertNull(result.getBorrowerId());
        verifyNoInteractions(userServiceClient);
    }

    @Test
    void getApplicationFormData_borrowerNull_whenUserServiceFails() {
        UUID borrowerId = UUID.randomUUID();
        Application app = Application.builder()
                .id(3L)
                .applicationNumber("APP-2026-0003")
                .borrowerId(borrowerId)
                .age(35)
                .gender(Application.Gender.MALE)
                .status(Application.ApplicationStatus.SUBMITTED)
                .build();

        when(loanApplicationRepository.findById(3L)).thenReturn(Optional.of(app));
        when(userServiceClient.getByCode(borrowerId)).thenReturn(null);

        ApplicationFormDataResponse result = applicationService.getApplicationFormData(3L);

        assertNull(result.getBorrower(), "borrower must be null when user-service returns null");
        assertEquals("SUBMITTED", result.getStatus());
    }
}
