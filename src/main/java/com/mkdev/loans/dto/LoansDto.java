package com.mkdev.loans.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(
        name = "Loans",
        description = "Schema to hold Loan information"
)
public class LoansDto {

    @NotEmpty(message = "mobile number cannot be empty")
    @Pattern(regexp = "(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
    @Schema(
            description = "Mobile number of the customer",
            example = "1234567899"
    )
    private String mobileNumber;

    @NotEmpty(message = "loan number cannot be empty")
    @Pattern(regexp = "(^$|[0-9]{12})",message = "loan number must be 12 digits")
    @Schema(
            description = "Loan number of the loan",
            example = "123456789987"
    )
    private String loanNumber;

    @Schema(
            description = "Type of the loan",
            example = "Savings"
    )
    @NotEmpty(message = "loan type cannot be null or empty")
    private String loanType;

    @Schema(
            description = "Total loan availed",
            example = "100000"
    )
    @Positive(message = "Total Loan should be greater than zero")
    @NotNull(message = "Total Loan cannot be null")
    private Integer totalLoan;

    @Schema(
            description = "Total Amount Paid",
            example = "10000"
    )
    @PositiveOrZero(message = "Amount paid should be greater than or equal to zero")
    @NotNull(message = "Amount Paid cannot be null")
    private Integer amountPaid;

    @Schema(
            description = "Total amount remaining to be paid",
            example = "90000"
    )
    @PositiveOrZero(message = "Outstanding amount should be greater than or equal to zero")
    @NotNull(message = "Outstanding amount cannot be null")
    private Integer outstandingAmount;
}
