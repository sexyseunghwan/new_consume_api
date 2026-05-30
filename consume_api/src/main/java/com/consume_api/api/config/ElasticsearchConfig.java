package com.consume_api.api.config;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.json.jackson.JacksonJsonpMapper;
import co.elastic.clients.transport.rest_client.RestClientTransport;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ElasticsearchConfig {

    @Value("${elasticsearch.cluster.nodes}")
    private List<String> clusterNodes;

    @Value("${elasticsearch.scheme}")
    private String scheme;

    @Value("${elasticsearch.username:#{null}}")
    private String username;

    @Value("${elasticsearch.password:#{null}}")
    private String password;

    @Value("${elasticsearch.connection-timeout}")
    private int connectionTimeout;

    @Value("${elasticsearch.socket-timeout}")
    private int socketTimeout;

    @Value("${elasticsearch.max-connections:100}")
    private int maxConnections;

    @Value("${elasticsearch.max-connections-per-route:10}")
    private int maxConnectionsPerRoute;

    @Bean
    public RestClient restClient() {
        // Cluster nodes parsing
        HttpHost[] hosts = clusterNodes.stream()
                .map(node -> {
                    String[] parts = node.split(":");
                    String host = parts[0];
                    int port = Integer.parseInt(parts[1]);
                    return new HttpHost(host, port, scheme);
                })
                .toArray(HttpHost[]::new);

        RestClientBuilder builder = RestClient.builder(hosts)
                .setRequestConfigCallback(requestConfigBuilder ->
                        requestConfigBuilder
                                .setConnectTimeout(connectionTimeout)
                                .setSocketTimeout(socketTimeout)
                )
                .setHttpClientConfigCallback(httpClientBuilder -> {
                    httpClientBuilder
                            .setMaxConnTotal(maxConnections)
                            .setMaxConnPerRoute(maxConnectionsPerRoute);

                    // 인증 설정
                    if (username != null && !username.isEmpty() && password != null && !password.isEmpty()) {
                        BasicCredentialsProvider credentialsProvider = new BasicCredentialsProvider();
                        credentialsProvider.setCredentials(
                                AuthScope.ANY,
                                new UsernamePasswordCredentials(username, password)
                        );
                        httpClientBuilder.setDefaultCredentialsProvider(credentialsProvider);
                    }

                    return httpClientBuilder;
                });

        return builder.build();
    }

    @Bean
    public ElasticsearchClient elasticsearchClient(RestClient restClient) {
        // ObjectMapper 설정
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // Transport 생성
        RestClientTransport transport = new RestClientTransport(
                restClient,
                new JacksonJsonpMapper(objectMapper)
        );

        return new ElasticsearchClient(transport);
    }
}
