package ru.otus.handler;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mockito;
import ru.otus.danilchenko.model.Message;
import ru.otus.danilchenko.processor.Processor;
import ru.otus.danilchenko.processor.homework.EvenSecondThrowerProcessor;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class EvenSecondThrowerProcessorTests {

    List<Integer> evenSeconds;
    List<Integer> oddSeconds;


    @BeforeAll
    void beforeAll() {
        evenSeconds = new ArrayList<>();
        oddSeconds = new ArrayList<>();

        for (int i = 0; i < 60; i++) {
            if (i % 2 == 0) {
                evenSeconds.add(i);
            } else {
                oddSeconds.add(i);
            }
        }
    }


    @Test
    void checkEvenThrowing() {
        AtomicInteger position = new AtomicInteger(0);
        final Processor processor = new EvenSecondThrowerProcessor(() -> {
            int sec = evenSeconds.get(position.getAndIncrement());
            return LocalTime.of(0, 0, sec);
        });
        Message message = Mockito.mock(Message.class);
        for (int i = 0; i < evenSeconds.size(); i++) {
            Assertions.assertThrows(RuntimeException.class, () -> processor.process(message));
        }
    }

    @Test
    void checkOdd() {
        AtomicInteger position = new AtomicInteger(0);
        final Processor processor = new EvenSecondThrowerProcessor(() -> {
            int sec = oddSeconds.get(position.getAndIncrement());
            return LocalTime.of(0, 0, sec);
        });
        Message message = Mockito.mock(Message.class);
        for (int i = 0; i < oddSeconds.size(); i++) {
            Assertions.assertDoesNotThrow(() -> processor.process(message));
        }
    }

}
