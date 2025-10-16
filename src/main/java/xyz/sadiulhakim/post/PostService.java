package xyz.sadiulhakim.post;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepo repository;

    @Transactional
    public Post save(Post post) {
        return repository.save(post);
    }

    @Transactional(readOnly = true)
    public List<Post> findAll() {
        return repository.findAll();
    }

    @Transactional
    public void delete(long id) {
        repository.deleteById(id);
    }

    public Post findById(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Post is not found with id " + id));
    }
}
