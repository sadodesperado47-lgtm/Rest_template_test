package org.example.rest_temp;

import org.example.rest_temp.model.User;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

public class Main {

    private static final String BASE_URL = "http://94.198.50.185:7081/api/users";

    public static void main(String[] args) {

        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<User[]> getResponse = restTemplate.exchange(
                BASE_URL, HttpMethod.GET,null, User[].class
        );
        List<User> users = Arrays.asList(getResponse.getBody());

        String cookie = getResponse.getHeaders().getFirst("set-cookie");
        String sessionId = cookie.split(";")[0];

        HttpHeaders headers = new HttpHeaders();
        headers.set("Cookie", sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);

        User newUser = new User(3L, "James", "Brown", (byte)20);

        HttpEntity<User> postRequest = new HttpEntity<>(newUser, headers);

        ResponseEntity<String> postResponse = restTemplate.exchange(
            BASE_URL, HttpMethod.POST, postRequest, String.class
        );
        String firstPart = postResponse.getBody();

        User updateUser = new User(3L, "Tomas", "Shelby", (byte) 20);

        HttpEntity<User> putRequest = new HttpEntity<>(updateUser, headers);

        ResponseEntity<String> putResponse = restTemplate.exchange(
                BASE_URL, HttpMethod.PUT, putRequest, String.class
        );
        String secondPart = putResponse.getBody();

        HttpEntity<Void> deleteRequest = new HttpEntity<>(headers);

        ResponseEntity<String> deleteResponse = restTemplate.exchange(
                BASE_URL, HttpMethod.DELETE, deleteRequest, String.class
        );
        String thirdPart = deleteResponse.getBody();

        String finalCode = firstPart+secondPart+thirdPart;
    }
}
