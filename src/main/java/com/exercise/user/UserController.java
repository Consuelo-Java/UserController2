package com.exercise.user;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import java.util.*;
import org.springframework.data.domain.*;

@RestController
@RequestMapping("/users")
@Validated
public class UserController {

    private final Map<Long, UserDTO> userStore = new HashMap<>();

    @GetMapping
    public Page<UserDTO> getUsers(@RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "10") int size) {
        List<UserDTO> users = new ArrayList<>(userStore.values());
        int start = Math.min(page * size, users.size());
        int end = Math.min(start + size, users.size());
        List<UserDTO> pagedUsers = users.subList(start, end);
        return new PageImpl<>(pagedUsers, PageRequest.of(page, size), users.size());
    }

    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody UserDTO userDto) {
        userStore.put(userDto.getId(), userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(userDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @Valid @RequestBody UserDTO userDto) {
        if (!userStore.containsKey(id)) {
            throw new UserNotFoundException("Utente con ID " + id + " non trovato.");
        }
        userStore.put(id, userDto);
        return ResponseEntity.ok(userDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (!userStore.containsKey(id)) {
            throw new UserNotFoundException("Utente con ID " + id + " non trovato.");
        }
        userStore.remove(id);
        return ResponseEntity.noContent().build();
    }
}
