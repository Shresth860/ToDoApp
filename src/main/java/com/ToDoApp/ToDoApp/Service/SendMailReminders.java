package com.ToDoApp.ToDoApp.Service;
import java.util.List;
import com.ToDoApp.ToDoApp.Entity.Task;
import com.ToDoApp.ToDoApp.Repository.TaskRepo;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class SendMailReminders {

    @Autowired
    private TaskRepo taskRepo;

    @Autowired
    private JavaMailSender mailSender;

    private void sendEmail(String to , String subject , String body) {
        if (to == null || to.isBlank()) {
            System.out.println("❌ No email address found, skipping reminder.");
            return;
        }

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);

        System.out.println("✅ Reminder sent to: " + to);
    }

    @Scheduled(fixedRate = 60000)  // every 1 min
    public void checkReminder() {
        LocalDateTime now = LocalDateTime.now();

        List<Task> tasks = taskRepo.findAll();
        for (Task task : tasks) {
            if (task.getReminderAt() != null &&
                    task.getReminderAt().isBefore(now) &&
                    !"Completed".equalsIgnoreCase(task.getStatus())) {

                sendEmail(task.getUserEmail(),
                        "Task Reminder: " + task.getTitle(),
                        "Don’t forget to complete: " + task.getTitle());
            }
        }
    }
}
