package com.trevorism.gcloud.error

import io.micronaut.http.HttpRequest
import io.micronaut.http.HttpResponse
import io.micronaut.http.HttpStatus
import io.micronaut.http.annotation.Produces
import io.micronaut.http.server.exceptions.ExceptionHandler
import jakarta.inject.Singleton

@Produces
@Singleton
class ThresholdCreationExceptionHandler implements ExceptionHandler<ThresholdCreationException, HttpResponse> {

    @Override
    HttpResponse handle(HttpRequest request, ThresholdCreationException exception) {
        return HttpResponse.status(HttpStatus.BAD_REQUEST).body([status: 400, message: exception.message])
    }
}
