package com.douaa.accessoires.dto;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccessoireDTO {
    private Long codeAcc;
    private String designation;
    private Double tarif;
    private Date dateAjout;
    private String nomCoul;
}