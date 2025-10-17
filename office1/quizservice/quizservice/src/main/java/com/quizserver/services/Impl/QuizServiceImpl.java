package com.quizserver.services.Impl;

import com.quizserver.Dto.QuizDto;
import com.quizserver.entities.Quiz;
import com.quizserver.repositories.QuizRepository;
import com.quizserver.services.QuizService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuizServiceImpl implements QuizService {

    private final QuizRepository quizRepository;

    public QuizServiceImpl(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    @Override
    public QuizDto create(Quiz quiz) {
        QuizDto dto;
        try {
            Quiz saved = quizRepository.save(quiz);
            dto = new QuizDto("SUCCESS", saved.getId());
        } catch (Exception ex) {
            dto = new QuizDto(ex.getMessage());
        }
        return dto;
    }

//    @Override
//    public List<Quiz> getAll() {
//        return quizRepository.findAll();
//    }
    @Override
    public List<QuizDto> getAll() {
        return quizRepository.findAll()
                .stream()
                .map(q -> new QuizDto(null, q.getId(), q.getTitle()))
                .toList();
    }

    @Override
    public QuizDto getById(Long id) {
        Optional<Quiz> opt = quizRepository.findById(id);
        if (opt.isPresent()) {
            Quiz q = opt.get();
            return new QuizDto("Record Found", q.getId(), q.getTitle());
        }
        return new QuizDto("Record NOT Found");
    }



    @Override
    public QuizDto deleteById(Long id) {
        Optional<Quiz> opt = quizRepository.findById(id);
        if (opt.isPresent()) {
            quizRepository.deleteById(id);
            return new QuizDto("Quiz Deleted with ID: " + id, null, null);
        }
        return new QuizDto("Quiz Not Found for Deletion");
    }

    @Override
    public QuizDto deleteAll() {
        long count = quizRepository.count();
        if (count > 0) {
            quizRepository.deleteAll();
            return new QuizDto("All Quizzes Deleted (" + count + ")", null, null);
        }
        return new QuizDto("No Quizzes Found for Deletion");
    }
}
