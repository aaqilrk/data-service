package com.aaqilrk.data_service.config;

import com.aaqilrk.data_service.serializer.ProductDTOCompactSerializer;
import com.hazelcast.client.HazelcastClient;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.config.DiscoveryConfig;
import com.hazelcast.config.DiscoveryStrategyConfig;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.eureka.one.EurekaOneDiscoveryStrategyFactory;
import com.netflix.discovery.EurekaClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HazelcastClientConfiguration {

    @Bean
    public HazelcastInstance hazelcastInstance(EurekaClient eurekaClient) {
        ClientConfig clientConfig = new ClientConfig();
        clientConfig.setClusterName("dev");

        DiscoveryConfig discoveryConfig = new DiscoveryConfig();
        DiscoveryStrategyConfig discoveryStrategyConfig = new DiscoveryStrategyConfig(new EurekaOneDiscoveryStrategyFactory());
        discoveryStrategyConfig.addProperty("namespace", "hazelcast");
        discoveryStrategyConfig.addProperty("self-registration", "false");
        discoveryStrategyConfig.addProperty("use-metadata-for-host-and-port", "true");

        discoveryConfig.addDiscoveryStrategyConfig(discoveryStrategyConfig);
        clientConfig.getNetworkConfig().setDiscoveryConfig(discoveryConfig);

        EurekaOneDiscoveryStrategyFactory.setEurekaClient(eurekaClient);

        clientConfig.getSerializationConfig()
                .getCompactSerializationConfig()
                .addSerializer(new ProductDTOCompactSerializer());

        return HazelcastClient.newHazelcastClient(clientConfig);
    }
}
