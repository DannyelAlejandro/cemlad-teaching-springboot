package ec.edu.cemlad.learning.controllers;

import ec.edu.cemlad.learning.dto.HomeDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping
    public ResponseEntity<HomeDto> index() {
        HomeDto homeDto = new HomeDto("Spring Boot API - CEMLAD: Desarrollo de Software Empresarial");
        return ResponseEntity.ok(homeDto);
    }
}
