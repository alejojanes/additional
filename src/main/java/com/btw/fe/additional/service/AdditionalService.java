package com.btw.fe.additional.service;

import com.btw.fe.additional.model.Additional;

import java.util.List;

public interface AdditionalService {

    List<Additional> findAdditional(String prefijo, String numinvoice);

}
