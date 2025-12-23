package com.beryl.Consulting.BerylSpringApp.application;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class KimaiClient {

    private static final String BASE_URL = "http://localhost:8001/api";
    private static final String USER = "admin";
    private static final String TOKEN = "ba6fc1a47f103b9df42cd7243";

    public static void main(String[] args) throws Exception {
        OffsetDateTime begin = OffsetDateTime.now().minusHours(2);
        OffsetDateTime end = OffsetDateTime.now();

        String json = """
        {
          "project": 1,
          "activity": 1,
          "begin": "%s",
          "end": "%s",
          "description": "Worked on Kimai integration"
        }
        """.formatted(
                begin.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME),
                end.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/timesheets"))
                .header("Content-Type", "application/json")
                .header("X-AUTH-USER", USER)
                .header("X-AUTH-TOKEN", TOKEN)
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Status: " + response.statusCode());
        System.out.println(response.body());
    }
}
