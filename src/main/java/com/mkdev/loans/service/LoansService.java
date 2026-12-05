package com.mkdev.loans.service;

import com.mkdev.loans.constants.LoansConstants;
import com.mkdev.loans.dto.LoansDto;
import com.mkdev.loans.entity.Loans;
import com.mkdev.loans.exception.LoanAlreadyPresentException;
import com.mkdev.loans.exception.ResourceNotFoundException;
import com.mkdev.loans.mapper.LoansMapper;
import com.mkdev.loans.repository.LoansRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class LoansService {

    LoansRepository loansRepository;


    public void createLoan(String mobileNumber){

        Optional<Loans> loan = loansRepository.findByMobileNumber(mobileNumber);

        if(loan.isPresent()){
            throw new LoanAlreadyPresentException("Loan already registered with the mobile number " + mobileNumber);
        }
        loansRepository.save(createLoans(mobileNumber));
    }

    private Loans createLoans(String mobileNumber){
        Loans newLoan = new Loans();
        long loanNumber = 100000000000L + new Random().nextLong(90000000000L);
        newLoan.setLoanNumber(Long.toString(loanNumber));
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanType(LoansConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoansConstants.LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoansConstants.LOAN_LIMIT);

        return newLoan;
    }

    public LoansDto fetchLoans(String mobileNumber){

        Loans loans = loansRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Loan","mobileNumber",mobileNumber)
                );
        return LoansMapper.mapToLoansDto(loans,new LoansDto());
    }

    public void updateLoans(LoansDto loansDto){
        Loans loans = loansRepository.findByLoanNumber(loansDto.getLoanNumber())
                .orElseThrow(
                        ()-> new ResourceNotFoundException("Loan","loan Number",loansDto.getLoanNumber())
                );
        LoansMapper.mapToLoans(loansDto,loans);
        loansRepository.save(loans);
    }

    public void deleteLoans(String mobileNumber){
        Loans loan = loansRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(
                        ()-> new ResourceNotFoundException("Loan","mobile number",mobileNumber)
                );
        loansRepository.deleteById(loan.getLoanId());
    }

}
