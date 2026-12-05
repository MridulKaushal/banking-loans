package com.mkdev.loans.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
        name = "Error Response",
        description = "Schema to hold error responses"
)
public class ErrorResponseDto {

    @Schema(
            description = "API path called by the client"
    )
    private String apiPath;

    @Schema(
            description = "Error message representing the error happened"
    )
    private String message;

    @Schema(
            description = "Time representing when the error happened"
    )
    private LocalDateTime errorTime;

}
