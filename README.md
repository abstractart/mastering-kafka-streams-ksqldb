```
docker compose up -d
```



```
kafka-console-producer  --bootstrap-server localhost:9092  --property key.separator=,  --property parse.key=true  --topic users
```

```
kafka-console-consumer  --bootstrap-server localhost:9092  --topic tweets  --property print.timestamp=true  --property print.key=true  --property print.value=true  --from-beginning --property print.partition=true
```


kafka-topics \
  --bootstrap-server localhost:9092 \
  --topic tweets \
  --replication-factor 1 \
  --partitions 4 \
  --delete


```
docker compose exec broker bash
docker compose exec schema-registry bash
kafka-avro-console-consumer --bootstrap-server broker:29092 --topic crypto-sentiment --from-beginning
```