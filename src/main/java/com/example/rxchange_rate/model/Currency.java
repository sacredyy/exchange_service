package com.example.rxchange_rate.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Currency {

    @Id
    private Long id = 1L;

    private CodeEnum code;


    public Currency(CodeEnum code) {
        this.code = code;
    }

    public Currency(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CodeEnum getCode() {
        return code;
    }

    public void setCode(CodeEnum code) {
        this.code = code;
    }
}
