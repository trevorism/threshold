package com.trevorism.gcloud.error

import io.micronaut.http.HttpResponse
import io.micronaut.http.HttpStatus
import org.junit.jupiter.api.Test

class ThresholdCreationExceptionHandlerTest {

    @Test
    void testAnInvalidThresholdIsABadRequest() {
        HttpResponse response = new ThresholdCreationExceptionHandler().handle(null, new ThresholdCreationException("name must exist"))

        assert response.status == HttpStatus.BAD_REQUEST
        assert response.body() == [status: 400, message: "name must exist"]
    }
}
