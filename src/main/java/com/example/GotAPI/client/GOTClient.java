package com.example.GotAPI.client;

import com.example.GotAPI.controller.CharacterResponse;
import com.example.GotAPI.controller.ContinentResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;

import java.util.List;

public interface GOTClient {

    @GetExchange("/Characters")
    List<CharacterResponse> listCharacters();

    @GetExchange("/Characters/{id}")
    CharacterResponse listCharacterById(@PathVariable("id") int id);

    @GetExchange("/Continents")
    List<ContinentResponse> listContinents();


}
