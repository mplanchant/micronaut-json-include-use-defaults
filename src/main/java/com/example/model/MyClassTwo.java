package com.example.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Serdeable
@Introspected
public class MyClassTwo {
    @NotNull
    @JsonProperty("date")
    private final LocalDate date;

    @Nullable
    @JsonProperty("myEnum")
    @JsonInclude(JsonInclude.Include.USE_DEFAULTS)
    private final MyEnum myEnum;

    public MyClassTwo(LocalDate date, MyEnum myEnum) {
        this.date = date;
        this.myEnum = myEnum;
    }

    public LocalDate getOrderDate() {
        return date;
    }

    public MyEnum getMyEnum() {
        return myEnum;
    }
}
