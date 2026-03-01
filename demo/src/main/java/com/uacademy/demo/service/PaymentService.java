package com.uacademy.demo.service;

import com.uacademy.demo.entity.Payment;
import com.uacademy.demo.entity.Playlist;
import com.uacademy.demo.entity.User;
import com.uacademy.demo.repository.PaymentRepository;
import com.uacademy.demo.repository.PlaylistRepository;
import com.uacademy.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PlaylistRepository playlistRepository;

    @Autowired
    private UserRepository userRepository;

    public Payment purchasePlaylist(Long playlistId, Long userId) {
        Optional<Playlist> playlistOptional = playlistRepository.findById(playlistId);
        if (playlistOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Playlist not found");
        }

        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        Playlist playlist = playlistOptional.get();
        User user = userOptional.get();

        // Check if already purchased
        if (paymentRepository.existsByUserIdAndPlaylistId(userId, playlistId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Playlist already purchased");
        }

        // Check balance
        if (user.getBalance() < playlist.getPrice()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient balance");
        }

        // Deduct from balance
        user.setBalance(user.getBalance() - playlist.getPrice());
        userRepository.save(user);

        // Create payment record
        Payment payment = new Payment(playlist.getPrice(), user, playlist);
        
        // Increment student count for teacher
        User teacher = playlist.getTeacher();
        teacher.setStudentCount(teacher.getStudentCount() + 1);
        userRepository.save(teacher);

        return paymentRepository.save(payment);
    }

    public List<Payment> getPaymentHistory(Long userId) {
        return paymentRepository.findByUserId(userId);
    }
}
