package com.example.practicaAlejandroWEB.services.phone;

import com.example.practicaAlejandroWEB.models.phone.PhoneRepository;
import org.springframework.stereotype.Service;

@Service
public class PhoneService {
    private PhoneRepository phoneService;

    public PhoneService(PhoneRepository phoneService){
        this.phoneService = phoneService;
    }


}
