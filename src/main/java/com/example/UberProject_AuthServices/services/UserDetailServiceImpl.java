package com.example.UberProject_AuthServices.services;

import com.example.UberProject_AuthServices.helper.AuthPassengerDetail;
import com.example.UberProject_AuthServices.repositeries.PassengerRepository;
import com.example.UberProject_EntityService.models.Passenger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    private PassengerRepository passengerRepository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Passenger> passenger = passengerRepository.getPassengerByEmail(email);
        if(passenger.isPresent()) {
            return new AuthPassengerDetail(passenger.get());
        }else{
            throw new UsernameNotFoundException("can not found user that email");
        }

    }
}
