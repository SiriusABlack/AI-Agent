package chatbot.Agents.Model;

import java.util.List;

public class AgentResponse {
    private String goal;
    private String status;
    private List<String> plan;
    private List<String> executionLogs;
    private String report;

    public AgentResponse() {
    }

    public AgentResponse(String goal, String status,
                         List<String> plan,
                         List<String> executionLogs,
                         String report) {
        this.goal = goal;
        this.status = status;
        this.plan = plan;
        this.executionLogs = executionLogs;
        this.report = report;
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<String> getPlan() {
        return plan;
    }

    public void setPlan(List<String> plan) {
        this.plan = plan;
    }

    public List<String> getExecutionLogs() {
        return executionLogs;
    }

    public void setExecutionLogs(List<String> executionLogs) {
        this.executionLogs = executionLogs;
    }

    public String getReport() {
        return report;
    }

    public void setReport(String report) {
        this.report = report;
    }
}

    

