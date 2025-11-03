package com.example.simpsons.controller;


import com.example.simpsons.service.QuoteSimpson;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/simpson")
public class ControllerSimpson {
    private QuoteSimpson quoteSimpson;

    public ControllerSimpson(QuoteSimpson quoteSimpson) {
        this.quoteSimpson = quoteSimpson;
    }

    @GetMapping("/character/{id}")
        public String getCharacterSimpson (@PathVariable ("id") int id) {
            return quoteSimpson.getCharacter(id);
        }
    }


   /* @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("API is running!");
    }

    */

