package ru.otus.danilchenko.dataprocessor;

import ru.otus.danilchenko.model.Measurement;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class ProcessorAggregator implements Processor {

    @Override
    public Map<String, Double> process(List<Measurement> data) {
        // группирует выходящий список по name, при этом суммирует поля value
        Map<String, Double> result = new LinkedHashMap<>();
        Double value;
        for (Measurement measurement : data) {
            value = result.get(measurement.name());
            if (value == null) {
                result.put(measurement.name(), measurement.value());
            } else {
                result.put(measurement.name(), measurement.value() + value);
            }
        }
        return result;
    }
}
