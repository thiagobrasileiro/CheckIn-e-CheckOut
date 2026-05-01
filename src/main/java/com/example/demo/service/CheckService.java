package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CheckOutDTO;
import com.example.demo.dto.CheckinDTO;
import com.example.demo.dto.CheckinResponseDTO;
import com.example.demo.dto.CheckoutResponseDTO;
import com.example.demo.entity.Arquivo;
import com.example.demo.entity.CheckOut;
import com.example.demo.entity.Checkin;
import com.example.demo.entity.Posto;
import com.example.demo.repository.CheckinRepository;
import com.example.demo.repository.CheckoutRepository;
import com.example.demo.repository.PostoRepository;

@Service
public class CheckService {

    
    @Autowired
    private PostoRepository postoRepository;

    @Autowired
    private ArquivoService arquivoService;

    @Autowired
    private CheckinRepository checkinRepository;

    @Autowired
    private CheckoutRepository checkoutRepository;


    public CheckinResponseDTO checkin(CheckinDTO dto){

        Posto posto = postoRepository.findById(dto.getPostoId()).orElseThrow();

        Checkin checkin = new Checkin();
        
        checkin.setPosto(posto);

        Arquivo arquivo = arquivoService.upload(dto.getFoto());

        checkin.setFoto(arquivo);
        
        Checkin checkinSalvo = checkinRepository.save(checkin);

        CheckinResponseDTO crd = new CheckinResponseDTO();

        crd.setPosto(posto.getPosto());
        crd.setHorario(checkinSalvo.getCreatedAt());

        return crd;
    }

    public CheckoutResponseDTO checkout(CheckOutDTO dto){

        Posto posto = postoRepository.findById(dto.getPostoId()).orElseThrow();

        CheckOut checkout = new CheckOut();

        checkout.setPosto(posto);

        Arquivo arquivo = arquivoService.upload(dto.getFoto());

        checkout.setFoto(arquivo);

        CheckOut checkoutSalvo = checkoutRepository.save(checkout);

        CheckoutResponseDTO crd = new CheckoutResponseDTO();

        crd.setPosto(posto.getPosto());
        crd.setHorario(checkoutSalvo.getCreatedAt());

        return crd;


    }


}
