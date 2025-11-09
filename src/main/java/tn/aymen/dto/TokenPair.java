package tn.aymen.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TokenPair {


    private String accesToken;
    private String refreshToken;


}
