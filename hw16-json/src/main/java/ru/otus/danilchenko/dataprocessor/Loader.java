package ru.otus.danilchenko.dataprocessor;

import ru.otus.danilchenko.model.Measurement;

import java.util.List;


public interface Loader {

    List<Measurement> load();
}
