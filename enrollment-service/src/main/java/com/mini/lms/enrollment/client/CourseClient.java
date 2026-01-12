package com.mini.lms.enrollment.client;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Component
public class CourseClient {

    private final RestClient restClient;

    public CourseClient(RestClient courseRestClient) {
        this.restClient = courseRestClient;
    }

    public boolean courseExists(Long courseId) {
        try {
            restClient.get()
                    .uri("/courses/{id}", courseId)
                    .retrieve()
                    .toBodilessEntity();
            return true;
        } catch (RestClientResponseException ex) {
            if (ex.getStatusCode() == HttpStatus.NOT_FOUND) return false;
            throw ex; // propagate 5xx/other errors
        }
    }
}
