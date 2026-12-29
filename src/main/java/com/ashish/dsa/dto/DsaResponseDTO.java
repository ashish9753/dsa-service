package com.ashish.dsa.dto;

import com.ashish.dsa.entity.DsaEntiry;
import lombok.Data;

@Data
public class DsaResponseDTO {
    private Long id;
    private String title;
    private String description;
    private DsaEntiry.Difficulty difficulty;
    private String topic;
    private String platform;
    private String problemUrl;
    private String gfgUrl;
}
