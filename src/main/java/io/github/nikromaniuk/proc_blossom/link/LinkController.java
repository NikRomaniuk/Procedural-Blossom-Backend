package io.github.nikromaniuk.proc_blossom.link;

import io.github.nikromaniuk.proc_blossom.link.dto.LinkCreateDto;
import io.github.nikromaniuk.proc_blossom.link.dto.LinkResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/link")
public class LinkController
{
    private final LinkService service;

    public LinkController(LinkService linkService)
    {
        this.service = linkService;
    }

    @GetMapping
    public List<LinkResponseDto> getAllLinks()
    {
        return service.getAllLinks();
    }

    @PostMapping("/create")
    public ResponseEntity<String> createLink(@Valid @RequestBody LinkCreateDto request)
    {
        service.createLink(request);

        return ResponseEntity.status(HttpStatus.CREATED).body("Link created successfully");
    }
}
