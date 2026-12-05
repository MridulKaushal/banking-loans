package com.mkdev.loans.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name = "Response",
        description = "Schema to hold successful responses"
)
public class ResponseDto {

    @Schema(
            description = "Status message in the response",
            example = "Request processed successfully"
    )
    private String statusMessage;

}
