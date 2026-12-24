package com.trevorism.gcloud.service

import com.trevorism.data.PingingDatastoreRepository
import com.trevorism.data.Repository
import com.trevorism.data.exception.DataOperationException
import com.trevorism.data.model.filtering.FilterBuilder
import com.trevorism.data.model.filtering.FilterConstants
import com.trevorism.data.model.filtering.SimpleFilter
import com.trevorism.gcloud.model.MetricThreshold
import com.trevorism.http.util.InvalidRequestException
import com.trevorism.https.SecureHttpClient

@jakarta.inject.Singleton
class DefaultThresholdService implements ThresholdService{

    private static final int NOT_FOUND = 404

    private Repository<MetricThreshold> repository

    DefaultThresholdService(SecureHttpClient secureHttpClient){
        repository = new PingingDatastoreRepository<>(MetricThreshold, secureHttpClient)
    }

    @Override
    MetricThreshold create(MetricThreshold metricThreshold) {
        metricThreshold = ThresholdValidator.validate(metricThreshold)
        repository.create(metricThreshold)
    }

    @Override
    MetricThreshold getById(String id) {
        try {
            return repository.get(id)
        } catch (DataOperationException e) {
            if (isNotFound(e)) {
                return null
            }
            throw e
        }
    }

    private static boolean isNotFound(DataOperationException e) {
        Throwable cause = e.cause
        return cause instanceof InvalidRequestException && cause.statusCode == NOT_FOUND
    }

    @Override
    List<MetricThreshold> getByName(String name) {
        repository.filter(new FilterBuilder().addFilter(new SimpleFilter("name", FilterConstants.OPERATOR_EQUAL, name)).build())
    }

    @Override
    List<MetricThreshold> list() {
        repository.list()
    }

    @Override
    MetricThreshold update(String id, MetricThreshold metricThreshold) {
        repository.update(id, metricThreshold)
    }

    @Override
    MetricThreshold delete(String id) {
        repository.delete(id)
    }

    @Override
    List<MetricThreshold> evaluateThreshold(String name, Double metricValue) {
        def namedThresholds = getByName(name)
        def result = []
        namedThresholds?.each {
            if(thresholdTriggered(metricValue, it.operator, it.value)){
                result << it
            }
        }
        return result
    }

    private static boolean thresholdTriggered(double metricValue, String operator, double thresholdValue) {
        if(operator == "=" || operator == "=="){
            return metricValue == thresholdValue
        }

        if(operator == "<="){
            return metricValue <= thresholdValue
        }

        if(operator == "<"){
            return metricValue < thresholdValue
        }

        if(operator == ">="){
            return metricValue >= thresholdValue
        }

        if(operator == ">"){
            return metricValue > thresholdValue
        }

        if(operator == "!=" || operator == "<>"){
            return metricValue != thresholdValue
        }

        false
    }
}
