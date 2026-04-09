package model.dto;

public class TaskDTO {
    private int id;
    private String taskName;
    private String status;

    public TaskDTO(int id, String taskName, String status) {
        this.id = id; this.taskName = taskName; this.status = status;
    }

    public int getId() { return id; }
    public String getTaskName() { return taskName; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return String.format("ID: %-3d | Công việc: %-25s | Trạng thái: %s", id, taskName, status);
    }
}
