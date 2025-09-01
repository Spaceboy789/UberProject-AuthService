package com.example.UberProject_AuthServices.services;

import com.example.UberProject_AuthServices.dtos.PassengerDto;
import com.example.UberProject_AuthServices.dtos.PassengerSigUpRequestDto;
import com.example.UberProject_EntityService.models.Passenger;
import com.example.UberProject_AuthServices.repositeries.PassengerRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final PassengerRepository passengerRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public AuthService(PassengerRepository passengerRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.passengerRepository = passengerRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public PassengerDto sigupPassenger(PassengerSigUpRequestDto  passengerSigUpRequestDto) {
        Passenger passenger = Passenger.builder()
                .email(passengerSigUpRequestDto.getEmail())
                .name(passengerSigUpRequestDto.getName())
                .password(bCryptPasswordEncoder.encode(passengerSigUpRequestDto.getPassword()))
                .phoneNumber(passengerSigUpRequestDto.getPhoneNumber())
                .build();

        Passenger newpassenger =passengerRepository.save(passenger);
        return PassengerDto.from(newpassenger);

    }

}
