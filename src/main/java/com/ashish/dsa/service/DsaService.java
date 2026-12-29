package com.ashish.dsa.service;


import com.ashish.dsa.dto.DsaRequestDTO;
import com.ashish.dsa.dto.DsaResponseDTO;
import com.ashish.dsa.entity.DsaEntiry;
import com.ashish.dsa.repository.DsaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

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

        DsaEntiry questiion = new DsaEntiry();

        questiion.setId(dsaRequestDTO.getId());
        questiion.setDescription(dsaRequestDTO.getDescription());
        questiion.setDifficulty(dsaRequestDTO.getDifficulty());
        questiion.setPlatform(dsaRequestDTO.getPlatform());
        questiion.setProblemUrl(dsaRequestDTO.getProblemUrl());
        questiion.setTitle(dsaRequestDTO.getTitle());
        questiion.setTopic(dsaRequestDTO.getTopic());

        DsaEntiry saved = dsaRepository.save(questiion);

        DsaResponseDTO response = new DsaResponseDTO();

        response.setDescription(saved.getDescription());
        response.setDifficulty(saved.getDifficulty());
        response.setId(saved.getId());
        response.setPlatform(saved.getPlatform());
        response.setProblemUrl(saved.getProblemUrl());
        response.setTitle(saved.getTitle());
        response.setTopic(saved.getTopic());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    public ResponseEntity<List<DsaResponseDTO>> getALlQuestions(){
        List<DsaEntiry> questions = dsaRepository.findAll();

        if(questions.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        List<DsaResponseDTO> response = new ArrayList<>();

        for(DsaEntiry q: questions){
            DsaResponseDTO dto = new DsaResponseDTO();

            dto.setId(q.getId());
            dto.setTopic(q.getTopic());
            dto.setDescription(q.getDescription());
            dto.setDifficulty(q.getDifficulty());
            dto.setPlatform(q.getPlatform());
            dto.setProblemUrl(q.getProblemUrl());
            dto.setTitle(q.getTitle());

            response.add(dto);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);

    }

    public ResponseEntity<DsaResponseDTO> getQuestion(Long id){
        Optional<DsaEntiry> Question = dsaRepository.findById(id);

        if(Question.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        DsaResponseDTO response = new DsaResponseDTO();

        response.setId(Question.get().getId());
        response.setTopic(Question.get().getTopic());
        response.setDescription(Question.get().getDescription());
        response.setDifficulty(Question.get().getDifficulty());
        response.setPlatform(Question.get().getPlatform());
        response.setProblemUrl(Question.get().getProblemUrl());
        response.setTitle(Question.get().getTitle());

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

        if (dsaRequestDTO.getTitle() != null) {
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
        response.setTitle(saved.getTitle());
        response.setTopic(saved.getTopic());

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    public ResponseEntity<String> deleteQuestion(Long id){
        Optional<DsaEntiry> Question = dsaRepository.findById(id);

        if(Question.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Sorry User Not Found!!!");
        }

        DsaEntiry existQuestion = Question.get();

        dsaRepository.delete(existQuestion);

        return ResponseEntity.status(HttpStatus.OK)
                .body("Question deleted successfully. ID: " + id);
    }

    public ResponseEntity<List<DsaResponseDTO>> filterQuestion(String topic, DsaEntiry.Difficulty difficulty){

        List<DsaEntiry> question;

        if(topic != null && difficulty != null){

            question = dsaRepository.findByTopicIgnoreCaseAndDifficulty(topic , difficulty);
        }

        else if(topic != null){
            question = dsaRepository.findByTopicIgnoreCase(topic);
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

            response.add(dto);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }


}
