package com.btw.fe.additional.repository;

import com.btw.fe.additional.model.Additional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdditionalRepositoryCustom {

    List<Additional> findAdditional(String prefijo, String numinvoice);
}
