package com.example.chapter3.serialization.json;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.common.serialization.Deserializer;

import com.example.chapter3.serialization.Tweet;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class TweetDeserializer implements Deserializer<Tweet> {
    private Gson gson = new GsonBuilder()
            .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
            .create();

    @Override
    public Tweet deserialize(String topic, byte[] bytes) {
        if (bytes == null)
            return null;
        @SuppressWarnings("null")
        Tweet tweet = gson.fromJson(
                new String(bytes, StandardCharsets.UTF_8), Tweet.class);
        
        return tweet;
    }

}
