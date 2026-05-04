package com.starter.solana.service.dbot.task;

import com.starter.solana.service.dbot.task.dto.TaskResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class NotionTaskDetailsGetServiceTest {

    @Autowired
    TaskService taskService;

    @Test
    void getAllTasks() {
        TaskResponse allTasks = taskService.getAllTasks();
        System.out.println("eli");


    }
}