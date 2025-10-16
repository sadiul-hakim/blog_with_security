package xyz.sadiulhakim.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo repository;

    @Transactional
    public User save(User post) {
        return repository.save(post);
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return repository.findAll();
    }

    @Transactional
    public void delete(long id) {
        repository.deleteById(id);
    }
}
