package com.example.backend.service;

import com.example.backend.model.ChatRequest;
import com.example.backend.model.ChatResponse;
import com.example.backend.model.Skill;
import com.example.backend.model.TimeLog;
import com.example.backend.util.TimeDurationUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final TimeTrackingService timeTrackingService;
    private final SkillService skillService;

    public ChatService(TimeTrackingService timeTrackingService, SkillService skillService) {
        this.timeTrackingService = timeTrackingService;
        this.skillService = skillService;
    }

    public ChatResponse processMessage(ChatRequest request) {
        if (request.getMessage() == null || request.getMessage().isBlank()) {
            return new ChatResponse("I didn't catch that. Try asking about your 'hours' or 'skills'.");
        }

        String msg = request.getMessage().toLowerCase();
        Long empId = request.getEmployeeId();

        if (empId == null) {
            return new ChatResponse("Please log in to use the chatbot.");
        }

        if (msg.contains("hours") || msg.contains("time")) {
            return handleHoursQuery(empId);
        } else if (msg.contains("skill") || msg.contains("skills")) {
            return handleSkillsQuery(empId);
        } else if (msg.contains("hello") || msg.contains("hi")) {
            return new ChatResponse("Hello! I am your assistant. You can ask me about your logged 'hours' today or your current 'skills'.");
        }

        return new ChatResponse("I am a simple bot. I can help you with your 'hours' and 'skills'. Try asking 'What are my hours today?'");
    }

    private ChatResponse handleHoursQuery(Long empId) {
        try {
            List<TimeLog> logs = timeTrackingService.getLogs(empId);
            long totalSecondsToday = 0;
            LocalDate today = LocalDate.now();

            for (TimeLog log : logs) {
                if (log.getLoginTime() != null && log.getLoginTime().toLocalDate().isEqual(today)) {
                    if (log.getTotalDuration() != null && !log.getTotalDuration().equals("00:00:00")) {
                        String[] parts = log.getTotalDuration().split(":");
                        if (parts.length == 3) {
                            totalSecondsToday += Long.parseLong(parts[0]) * 3600;
                            totalSecondsToday += Long.parseLong(parts[1]) * 60;
                            totalSecondsToday += Long.parseLong(parts[2]);
                        }
                    }
                }
            }

            if (totalSecondsToday == 0) {
                return new ChatResponse("You haven't logged any completed hours today yet.");
            }

            long hours = totalSecondsToday / 3600;
            long minutes = (totalSecondsToday % 3600) / 60;
            
            return new ChatResponse(String.format("You have worked %dh %dm today.", hours, minutes));
        } catch (Exception e) {
            return new ChatResponse("Sorry, I couldn't fetch your hours right now.");
        }
    }

    private ChatResponse handleSkillsQuery(Long empId) {
        try {
            List<Skill> skills = skillService.getSkills(empId);
            if (skills == null || skills.isEmpty()) {
                return new ChatResponse("You haven't added any skills yet. Go to the Skills page to add some!");
            }

            String skillsList = skills.stream()
                    .map(s -> s.getSkillName() + " (" + s.getLevel() + ")")
                    .collect(Collectors.joining(", "));

            return new ChatResponse("Here are your current skills: " + skillsList + ".");
        } catch (Exception e) {
            return new ChatResponse("Sorry, I couldn't fetch your skills right now.");
        }
    }
}
