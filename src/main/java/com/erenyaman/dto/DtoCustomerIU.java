package com.erenyaman.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class DtoCustomerIU {

    @NotNull(message = "TCKN cannot be null")
    @Size(min = 11, max = 11, message = "TCKN must be exactly 11 characters")
    private String tckn;

    @NotEmpty(message = "First name cannot be left blank!")
    private String first_name;

    @NotEmpty(message = "Last name cannot be left blank!")
    private String last_name;
}
