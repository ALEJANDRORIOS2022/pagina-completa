package com.example.practicaAlejandroWEB.controllers.phone;

import com.example.practicaAlejandroWEB.services.phone.PhoneService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/phone")
@CrossOrigin({"*"})
public class PhoneController {
    private PhoneService phoneService;

    public PhoneController(PhoneService phoneService) {
        this.phoneService = phoneService;
    }
}
