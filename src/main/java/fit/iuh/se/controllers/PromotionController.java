package fit.iuh.se.controllers;

import fit.iuh.se.services.PromotionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/promotions")
public class PromotionController {

    @Autowired
    private PromotionService service;

    @GetMapping("/active")
    public ResponseEntity<?> getActive() {
        return service.getAll();
    }
}