package com.github.florianlieb.hibernate;

import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.cfg.AvailableSettings;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Properties;

public class Test {

    @ParameterizedTest
    @CsvSource({"false", "true"})
    void test(boolean withCdiExtension) {
        try (SeContainer cdi = SeContainerInitializer.newInstance().initialize()) {
            Properties config = new Properties();
            config.put(AvailableSettings.JAKARTA_CDI_BEAN_MANAGER, cdi.getBeanManager());
            config.put(AvailableSettings.HBM2DDL_AUTO, "create-drop");
            config.put(AvailableSettings.JAKARTA_JDBC_URL, "jdbc:h2:mem:baseappschema;DB_CLOSE_DELAY=-1;");

            config.put(AvailableSettings.ALLOW_EXTENSIONS_IN_CDI, withCdiExtension);

            EntityManagerFactory emf = Persistence.createEntityManagerFactory("test", config);
        }
    }
}
