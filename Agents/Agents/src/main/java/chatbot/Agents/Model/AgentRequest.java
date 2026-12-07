package chatbot.Agents.Model;

import jakarta.validation.constraints.NotBlank;


public class AgentRequest {
     @NotBlank(message = "Research goal cannot be empty")
    private String goal;

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }
    
}
