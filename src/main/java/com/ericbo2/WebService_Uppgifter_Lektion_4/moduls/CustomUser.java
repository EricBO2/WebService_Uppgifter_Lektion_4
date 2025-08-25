package com.ericbo2.WebService_Uppgifter_Lektion_4.moduls;

public record CustomUser(
        int id,
        String username,
        String password,
        Boolean accountEnabled
) {

}
