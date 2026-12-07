package chatbot.Agents.Model;


public class ToolResult {

    private String toolName;
    private boolean success;
    private String output;
    private String errorMessage;

    public ToolResult() {
    }

    public ToolResult(String toolName, boolean success,
                      String output, String errorMessage) {
        this.toolName = toolName;
        this.success = success;
        this.output = output;
        this.errorMessage = errorMessage;
    }

    public String getToolName() {
        return toolName;
    }

    public void setToolName(String toolName) {
        this.toolName = toolName;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getOutput() {
        return output;
    }

    public void setOutput(String output) {
        this.output = output;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}

