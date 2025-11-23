package com.example.GotAPI.controller;

import com.example.GotAPI.client.GOTClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1")
public class GOTController {

    private GOTClient gotClient;

    public GOTController(GOTClient gotClient) {
        this.gotClient = gotClient;
    }

    @GetMapping("/Characters")
    public ResponseEntity<List<CharacterResponse>> listCharacters(){
        List<CharacterResponse> characters = gotClient.listCharacters();
        return ResponseEntity.ok(characters);
    }

    @GetMapping("/Characters/{id}")
    public ResponseEntity<CharacterResponse> listCharacterById(@PathVariable("id") int id){
        CharacterResponse characterById = gotClient.listCharacterById(id);
        return ResponseEntity.ok(characterById);
    }


    @GetMapping("/Continents")
    public ResponseEntity<List<ContinentResponse>> listContinents(){
        List<ContinentResponse> continents = gotClient.listContinents();
        return ResponseEntity.ok(continents);
    }
}
