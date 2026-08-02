package com.tamilvanancts.insurance.controller;

import com.tamilvanancts.insurance.model.Agent;
import com.tamilvanancts.insurance.repository.AgentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/agents")
public class AgentController {

    private final AgentRepository agentRepository;

    public AgentController(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    // Create a new agent (POST)
    // Example Postman: POST /api/agents with JSON {"name":"Alice","email":"a@example.com","phone":"123"}
    @PostMapping
    public Agent createAgent(@RequestBody Agent agent) {
        // Save and return the created agent
        return agentRepository.save(agent);
    }

    // Get all agents (GET)
    // Example Postman: GET /api/agents
    @GetMapping
    public List<Agent> getAllAgents() {
        // Return list of all agents
        return agentRepository.findAll();
    }

    // Get an agent by ID (GET)
    // Example Postman: GET /api/agents/1
    @GetMapping("/{id}")
    public ResponseEntity<Agent> getAgentById(@PathVariable Long id) {
        Optional<Agent> opt = agentRepository.findById(id);
        // If found return 200 with body, else return 404
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update an existing agent (PUT)
    // Example Postman: PUT /api/agents/1 with JSON payload
    @PutMapping("/{id}")
    public ResponseEntity<Agent> updateAgent(@PathVariable Long id, @RequestBody Agent agent) {
        return agentRepository.findById(id).map(existing -> {
            // Update fields (no relations involved)
            existing.setName(agent.getName());
            existing.setEmail(agent.getEmail());
            existing.setPhone(agent.getPhone());
            Agent saved = agentRepository.save(existing);
            return ResponseEntity.ok(saved);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete an agent by ID (DELETE)
    // Example Postman: DELETE /api/agents/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgent(@PathVariable Long id) {
        return agentRepository.findById(id).map(existing -> {
            agentRepository.deleteById(id);
            return ResponseEntity.noContent().<Void>build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
