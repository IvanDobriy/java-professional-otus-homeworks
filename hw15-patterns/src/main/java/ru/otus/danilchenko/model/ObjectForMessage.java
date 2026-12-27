package ru.otus.danilchenko.model;

import java.util.ArrayList;
import java.util.List;

public class ObjectForMessage {
    private List<String> data;

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }

    public ObjectForMessage copy() {
        final ObjectForMessage result = new ObjectForMessage();
        final List<String> newData = new ArrayList<>(data.size());
        newData.addAll(data);
        result.setData(newData);
        return result;
    }
}
