package com.beryl.Consulting.BerylSpringApp.domain;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import jakarta.validation.constraints.NotNull;

@JacksonXmlRootElement(localName = "Order")
public class OrderXml {

    @JacksonXmlProperty
    @NotNull
    private String orderId;

    @JacksonXmlProperty
    private String customerName;

    @JacksonXmlProperty
    private Double amount;

    // getters & setters
}
