package com.Steam.Domain.repositories;

import com.Steam.Domain.entities.Compra;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CompraRepository extends Repository<Compra, Long> {

    @Query("SELECT c FROM Compra c WHERE c.owner.id = :ownerId")
    public List<Compra> findByOwnerId(@Param("ownerId") Long ownerId);
}
