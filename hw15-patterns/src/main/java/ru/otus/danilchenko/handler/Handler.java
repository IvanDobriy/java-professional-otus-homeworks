package ru.otus.danilchenko.handler;

import ru.otus.danilchenko.listener.Listener;
import ru.otus.danilchenko.model.Message;

public interface Handler {
    Message handle(Message msg);

    void addListener(Listener listener);

    void removeListener(Listener listener);
}
