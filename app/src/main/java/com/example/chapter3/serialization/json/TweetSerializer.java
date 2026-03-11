package com.example.chapter3.serialization.json;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.common.serialization.Serializer;

import com.example.chapter3.serialization.Tweet;
import com.google.gson.Gson;

public class TweetSerializer implements Serializer<Tweet> {
    private Gson gson = new Gson();

    @Override
    public byte[] serialize(String topic, Tweet tweet) {
        if (tweet == null)
            return null;
        return gson.toJson(tweet).getBytes(StandardCharsets.UTF_8);
    }
}
