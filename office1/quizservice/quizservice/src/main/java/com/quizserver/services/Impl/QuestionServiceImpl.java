package com.quizserver.services.Impl;

import com.quizserver.Dto.QuestionDto;
import com.quizserver.entities.Question;
import com.quizserver.repositories.QuestionRepository;
import com.quizserver.services.QuestionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionServiceImpl(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    // Create Question
    @Override
    public QuestionDto create(Question question) {
        try {
            Question saved = questionRepository.save(question);
            return new QuestionDto("SUCCESS",
                    saved.getId());
        } catch (Exception e) {
            return new QuestionDto("ERROR: " + e.getMessage());
        }
    }


//    @Override
//    public List<Question> getAll() {
//        return questionRepository.findAll();
//    }
@Override
public List<QuestionDto> getAll() {
    return questionRepository.findAll()
            .stream()
            .map(q -> new QuestionDto(
                    null,
                    q.getId(),
                    q.getText(),
                    q.getType(),
                    q.getOptions(),
                    q.getCorrectAnswer(),
                    q.getLongAnswer(),
                    q.getQuiz() != null ? q.getQuiz().getId() : null
            ))
            .toList();
}


    @Override
    public QuestionDto getById(Long id) {
        Optional<Question> opt = questionRepository.findById(id);
        if (opt.isPresent()) {
            Question q = opt.get();
            return new QuestionDto("Record Found", q.getId(), q.getText(), q.getType(), q.getOptions(), q.getCorrectAnswer(), q.getLongAnswer(), q.getQuiz().getId());}
        return new QuestionDto("Record NOT Found");
    }
//    @Override
//    public List<Question> getByQuizId(Long quizId) {
//        return questionRepository.findByQuizId(quizId);
//    }
//

    @Override
    public QuestionDto deleteById(Long id) {
        Optional<Question> opt = questionRepository.findById(id);
        if (opt.isPresent()) {
            questionRepository.deleteById(id);
            return new QuestionDto("Deleted Successfully with ID: " + id, null, null, null,null,null,null,null);
        }
        return new QuestionDto("Question NOT Found for Deletion");
    }


    @Override
    public QuestionDto deleteAll() {
        long count = questionRepository.count();
        if (count > 0) {
            questionRepository.deleteAll();
            return new QuestionDto("All Questions Deleted (" + count + ")", null, null, null, null,null,null,null);
        }
        return new QuestionDto("No Questions Found for Deletion");
    }
    @Override
    public List<QuestionDto> getByQuizId(Long quizId) {
        return questionRepository.findByQuizId(quizId)
                .stream()
                .map(q -> new QuestionDto(null,q.getId(), q.getText(), q.getType(), q.getOptions(), q.getCorrectAnswer(), q.getLongAnswer(), null)).toList();
    }
}

