package com.example.practicaAlejandroWEB.models.phone;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhoneRepository extends JpaRepository<BeanPhone, Long> {
}
