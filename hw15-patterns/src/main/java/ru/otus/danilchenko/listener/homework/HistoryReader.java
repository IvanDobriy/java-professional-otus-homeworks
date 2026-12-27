package ru.otus.danilchenko.listener.homework;

import java.util.Optional;
import ru.otus.danilchenko.model.Message;

public interface HistoryReader {

    Optional<Message> findMessageById(long id);
}
