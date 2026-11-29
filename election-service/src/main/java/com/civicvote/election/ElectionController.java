package com.civicvote.election;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/elections")
public class ElectionController {
 private final ElectionRepository repo; public ElectionController(ElectionRepository repo){this.repo=repo;}
 @PostMapping public Election create(@RequestBody Election e){return repo.save(e);}
 @GetMapping public List<Election> all(){return repo.findAll();}
 @GetMapping("/{id}") public Election get(@PathVariable Long id){return repo.findById(id).orElseThrow();}
}