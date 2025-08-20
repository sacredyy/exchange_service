package com.example.rxchange_rate.repo;


import com.example.rxchange_rate.model.CodeEnum;
import com.example.rxchange_rate.model.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface CurrencyRepository extends JpaRepository<Currency,Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Currency c SET c.code = :code WHERE c.id = 1L")
    int updateCode(@Param("code") CodeEnum code);

}
