package com.example.chapter3;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.Topology;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Printed;

public class CryptoTopology {
    public static Topology build() {
        StreamsBuilder builder = new StreamsBuilder();
        KStream<Void,Tweet> stream = builder.stream("tweets",
                Consumed.with(Serdes.Void(), new TweetSerdes()));
        
        KStream<Void,Tweet> filtered = stream.filter(
            (key, tweet) -> {
                var val = tweet.User.Name.compareTo("Mitch") == 0;
                return val;
            }
        );
        filtered.print(Printed.<Void, Tweet>toSysOut().withLabel("tweets-stream"));
        return builder.build();
    }
}