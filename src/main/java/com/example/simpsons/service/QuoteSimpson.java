package com.example.simpsons.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class QuoteSimpson {
    private final static String api_Url = "https://thesimpsonsapi.com/api/characters/";

    @Autowired
    private RestTemplate restTemplate;



    public String getCharacter(int id) {
        String url = api_Url + id;
        return restTemplate.getForObject(url, String.class);
    }

}


