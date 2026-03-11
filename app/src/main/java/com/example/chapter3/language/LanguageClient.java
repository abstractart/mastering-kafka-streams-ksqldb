package com.example.chapter3.language;

import java.util.List;

import com.example.model.EntitySentiment;
import com.example.chapter3.serialization.Tweet;

public interface LanguageClient {
  public Tweet translate(Tweet tweet, String targetLanguage);

  public List<EntitySentiment> getEntitySentiment(Tweet tweet);
}
