package com.example.chapter3;

import com.example.chapter3.serialization.json.TweetSerdes;
import com.example.chapter3.serialization.Tweet;
import com.example.model.EntitySentiment;

import io.confluent.kafka.streams.serdes.avro.SpecificAvroSerde;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.Topology;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;

public class CryptoTopology {
    public static Topology build(SpecificAvroSerde<EntitySentiment> entitySentimentSerde) {
        StreamsBuilder builder = new StreamsBuilder();
        KStream<Void,Tweet> stream = builder.stream("tweets",
                Consumed.with(Serdes.Void(), new TweetSerdes()));
        
        KStream<Void,Tweet> filtered = stream.filter(
            (key, tweet) -> {
                return true;
            }
        );
        return builder.build();
    }
}