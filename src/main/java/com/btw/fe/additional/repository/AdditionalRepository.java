package com.btw.fe.additional.repository;

import com.btw.fe.additional.model.Additional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdditionalRepository extends AdditionalRepositoryCustom,CrudRepository<Additional, Long> {
}
