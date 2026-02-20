package com.ankit.de.p.mapReduce;

public class KeyValue {
    String key;
    Integer value;

    public KeyValue(String s, Integer number) {
        this.key = s;
        this.value = number;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }
}
