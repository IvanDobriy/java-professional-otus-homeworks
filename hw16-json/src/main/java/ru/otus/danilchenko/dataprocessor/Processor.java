package ru.otus.danilchenko.dataprocessor;

import ru.otus.danilchenko.model.Measurement;

import java.util.List;
import java.util.Map;

public interface Processor {

    Map<String, Double> process(List<Measurement> data);
}
