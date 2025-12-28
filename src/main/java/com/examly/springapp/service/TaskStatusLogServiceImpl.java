package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {
    
    @Autowired
    private TaskStatusLogRepository taskStatusLogRepository;
    
    @Override
    public TaskStatusLog addStatusLog(TaskStatusLog statusLog) {
        return taskStatusLogRepository.save(statusLog);
    }
    
    @Override
    public List<TaskStatusLog> getAllStatusLogs() {
        return taskStatusLogRepository.findAll();
    }
    
    @Override
    public TaskStatusLog getStatusLogById(Long id) {
        Optional<TaskStatusLog> log = taskStatusLogRepository.findById(id);
        return log.orElse(null);
    }
    
    @Override
    public List<TaskStatusLog> getLogsByTask(Long taskId) {
        return taskStatusLogRepository.findByTaskId(taskId);
    }
    
    @Override
    public List<TaskStatusLog> getLogsByOldStatus(String oldStatus) {
        return taskStatusLogRepository.findByOldStatus(oldStatus);
    }
}
