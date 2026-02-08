package com.example.practice_movie_description_Thu_N.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.apache.http.HttpException;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class GeminiService {

    private final Client client = new Client();

    public String generateMovieDescription(String title) throws HttpException, IOException {

//        Client client = Client.builder().apiKey(geminiApiKey).build();
        GenerateContentResponse response = client.models.generateContent(
//                "gemini-2.0-flash-001",
                "gemini-2.5-flash-lite",
                "Generate a short movie description of the movie " + title + ". Ensure the description is no more than 255 characters.",
                null
        );
        return response.text();
    }
}
