package com.btw.fe.additional.service.impl;

import com.btw.fe.additional.model.Additional;
import com.btw.fe.additional.repository.AdditionalRepository;
import com.btw.fe.additional.service.AdditionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdditionalServiceImpl implements AdditionalService {

    @Autowired
    private AdditionalRepository additionalRepository;

    @Override
    public List<Additional> findAdditional(String prefijo, String numinvoice) {
        return additionalRepository.findAdditional(prefijo,numinvoice);
    }
}
