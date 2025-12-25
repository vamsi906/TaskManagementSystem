package com.smarttasker.service;

import com.smarttasker.model.Task;
import com.smarttasker.repository.TaskRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReminderService {

    private final TaskRepository taskRepo;
    private final JavaMailSender mailSender;

    public ReminderService(TaskRepository taskRepo, JavaMailSender mailSender) {
        this.taskRepo = taskRepo;
        this.mailSender = mailSender;
    }

    @Scheduled(fixedRate = 300000) // every 5 minutes
    public void sendReminders() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime inOneHour = now.plusHours(1);

        List<Task> dueSoon = taskRepo.findByDueDateBetween(now, inOneHour);

        for (Task task : dueSoon) {
            if (!task.isCompleted()) {
                sendEmail(task.getUserEmail(), task.getTitle(), task.getDueDate());
            }
        }
    }

    private void sendEmail(String to, String taskTitle, LocalDateTime dueDate) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Task Reminder: " + taskTitle);
        message.setText("Reminder: Your task \"" + taskTitle + "\" is due at " + dueDate + ".");

        mailSender.send(message);
    }
}
