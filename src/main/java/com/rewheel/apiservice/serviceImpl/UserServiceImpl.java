package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.entity.Suscription;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.TypePlan;
import com.rewheel.apiservice.enums.UserRole;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.UserMapper;
import com.rewheel.apiservice.repository.SuscriptionRepository;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigInteger;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final SuscriptionRepository suscriptionRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = UserMapper.mapToEntity(userDTO);
//        user.setPassword(passwordEncoder.encode("p4ssw0rd_12Generic"));
        UUID SUSCRIPTION_BASIC_UNIVERSAL = UUID.fromString("b2d68a5b-8d9f-4b24-8c75-3f620aa76029");
        Suscription suscription = suscriptionRepository.findByUuid(SUSCRIPTION_BASIC_UNIVERSAL)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Suscription not found"))
                ;
        user.setSuscription(suscription);
        User savedUser = userRepository.save(user);
        return UserMapper.mapToDTO(savedUser);
    }

    @Override
    @Transactional
    public UserDTO getUserByUUID(UUID uuid) {
        User user = userRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        user.getUserEvents().size();
        return UserMapper.mapToDTO(user);
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO, UUID uuid) {
        User user = userRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        if(userDTO.getPassword() != null){
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }
        User userUpdate = UserMapper.mapUpdateToEntity(user, userDTO);
        return UserMapper.mapToDTO(userRepository.save(userUpdate));
    }


    @Override
    public String deleteUser(UUID uuid) {
        User user = userRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        userRepository.delete(user);
        return
                "The user with UUID: " + uuid + ", user:" + user.toString()
                        + " has been deleted successfully" ;
    }

    @Override
    public String updateUserPoints(UUID uuid, BigInteger points) {
        User user = userRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        user.setPoints(points);
        userRepository.save(user);
        return "The user with UUID: " + uuid + " has been updated successfully with points: " + points;
    }

    @Override
    @Transactional
    public Page<UserDTO> getAllUsers(int page) {
        int size = 10;
        Page<User> users = userRepository.findAll(PageRequest.of(page, size));
        return users.map(UserMapper::mapToDTO);
    }

    @Override
    @Transactional
    public UserDTO getMeByEmail(String username) {
        User user = userRepository.findByEmail(username).orElseThrow(
                () -> new ResourceNotFound("User not found with email: " + username)
        );
        return UserMapper.mapToDTO(user);
    }

    @Override
    @Transactional
    public List<UserDTO> searchUser(String search) {
        List<User> users = userRepository.search(search)
                .orElseThrow(
                        () -> new ResourceNotFound("No user found with search: " + search)
                );

        return UserMapper.mapToDTOList(users);
    }

    @Override
    public UserDTO changeRole(UUID uuid, String role) {
        User user = userRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        UserRole transformRole = role.toUpperCase().equals("ADMIN") ? UserRole.ADMIN : UserRole.USER;
        user.setRole(transformRole);
        User savedUser = userRepository.save(user);
        return UserMapper.mapToDTO(savedUser);
    }

    @Override
    public List<UserDTO> getAllUsersForSearch() {
        List<User> users = userRepository.findAll();
        return UserMapper.maptoDTOListOnlyUser(users);
    }
}
