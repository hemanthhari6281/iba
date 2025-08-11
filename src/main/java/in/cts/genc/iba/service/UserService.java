package in.cts.genc.iba.service;

import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.exception.DuplicateUserException;
import in.cts.genc.iba.exception.UserNotFoundException;
import in.cts.genc.iba.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UsersRepository usersRepository;

    @Autowired
    public UserService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public Users registerUser(Users user) {
        if (usersRepository.existsByUsername(user.getUsername())) {
            throw new DuplicateUserException("Username already exists");
        }
        if (usersRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateUserException("Email already exists");
        }
        return usersRepository.save(user);
    }

    public Users getUserByUsername(String username) {
        return usersRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("username", username));
    }

    public Users getUserByEmail(String email) {
        return usersRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("email", email));
    }

    public Users getUserById(String id) {
        return usersRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("id", id));
    }

    public void deleteUser(String id) {
        Users user = getUserById(id);
        usersRepository.delete(user);
    }

    public Users updateUser(String id, Users updatedUser) {
        Users existing = getUserById(id);
        existing.setEmail(updatedUser.getEmail());
        existing.setMobile(updatedUser.getMobile());
        return usersRepository.save(existing);
    }
}
