package com.ashish.dsa.controller;


import com.ashish.dsa.dto.DsaRequestDTO;
import com.ashish.dsa.dto.DsaResponseDTO;
import com.ashish.dsa.entity.DsaEntiry;
import com.ashish.dsa.service.DsaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dsa")
public class DsaController {

    private final DsaService dsaService;

    public DsaController(DsaService dsaService){
        this.dsaService = dsaService;
    }

    @PostMapping("/addquestion")
    public ResponseEntity<DsaResponseDTO> addQuestion(@RequestBody DsaRequestDTO dsaRequestDTO){
        return dsaService.addQuestion(dsaRequestDTO);
    }

    @GetMapping("/getallquestions")
    public ResponseEntity<List<DsaResponseDTO>> getAllQuestions(){
        return dsaService.getAllQuestions();
    }

    @GetMapping("/getquestion/{id}")
    public ResponseEntity<DsaResponseDTO> getQuestion(@PathVariable Long id){
        return dsaService.getQuestion(id);
    }

    @PatchMapping("/updateQuestion/{id}")
    public ResponseEntity<DsaResponseDTO> updateQuestion(@RequestBody DsaRequestDTO dsaRequestDTO, @PathVariable Long id){
        return dsaService.updateQuestion(dsaRequestDTO, id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Long id){
        return dsaService.deleteQuestion(id);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<DsaResponseDTO>> filterQuestion(@RequestParam(required = false) String topic, @RequestParam(required = false) DsaEntiry.Difficulty difficulty){
        return dsaService.filterQuestion(topic, difficulty);
    }

}
