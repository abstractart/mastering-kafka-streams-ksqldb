package com.example.chapter3.language;


import com.example.model.EntitySentiment;
import com.example.chapter3.serialization.Tweet;
import com.google.common.base.Splitter;

import java.util.ArrayList;
import java.util.List;

public class DummyClient implements LanguageClient {
  @Override
  public Tweet translate(Tweet tweet, String targetLanguage) {
    tweet.setText("Translated: " + tweet.getText());
    return tweet;
  }

  @Override
  public List<EntitySentiment> getEntitySentiment(Tweet tweet) {
    List<EntitySentiment> results = new ArrayList<>();

    @SuppressWarnings("null")
    Iterable<String> words = Splitter.on(' ').split(tweet.getText().toLowerCase().replace("#", ""));
    
    for (String entity : words) {
      EntitySentiment entitySentiment =
          EntitySentiment.newBuilder()
              .setCreatedAt(tweet.getCreatedAt())
              .setId(tweet.getId())
              .setEntity(entity)
              .setText(tweet.getText())
              .setSalience(randomDouble())
              .setSentimentScore(randomDouble())
              .setSentimentMagnitude(randomDouble())
              .build();

      results.add(entitySentiment);
    }
    return results;
  }

  Double randomDouble() {
    return 100.0 * Math.random() - 50.0;
  }
}
