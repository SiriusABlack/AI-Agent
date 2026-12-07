package chatbot.Agents.Service;

import chatbot.Agents.Model.AgentPlan;
import chatbot.Agents.Model.AgentTask;

import tools.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlannerService {

    private final LLMService llmService;
    private final ObjectMapper objectMapper;

    public PlannerService(LLMService llmService,
                          ObjectMapper objectMapper) {
        this.llmService = llmService;
        this.objectMapper = objectMapper;
    }

    public AgentPlan createPlan(String goal) {

        String prompt = """
                You are an autonomous research planning agent.

                Break the following research goal into
                small, executable tasks.

                Research Goal: %s

                Available tools:
                1. web_search
                2. calculator

                Return ONLY valid JSON in this format:

                {
                  "goal": "research goal",
                  "tasks": [
                    {
                      "taskId": 1,
                      "description": "task description",
                      "toolName": "web_search",
                      "status": "PENDING"
                    }
                  ]
                }

                Rules:
                - Generate 3 to 6 meaningful tasks.
                - Use web_search for information gathering.
                - Use calculator only when calculations are needed.
                - Do not use calculator for tasks that do not
                  require mathematical operations.
                - Every task must have a valid tool name.
                - Do not include Markdown code fences.
                """.formatted(goal);

        try {

            String response =
                    llmService.generateResponse(prompt);

            AgentPlan plan =
                    objectMapper.readValue(response, AgentPlan.class);

            if (plan.getTasks() == null || plan.getTasks().isEmpty()) {
                throw new IllegalStateException(
                        "Planner generated an empty task list."
                );
            }

            return plan;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to generate research plan: "
                            + e.getMessage(), e
            );
        }
    }
}

