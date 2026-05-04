package com.starter.solana.service.dbot.task;

import com.starter.solana.service.dbot.task.dto.TaskResponse;
import com.starter.solana.service.dbot.task.dto.Task;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {
    private final RestTemplate restTemplate;
    private static final int PAGE_SIZE = 20;

    @Value("${dbotx.apiKey}")
    private String API_KEY;

    public TaskService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public TaskResponse getAllTasks() {
        List<Task> allTasks = new ArrayList<>();
        int currentPage = 0;
        TaskResponse lastTaskResponse;

        do {
            String url = String.format("https://api-bot-v1.dbotx.com/automation/follow_orders?page=%d&size=%d&chain=solana",
                    currentPage, PAGE_SIZE);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("X-API-KEY", API_KEY);

            HttpEntity<?> requestEntity = new HttpEntity<>(headers);

            ResponseEntity<TaskResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    requestEntity,
                    TaskResponse.class
            );

            if (response.getStatusCode() != HttpStatus.OK) {
                throw new RuntimeException("Failed to fetch tasks. Status code: " + response.getStatusCode());
            }

            lastTaskResponse = response.getBody();
            if (lastTaskResponse != null && lastTaskResponse.getRes() != null && !lastTaskResponse.getRes().isEmpty()) {
                allTasks.addAll(lastTaskResponse.getRes());
                currentPage++;
            }

        } while (lastTaskResponse != null && lastTaskResponse.getRes() != null && lastTaskResponse.getRes().size() == PAGE_SIZE);

        TaskResponse finalTaskResponse = new TaskResponse();
        finalTaskResponse.setErr(false);
        finalTaskResponse.setRes(allTasks);
        finalTaskResponse.setDocs(lastTaskResponse != null ? lastTaskResponse.getDocs() : null);

        return finalTaskResponse;
    }
}