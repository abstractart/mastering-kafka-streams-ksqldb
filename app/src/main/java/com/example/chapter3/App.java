package com.example.chapter3;

import java.util.Map;
import java.util.Properties;
import java.util.UUID;

import com.example.chapter3.serialization.json.TweetSerdes;
import com.example.model.EntitySentiment;

import io.confluent.kafka.serializers.AbstractKafkaSchemaSerDeConfig;
import io.confluent.kafka.streams.serdes.avro.SpecificAvroSerde;
import org.apache.kafka.streams.KafkaStreams;
import org.apache.kafka.streams.StreamsConfig;
import org.apache.kafka.streams.Topology;

class App {
    static final String SCHEMA_REGISTRY_URL = "http://localhost:8081";

    public static void main(String[] args) {
        SpecificAvroSerde<EntitySentiment> entitySentimentSerde = new SpecificAvroSerde<>();
        entitySentimentSerde.configure(
            Map.of(AbstractKafkaSchemaSerDeConfig.SCHEMA_REGISTRY_URL_CONFIG, SCHEMA_REGISTRY_URL),
            false
        );

        Topology topology = CryptoTopology.build(entitySentimentSerde);
        Properties config = new Properties();
        config.put(StreamsConfig.APPLICATION_ID_CONFIG, UUID.randomUUID().toString());
        config.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        config.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, TweetSerdes.class);
        config.put(AbstractKafkaSchemaSerDeConfig.SCHEMA_REGISTRY_URL_CONFIG, SCHEMA_REGISTRY_URL);

        KafkaStreams streams = new KafkaStreams(topology, config);
        System.out.println("Starting Twitter streams");
        streams.start();

        // close Kafka Streams and serde when the JVM shuts down (e.g. SIGTERM)
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            streams.close();
            entitySentimentSerde.close();
        }));

        // keep the main thread alive so the streams application continues running
        try {
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}