package chatbot.Agents.Model;


import java.util.List;

public class AgentPlan {

    private String goal;
    private List<AgentTask> tasks;

    public AgentPlan() {
    }

    public AgentPlan(String goal, List<AgentTask> tasks) {
        this.goal = goal;
        this.tasks = tasks;
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public List<AgentTask> getTasks() {
        return tasks;
    }

    public void setTasks(List<AgentTask> tasks) {
        this.tasks = tasks;
    }
}

