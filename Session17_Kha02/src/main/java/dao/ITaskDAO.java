package dao;

import model.entity.TaskEntity;
import java.util.List;
import java.util.Map;

public interface ITaskDAO {
    void addTask(TaskEntity task);
    List<TaskEntity> getAllTasks();
    void updateTaskStatus(int id, String status);
    void deleteTask(int id);
    List<TaskEntity> searchTaskByName(String taskName);
    Map<String, Long> getTaskStatistics();
}
