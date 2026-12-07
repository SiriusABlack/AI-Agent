package chatbot.Agents.Service;

import chatbot.Agents.Model.AgentPlan;
import chatbot.Agents.Model.AgentTask;
import chatbot.Agents.Model.ToolResult;
import chatbot.Agents.tools.AgentTool;
import chatbot.Agents.Handler.ErrorHandler;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExecutionService {

    private final Map<String, AgentTool> toolRegistry;
    private final ErrorHandler errorHandler;

    public ExecutionService(
            List<AgentTool> tools,
            ErrorHandler errorHandler) {

        this.toolRegistry = new HashMap<>();
        this.errorHandler = errorHandler;

        for (AgentTool tool : tools) {
            toolRegistry.put(tool.getToolName(), tool);
        }
    }

    public List<ToolResult> executePlan(AgentPlan plan) {

        List<ToolResult> results = new java.util.ArrayList<>();

        for (AgentTask task : plan.getTasks()) {

            String toolName = task.getToolName();

            AgentTool tool = toolRegistry.get(toolName);

            if (tool == null) {

                task.setStatus("FAILED");

                results.add(new ToolResult(
                        toolName,
                        false,
                        null,
                        "Tool not found: " + toolName
                ));

                continue;
            }

            ToolResult result = null;
            int attempt = 1;

            while (attempt <= 3) {

                try {
                    result = tool.execute(task.getDescription());
                } catch (Exception e) {
                    result = new ToolResult(
                            toolName,
                            false,
                            null,
                            e.getMessage()
                    );
                }

                if (result != null && result.isSuccess()) {
                    break;
                }

                if (!errorHandler.shouldRetry(result, attempt)) {
                    break;
                }

                attempt++;
            }

            if (result != null && result.isSuccess()) {
                task.setStatus("COMPLETED");
            } else {
                task.setStatus("FAILED");
            }

            results.add(result);
        }

        return results;
    }
}

