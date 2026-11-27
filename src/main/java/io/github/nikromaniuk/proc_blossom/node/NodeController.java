package io.github.nikromaniuk.proc_blossom.node;

import io.github.nikromaniuk.proc_blossom.node.dto.NodeCreateDto;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/node")
public class NodeController
{
    private final NodeService nodeService;

    public NodeController(NodeService nodeService)
    {
        this.nodeService = nodeService;
    }

    @GetMapping
    public List<NodeResponseDto> getAllNodes()
    {
        return nodeService.getAllNodes();
    }

    @PostMapping("/create")
    public ResponseEntity<String> createNode(@RequestBody NodeCreateDto request)
    {
        nodeService.createNode(request);

        return ResponseEntity.status(HttpStatus.CREATED).body("Node created successfully");
    }
}
