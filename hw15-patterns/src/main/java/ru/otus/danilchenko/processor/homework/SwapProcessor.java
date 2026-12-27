package ru.otus.danilchenko.processor.homework;

import ru.otus.danilchenko.model.Message;
import ru.otus.danilchenko.processor.Processor;

import java.util.Objects;

public class SwapProcessor implements Processor {


    @Override
    public Message process(Message message) {
        Message.Builder builder = message.toBuilder();
        builder.field11(message.getField12());
        builder.field12(message.getField11());
        return builder.build();
    }
}
