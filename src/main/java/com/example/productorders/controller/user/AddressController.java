package com.example.productorders.controller.user;


import com.example.productorders.entity.Address;
import com.example.productorders.entity.User;
import com.example.productorders.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/address")
@PreAuthorize("hasRole('USER')")
public class AddressController {

    @Autowired
    private AddressRepository addressRepo;

    @PostMapping
    public Address addAddress(
            @AuthenticationPrincipal User user,
            @RequestBody Address address) {

        address.setUser(user);
        return addressRepo.save(address);
    }
}

