package chatbot.Agents.Controller;

import chatbot.Agents.Model.AgentRequest;
import chatbot.Agents.Model.AgentResponse;
import chatbot.Agents.Service.AgentService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agent")
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/run")
    public ResponseEntity<AgentResponse> runAgent(
            @Valid @RequestBody AgentRequest request) {

        AgentResponse response =
                agentService.runAgent(request);

        return ResponseEntity.ok(response);
    }
}

