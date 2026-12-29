package com.ashish.dsa.service;


import com.ashish.dsa.dto.DsaRequestDTO;
import com.ashish.dsa.dto.DsaResponseDTO;
import com.ashish.dsa.entity.DsaEntiry;
import com.ashish.dsa.repository.DsaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DsaService {

    private final DsaRepository dsaRepository;

    public DsaService(DsaRepository dsaRepository){
        this.dsaRepository = dsaRepository;
    }

    public ResponseEntity<DsaResponseDTO> addQuestion(DsaRequestDTO dsaRequestDTO){
        if (dsaRequestDTO.getTitle() == null || dsaRequestDTO.getTitle().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        DsaEntiry question = new DsaEntiry();

        question.setId(null);
        question.setDescription(dsaRequestDTO.getDescription());
        question.setDifficulty(dsaRequestDTO.getDifficulty());
        question.setPlatform(dsaRequestDTO.getPlatform());
        question.setProblemUrl(dsaRequestDTO.getProblemUrl());
        question.setGfgUrl(dsaRequestDTO.getGfgUrl());
        question.setTitle(dsaRequestDTO.getTitle());
        question.setTopic(dsaRequestDTO.getTopic());

        DsaEntiry saved = dsaRepository.save(question);

        DsaResponseDTO response = new DsaResponseDTO();

        response.setDescription(saved.getDescription());
        response.setDifficulty(saved.getDifficulty());
        response.setId(saved.getId());
        response.setPlatform(saved.getPlatform());
        response.setProblemUrl(saved.getProblemUrl());
        response.setGfgUrl(saved.getGfgUrl());
        response.setTitle(saved.getTitle());
        response.setTopic(saved.getTopic());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    public ResponseEntity<List<DsaResponseDTO>> getAllQuestions(){
        List<DsaEntiry> questions = dsaRepository.findAll();

        List<DsaResponseDTO> response = new ArrayList<>();

        for(DsaEntiry q: questions){
            DsaResponseDTO dto = new DsaResponseDTO();

            dto.setId(q.getId());
            dto.setTopic(q.getTopic());
            dto.setDescription(q.getDescription());
            dto.setDifficulty(q.getDifficulty());
            dto.setPlatform(q.getPlatform());
            dto.setProblemUrl(q.getProblemUrl());
            dto.setGfgUrl(q.getGfgUrl());
            dto.setTitle(q.getTitle());

            response.add(dto);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);

    }

    public ResponseEntity<DsaResponseDTO> getQuestion(Long id){
        Optional<DsaEntiry> questionOptional = dsaRepository.findById(id);

        if(questionOptional.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        DsaEntiry question = questionOptional.get();
        DsaResponseDTO response = new DsaResponseDTO();

        response.setId(question.getId());
        response.setTopic(question.getTopic());
        response.setDescription(question.getDescription());
        response.setDifficulty(question.getDifficulty());
        response.setPlatform(question.getPlatform());
        response.setProblemUrl(question.getProblemUrl());
        response.setGfgUrl(question.getGfgUrl());
        response.setTitle(question.getTitle());

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    public ResponseEntity<DsaResponseDTO> updateQuestion(DsaRequestDTO dsaRequestDTO, Long id) {

        Optional<DsaEntiry> question = dsaRepository.findById(id);

        if (question.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        DsaEntiry existQuestion = question.get();

        if (dsaRequestDTO.getDescription() != null) {
            existQuestion.setDescription(dsaRequestDTO.getDescription());
        }

        if (dsaRequestDTO.getDifficulty() != null) {
            existQuestion.setDifficulty(dsaRequestDTO.getDifficulty());
        }

        if (dsaRequestDTO.getPlatform() != null) {
            existQuestion.setPlatform(dsaRequestDTO.getPlatform());
        }

        if (dsaRequestDTO.getProblemUrl() != null) {
            existQuestion.setProblemUrl(dsaRequestDTO.getProblemUrl());
        }

        if (dsaRequestDTO.getGfgUrl() != null) {
            existQuestion.setGfgUrl(dsaRequestDTO.getGfgUrl());
        }

        if (dsaRequestDTO.getTitle() != null && !dsaRequestDTO.getTitle().isBlank()) {
            existQuestion.setTitle(dsaRequestDTO.getTitle());
        }

        if (dsaRequestDTO.getTopic() != null) {
            existQuestion.setTopic(dsaRequestDTO.getTopic());
        }

        DsaEntiry saved = dsaRepository.save(existQuestion);

        DsaResponseDTO response = new DsaResponseDTO();

        response.setId(saved.getId());
        response.setDescription(saved.getDescription());
        response.setDifficulty(saved.getDifficulty());
        response.setPlatform(saved.getPlatform());
        response.setProblemUrl(saved.getProblemUrl());
        response.setGfgUrl(saved.getGfgUrl());
        response.setTitle(saved.getTitle());
        response.setTopic(saved.getTopic());

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    public ResponseEntity<String> deleteQuestion(Long id){
        Optional<DsaEntiry> questionOptional = dsaRepository.findById(id);

        if(questionOptional.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Question not found. ID: " + id);
        }

        DsaEntiry existQuestion = questionOptional.get();

        dsaRepository.delete(existQuestion);

        return ResponseEntity.status(HttpStatus.OK)
                .body("Question deleted successfully. ID: " + id);
    }

    public ResponseEntity<List<DsaResponseDTO>> filterQuestion(String topic, DsaEntiry.Difficulty difficulty){

        List<DsaEntiry> question;
        boolean hasTopic = topic != null && !topic.isBlank();

        if(hasTopic && difficulty != null){

            question = dsaRepository.findByTopicIgnoreCaseAndDifficulty(topic.trim(), difficulty);
        }

        else if(hasTopic){
            question = dsaRepository.findByTopicIgnoreCase(topic.trim());
        }

        else if(difficulty != null){
            question = dsaRepository.findByDifficulty(difficulty);
        }

        else {
            question = dsaRepository.findAll();
        }

        List<DsaResponseDTO> response = new ArrayList<>();

        for (DsaEntiry q : question) {

            DsaResponseDTO dto = new DsaResponseDTO();

            dto.setId(q.getId());
            dto.setTitle(q.getTitle());
            dto.setTopic(q.getTopic());
            dto.setDescription(q.getDescription());
            dto.setDifficulty(q.getDifficulty());
            dto.setPlatform(q.getPlatform());
            dto.setProblemUrl(q.getProblemUrl());
            dto.setGfgUrl(q.getGfgUrl());

            response.add(dto);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }


}
