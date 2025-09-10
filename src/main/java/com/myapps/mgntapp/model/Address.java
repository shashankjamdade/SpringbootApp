package com.myapps.mgntapp.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Schema(description = "Address entity containing address details.")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {
    @Schema(description = "Street address", example = "505 Main St", required = true)
    private String address;
    @Schema(description = "City", example = "Mumbai", required = true)
    private String city;
    @Schema(description = "Pincode", example = "400001", required = true)
    private String pincode;
    @Schema(description = "State", example = "MH", required = true)
    private String state;
    @Schema(description = "Country", example = "IN", required = true)
    private String country;
}
