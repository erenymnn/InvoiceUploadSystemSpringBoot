package com.erenyaman.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class DtoCustomerIU {

    @NotEmpty(message = "Name field cannot be left blank!")
    private Long id;

    @NotEmpty(message = "Name field cannot be left blank!")
    @Size(min = 11, max =11,message ="The firstName field must be at least 10 characters and at most 10 characters." )
    private Long tckn;

    @NotEmpty(message = "Name field cannot be left blank!")
    private String first_name;

    @NotEmpty(message = "Name field cannot be left blank!")
    private String last_name;

}
