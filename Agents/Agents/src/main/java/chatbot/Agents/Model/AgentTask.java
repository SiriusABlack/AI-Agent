package chatbot.Agents.Model;


public class AgentTask {

    private int taskId;
    private String description;
    private String toolName;
    private String status;

    public AgentTask() {
    }

    public AgentTask(int taskId, String description,
                     String toolName, String status) {
        this.taskId = taskId;
        this.description = description;
        this.toolName = toolName;
        this.status = status;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getToolName() {
        return toolName;
    }

    public void setToolName(String toolName) {
        this.toolName = toolName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

