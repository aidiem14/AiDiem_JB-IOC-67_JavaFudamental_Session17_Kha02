package business;

import dao.ITaskDAO;
import dao.TaskDAOImpl;
import model.dto.TaskDTO;
import model.entity.TaskEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TaskBusiness {
    private ITaskDAO taskDAO = new TaskDAOImpl();

    public void addTask(TaskDTO dto) {
        // Chuyển DTO thành Entity
        TaskEntity entity = new TaskEntity(0, dto.getTaskName(), dto.getStatus());
        taskDAO.addTask(entity);
    }

    public List<TaskDTO> getAllTasks() {
        List<TaskEntity> entities = taskDAO.getAllTasks();
        List<TaskDTO> dtos = new ArrayList<>();
        // Chuyển Entity thành DTO
        for (TaskEntity e : entities) {
            dtos.add(new TaskDTO(e.getId(), e.getTaskName(), e.getStatus()));
        }
        return dtos;
    }

    public void updateTaskStatus(int id, String status) {
        taskDAO.updateTaskStatus(id, status);
    }

    public void deleteTask(int id) {
        taskDAO.deleteTask(id);
    }

    public List<TaskDTO> searchTask(String keyword) {
        List<TaskEntity> entities = taskDAO.searchTaskByName(keyword);
        List<TaskDTO> dtos = new ArrayList<>();
        for (TaskEntity e : entities) {
            dtos.add(new TaskDTO(e.getId(), e.getTaskName(), e.getStatus()));
        }
        return dtos;
    }

    public Map<String, Long> getStatistics() {
        return taskDAO.getTaskStatistics();
    }
}
