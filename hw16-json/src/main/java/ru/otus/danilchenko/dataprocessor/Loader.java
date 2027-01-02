package ru.otus.danilchenko.dataprocessor;

import java.util.List;
import ru.otus.model.Measurement;

public interface Loader {

    List<Measurement> load();
}
