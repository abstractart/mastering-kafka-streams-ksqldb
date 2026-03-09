```
docker compose up -d
```



```
kafka-console-producer  --bootstrap-server localhost:9092  --property key.separator=,  --property parse.key=true  --topic users
```

```
kafka-console-consumer  --bootstrap-server localhost:9092  --topic tweets  --property print.timestamp=true  --property print.key=true  --property print.value=true  --from-beginning --property print.partition=true
```