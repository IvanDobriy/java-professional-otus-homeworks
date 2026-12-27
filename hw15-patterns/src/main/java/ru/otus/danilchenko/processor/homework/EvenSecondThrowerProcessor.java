package ru.otus.danilchenko.processor.homework;

import ru.otus.danilchenko.model.Message;
import ru.otus.danilchenko.processor.Processor;

import java.time.LocalTime;
import java.util.Objects;
import java.util.function.Supplier;

public class EvenSecondThrowerProcessor implements Processor {

    private Supplier<LocalTime> time;

    public EvenSecondThrowerProcessor(Supplier<LocalTime> time) {
        this.time = Objects.requireNonNull(time, "expected time supplier");
    }

    @Override
    public Message process(Message message) {
        final LocalTime currentTime = time.get();
        if (currentTime.getSecond() % 2 == 0) {
            throw new RuntimeException("even seconds time processing must throws this");
        }
        return message;
    }
}
