package com.aaqilrk.data_service.service;

import com.aaqilrk.data_service.dto.ProductDTO;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductCacheService {
    private final HazelcastInstance hazelcastClient;

    public ProductCacheService(HazelcastInstance hazelcastClient) {
        this.hazelcastClient = hazelcastClient;
    }

    public ProductDTO getProductById(Long id) {
        IMap<Long, ProductDTO> productMap = hazelcastClient.getMap("products");
        return productMap.get(id);
    }

    public List<ProductDTO> getAllProducts() {
        IMap<Long, ProductDTO> productMap = hazelcastClient.getMap("products");
        return new ArrayList<>(productMap.values());
    }
}
