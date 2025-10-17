package com.quizserver.services.Impl;

import com.quizserver.Dto.SubmissionDto;
import com.quizserver.aspects.LimitQuizAttempts;
import com.quizserver.entities.Submission;
import com.quizserver.repositories.SubmissionRepository;
import com.quizserver.services.SubmissionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;

    public SubmissionServiceImpl(SubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }
    @LimitQuizAttempts
    @Override
    public SubmissionDto create(Submission submission) {
        SubmissionDto dto;
        try {
            submission.setSubmittedAt(LocalDateTime.now());
            Submission saved = submissionRepository.save(submission);

            dto = new SubmissionDto("SUCCESS", saved.getId(), null,null,null);
        } catch (Exception ex) {
            dto = new SubmissionDto( ex.getMessage());
        }
        return dto;
    }

//    @Override
//    public List<Submission> getAll() {
//        return submissionRepository.findAll();
//    }
@Override
public List<SubmissionDto> getAll() {
    return submissionRepository.findAll()
            .stream()
            .map(s -> new SubmissionDto(
                    null,
                    s.getId(),
                    s.getQuiz() != null ? s.getQuiz().getId() : null,
                    s.getUserId(),
                    s.getSubmittedAt()
            ))
            .toList();
}

    @Override
    public SubmissionDto getById(Long id) {
        Optional<Submission> opt = submissionRepository.findById(id);
        if (opt.isPresent()) {
            Submission s = opt.get();
            return new SubmissionDto("Record Found",
                    s.getId(),
                    s.getQuiz().getId(),
                    s.getUserId(),
                    s.getSubmittedAt()
            );
        }
        return new SubmissionDto("Record NOT Found");
    }

    @Override
    public SubmissionDto deleteById(Long id) {
        Optional<Submission> opt = submissionRepository.findById(id);
        if (opt.isPresent()) {
            submissionRepository.deleteById(id);
            return new SubmissionDto("Submission Deleted with ID: " + id, null, null, null, null);
        }
        return new SubmissionDto("Submission Not Found for Deletion");
    }

    @Override
    public SubmissionDto deleteAll() {
        long count = submissionRepository.count();
        if (count > 0) {
            submissionRepository.deleteAll();
            return new SubmissionDto("All Submissions Deleted (" + count + ")", null, null, null, null);
        }
        return new SubmissionDto("No Submissions Found for Deletion");
    }
}
