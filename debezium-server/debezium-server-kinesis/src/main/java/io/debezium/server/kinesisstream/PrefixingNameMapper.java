
package io.debezium.example.server.mapper;

import javax.enterprise.context.Dependent;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import io.debezium.server.StreamNameMapper;

@Dependent
public class PrefixingNameMapper implements StreamNameMapper {

    @ConfigProperty(name = "kinesis.stream.name")
    String prefix;

    @Override
    public String map(String topic) {
        return prefix;
    }

}