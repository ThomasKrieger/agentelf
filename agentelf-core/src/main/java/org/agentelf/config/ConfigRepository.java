package org.agentelf.config;

import org.agentelf.yaml.GenericYAMLParser;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.InputStreamReader;

@Component
public class ConfigRepository {

    private Config config;

    public Config getConfig() {
        try {
            if (config == null) {
                try (InputStreamReader reader = new InputStreamReader(
                        new FileInputStream(".agentelf/config.yml"))) {
                    config = new GenericYAMLParser<>(Config.class).parse(reader);
                }
            }
            return config;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}