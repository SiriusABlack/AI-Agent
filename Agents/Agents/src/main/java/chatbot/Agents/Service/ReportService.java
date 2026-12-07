package chatbot.Agents.Service;

import chatbot.Agents.Model.ToolResult;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    private final LLMService llmService;

    public ReportService(LLMService llmService) {
        this.llmService = llmService;
    }

    public String generateReport(
            String goal,
            List<ToolResult> results) {

        StringBuilder findings = new StringBuilder();

        for (ToolResult result : results) {

            findings.append("\nTool: ")
                    .append(result.getToolName());

            findings.append("\nSuccess: ")
                    .append(result.isSuccess());

            if (result.isSuccess()) {
                findings.append("\nOutput: ")
                        .append(result.getOutput());
            } else {
                findings.append("\nError: ")
                        .append(result.getErrorMessage());
            }

            findings.append("\n-------------------\n");
        }

        String prompt = """
                You are a research report generator.

                User's research goal:
                %s

                Results collected by the research agent:
                %s

                Generate a structured research report containing:

                1. Research objective
                2. Key findings
                3. Comparison or analysis
                4. Conclusion
                5. Limitations

                Important:
                - Use only the information provided.
                - Do not invent facts or sources.
                - Clearly mention missing or failed results.
                - Use Markdown formatting.
                """.formatted(goal, findings);

        return llmService.generateResponse(prompt);
    }
}

