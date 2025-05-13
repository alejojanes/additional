package com.btw.fe.additional.repository.impl;

import com.btw.fe.additional.model.Additional;
import com.btw.fe.additional.repository.AdditionalRepositoryCustom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.List;

@Repository
@PropertySource("classpath:sentences.xml")
public class AdditionalRepositoryCustomImpl implements AdditionalRepositoryCustom {

    @Autowired
    private EntityManager em;

    @Autowired
    private Environment env;

    @Override
    public List<Additional> findAdditional(String prefijo, String numinvoice) {
        String query = env.getProperty("findAdditional.sql");
        Query nativeQuery = em.createNativeQuery(query, Additional.class);
        nativeQuery.setParameter("docinvoice", prefijo);
        nativeQuery.setParameter("numfactura", numinvoice);

        em.close();

        return nativeQuery.getResultList();
    }
}
