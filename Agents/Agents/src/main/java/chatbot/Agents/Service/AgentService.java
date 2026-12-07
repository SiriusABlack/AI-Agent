package chatbot.Agents.Service;

import chatbot.Agents.Model.AgentRequest;
import chatbot.Agents.Model.AgentPlan;
import chatbot.Agents.Model.AgentTask;
import chatbot.Agents.Model.AgentResponse;
import chatbot.Agents.Model.ToolResult;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AgentService {

    private final PlannerService plannerService;
    private final ExecutionService executionService;
    private final ReportService reportService;

    public AgentService(
            PlannerService plannerService,
            ExecutionService executionService,
            ReportService reportService) {

        this.plannerService = plannerService;
        this.executionService = executionService;
        this.reportService = reportService;
    }

    public AgentResponse runAgent(AgentRequest request) {

        AgentResponse response = new AgentResponse();

        List<String> logs = new ArrayList<>();

        try {

            String goal = request.getGoal();

            // STEP 1: Generate the plan

            logs.add("Generating research plan...");

            AgentPlan plan =
                    plannerService.createPlan(goal);

            logs.add("Research plan generated successfully.");

            // STEP 2: Execute the plan

            logs.add("Starting task execution...");

            List<ToolResult> results =
                    executionService.executePlan(plan);

            logs.add("Task execution finished.");

            // STEP 3: Generate final report

            logs.add("Generating research report...");

            String report =
                    reportService.generateReport(goal, results);

            logs.add("Research report generated.");

            // STEP 4: Prepare response

            List<String> planDescriptions = new ArrayList<>();

            for (AgentTask task : plan.getTasks()) {
                planDescriptions.add(
                        task.getTaskId() + ". "
                        + task.getDescription()
                        + " [" + task.getStatus() + "]"
                );
            }

            boolean allSuccessful = results.stream()
                    .allMatch(result ->
                            result != null && result.isSuccess());

            response.setGoal(goal);

            response.setStatus(
                    allSuccessful ? "COMPLETED" : "PARTIAL"
            );

            response.setPlan(planDescriptions);
            response.setExecutionLogs(logs);
            response.setReport(report);

            return response;

        } catch (Exception e) {

            logs.add("Agent execution failed: " + e.getMessage());

            response.setGoal(request.getGoal());
            response.setStatus("FAILED");
            response.setPlan(new ArrayList<>());
            response.setExecutionLogs(logs);
            response.setReport("Unable to complete the research task.");

            return response;
        }
    }
}

