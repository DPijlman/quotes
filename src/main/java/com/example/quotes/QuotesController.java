package com.example.quotes;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
public class QuotesController {

    private final List<String> quotes = Arrays.asList(
        "Als ik zou willen dat je het begreep, zou ik het beter hebben uitgelegd.",
        "Elk nadeel heb z'n voordeel.",
        "Als je niet ken winnen, moet je zorgen dat je niet verliest.",
        "Voetballen is heel simpel, maar het moeilijkste wat er is, is simpel voetballen.",
        "Ik geloof niet. In Spanje slaan alle 22 spelers een kruisje voordat ze het veld opkomen, als het werkt, zal het dus altijd een gelijkspel worden.",
        "Vaak moet er iets gebeuren voordat er iets gebeurt.",
        "Je kunt beter ten onder gaan met je eigen visie dan met de visie van een ander.",
        "Er is maar één moment dat je op tijd kunt komen. Ben je er niet, dan ben je óf te vroeg, óf te laat.",
        "Als je op balbezit speelt, hoef je niet te verdedigen, want er is maar één bal.",
        "Ik ben overal tegen. Tot ik een besluit neem, dan ben ik ervoor. Lijkt me logisch."
    );

    private final Random random = new Random();

    @GetMapping("/quote")
    public Map<String, String> getQuote() {
        String quote = quotes.get(random.nextInt(quotes.size()));

        LocalDateTime now = LocalDateTime.now();
        String formattedDateTime = now.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        Map<String, String> response = new HashMap<>();
        response.put("quote", quote);
        response.put("datetime", formattedDateTime);

        return response;
    }
}