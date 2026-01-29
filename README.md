# Перед тем как запустить:

1. docker network create cassandra-net
2. docker run --name my-cassandra --network cassandra-net -p 9042:9042 -d cassandra:latest
3. docker run -it --network cassandra-net --rm cassandra cqlsh my-cassandra
4. CREATE KEYSPACE IF NOT EXISTS taco_cloud
   WITH replication = {'class':'SimpleStrategy', 'replication_factor':1};
