package com.quizserver.services.Impl;

import com.quizserver.Dto.AnswerDto;
import com.quizserver.Dto.AnswerRequestDto;
import com.quizserver.entities.Answer;
import com.quizserver.entities.Question;
import com.quizserver.entities.Submission;
import com.quizserver.repositories.AnswerRepository;
import com.quizserver.repositories.QuestionRepository;
import com.quizserver.repositories.SubmissionRepository;
import com.quizserver.services.AnswerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnswerServiceImpl implements AnswerService {

//    private final AnswerRepository answerRepository;
//
//    public AnswerServiceImpl(AnswerRepository answerRepository) {
//        this.answerRepository = answerRepository;
//    }
private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;      // add this
    private final SubmissionRepository submissionRepository;  // add this

    public AnswerServiceImpl(AnswerRepository answerRepository,
                             QuestionRepository questionRepository,
                             SubmissionRepository submissionRepository) {
        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
        this.submissionRepository = submissionRepository;
    }

//    @Override
//    public AnswerDto create(Answer answer) {
//        AnswerDto dto;
//        try {
//            Answer saved = answerRepository.save(answer);
//            dto = new AnswerDto("SUCCESS", saved.getId(),null,null,null,null);
//        } catch (Exception ex) {
//            dto = new AnswerDto(ex.getMessage());
//        }
//        return dto;
//    }
@Override
public AnswerDto createFromDto(AnswerRequestDto dto) {
    try {
        // Fetch Question and Submission
        Question question = questionRepository.findById(dto.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found"));
        Submission submission = submissionRepository.findById(dto.getSubmissionId())
                .orElseThrow(() -> new RuntimeException("Submission not found"));

        // Map DTO to Entity
        Answer answer = new Answer();
        answer.setProvidedAnswer(dto.getProvidedAnswer());
        answer.setLongAnswer(dto.getLongAnswer());
        answer.setQuestion(question);
        answer.setSubmission(submission);

        // Save Entity
        Answer saved = answerRepository.save(answer);

        // Map Entity to Response DTO
        return new AnswerDto("SUCCESS", saved.getId());

    } catch (Exception ex) {
        return new AnswerDto(ex.getMessage());
    }
}


    //    @Override
//    public List<Answer> getAll() {
//        return answerRepository.findAll();
//    }
@Override
public List<AnswerDto> getAll() {
    return answerRepository.findAll()
            .stream()
            .map(a -> new AnswerDto(
                    null,
                    a.getId(),
                    a.getSubmission() != null ? a.getSubmission().getId() : null,
                    a.getQuestion() != null ? a.getQuestion().getId() : null,
                    a.getProvidedAnswer(),
                    a.getLongAnswer()
            ))
            .toList();
}


    @Override
    public AnswerDto getById(Long id) {
        Optional<Answer> opt = answerRepository.findById(id);
        if (opt.isPresent()) {
            Answer a = opt.get();
            return new AnswerDto("Record Found", a.getId(),
                    a.getSubmission().getId(),
                    a.getQuestion().getId(),
                    a.getProvidedAnswer(),
                    a.getLongAnswer());
        }
        return new AnswerDto("Record NOT Found");
    }

    @Override
    public AnswerDto deleteById(Long id) {
        Optional<Answer> opt = answerRepository.findById(id);
        if (opt.isPresent()) {
            answerRepository.deleteById(id);
            return new AnswerDto("Answer Deleted with ID: " + id, null, null, null, null, null);
        }
        return new AnswerDto("Answer Not Found for Deletion");
    }

    @Override
    public AnswerDto deleteAll() {
        long count = answerRepository.count();
        if (count > 0) {
            answerRepository.deleteAll();
            return new AnswerDto("All Answers Deleted (" + count + ")", null, null, null, null, null);
        }
        return new AnswerDto("No Answers Found for Deletion");
    }
}
