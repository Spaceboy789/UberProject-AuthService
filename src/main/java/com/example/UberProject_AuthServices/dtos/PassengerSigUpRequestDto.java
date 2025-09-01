package com.example.UberProject_AuthServices.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PassengerSigUpRequestDto {
    private String email;
    private String password;
    private String phoneNumber;
    private String name;

}
