package ru.otus.danilchenko.listener.homework;

import java.util.Optional;
import ru.otus.danilchenko.listener.Listener;
import ru.otus.danilchenko.model.Message;

public class HistoryListener implements Listener, HistoryReader {

    @Override
    public void onUpdated(Message msg) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Optional<Message> findMessageById(long id) {
        throw new UnsupportedOperationException();
    }
}
