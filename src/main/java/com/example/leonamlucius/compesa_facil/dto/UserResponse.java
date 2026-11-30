package com.example.leonamlucius.compesa_facil.dto;

import java.util.Date;

public record UserResponse(

        Long chatId,
        String address,
        Date createdAt

) {

}
