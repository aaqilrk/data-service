package com.aaqilrk.data_service.serializer;

import com.aaqilrk.data_service.dto.ProductDTO;
import com.hazelcast.nio.serialization.compact.CompactReader;
import com.hazelcast.nio.serialization.compact.CompactSerializer;
import com.hazelcast.nio.serialization.compact.CompactWriter;
import jakarta.annotation.Nonnull;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class ProductDTOCompactSerializer implements CompactSerializer<ProductDTO> {

    @Override
    @Nonnull
    public String getTypeName() {
        return "com.aaqilrk.cache_service.dto.ProductDTO";
    }

    @Override
    @Nonnull
    public Class<ProductDTO> getCompactClass() {
        return ProductDTO.class;
    }

    @Override
    @Nonnull
    public ProductDTO read(CompactReader reader) {
        return new ProductDTO(
                reader.readInt64("id"),
                reader.readString("sku"),
                reader.readString("name"),
                reader.readString("description"),
                reader.readDecimal("unitPrice"),
                reader.readString("imageUrl"),
                reader.readBoolean("active"),
                reader.readInt32("unitsInStock"),
                toLocalDateTime(reader.readInt64("dateCreated")),
                toLocalDateTime(reader.readInt64("lastUpdated")),
                reader.readInt64("categoryId")
        );
    }

    @Override
    public void write(CompactWriter writer, ProductDTO product) {
        writer.writeInt64("id", product.id());
        writer.writeString("sku", product.sku());
        writer.writeString("name", product.name());
        writer.writeString("description", product.description());
        writer.writeDecimal("unitPrice", product.unitPrice());
        writer.writeString("imageUrl", product.imageUrl());
        writer.writeBoolean("active", product.active());
        writer.writeInt32("unitsInStock", product.unitsInStock());
        writer.writeInt64("dateCreated", toEpochMillis(product.dateCreated()));
        writer.writeInt64("lastUpdated", toEpochMillis(product.lastUpdated()));
        writer.writeInt64("categoryId", product.categoryId());
    }

    private static LocalDateTime toLocalDateTime(Long epochMilli) {
        return epochMilli == null ? null : LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), ZoneOffset.UTC);
    }

    private static Long toEpochMillis(LocalDateTime dateTime) {
        return dateTime == null ? 0L : dateTime.toInstant(ZoneOffset.UTC).toEpochMilli();
    }
}
