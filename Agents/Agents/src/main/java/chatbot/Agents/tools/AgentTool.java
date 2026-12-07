package chatbot.Agents.tools;


import chatbot.Agents.Model.ToolResult;

public interface AgentTool {

    String getToolName();

    ToolResult execute(String input);
}

