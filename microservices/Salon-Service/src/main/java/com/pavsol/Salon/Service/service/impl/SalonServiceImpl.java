package com.pavsol.Salon.Service.service.impl;

import com.pavsol.Salon.Service.modal.Salon;
import com.pavsol.Salon.Service.payload.dto.SalonDTO;
import com.pavsol.Salon.Service.payload.dto.UserDTO;
import com.pavsol.Salon.Service.repository.SalonRepository;
import com.pavsol.Salon.Service.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;

    @Override
    public Salon createSalon(SalonDTO req, UserDTO user) {
        Salon salon = new Salon();
        salon.setName(req.getName());
        salon.setAddress(req.getAddress());
        salon.setEmail(req.getEmail());
        salon.setCity(req.getCity());
        salon.setImages(req.getImages());
        salon.setOwnerId(user.getId());
        salon.setOpenTime(req.getOpenTime());
        salon.setCloseTime(req.getCloseTime());
        salon.setPhoneNumber(req.getPhoneNumber());
        return salonRepository.save(salon);
    }

    @Override
    public Salon updateSalon(
            SalonDTO salon,
            UserDTO user,
            Long salonId
    ) throws Exception {

        Salon existingSalon = salonRepository.findById(salonId)
                .orElseThrow(() -> new Exception("Salon Not Found"));

        if (!existingSalon.getOwnerId().equals(user.getId())) {
            throw new Exception("You are not authorized to update this salon");
        }

        existingSalon.setName(salon.getName());
        existingSalon.setAddress(salon.getAddress());
        existingSalon.setEmail(salon.getEmail());
        existingSalon.setCity(salon.getCity());
        existingSalon.setImages(salon.getImages());
        existingSalon.setOpenTime(salon.getOpenTime());
        existingSalon.setCloseTime(salon.getCloseTime());
        existingSalon.setPhoneNumber(salon.getPhoneNumber());

        return salonRepository.save(existingSalon);
    }

    @Override
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long salonId) throws Exception {
        Optional<Salon> opt = salonRepository.findById(salonId);
        if(opt.isPresent()) {
            return opt.get();
        }
        throw new Exception("Salon is no Found with id : " + salonId);
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) {

        return salonRepository.findByOwnerId(ownerId);
    }

    @Override
    public List<Salon> searchSalonByCity(String city) {
        return salonRepository.searchSalons(city);
    }
}
