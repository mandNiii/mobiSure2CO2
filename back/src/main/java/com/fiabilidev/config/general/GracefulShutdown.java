package com.fiabilidev.config.general;

import lombok.NonNull;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.ApplicationListener;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.stereotype.Component;

@Component
public class GracefulShutdown implements ApplicationListener<ContextClosedEvent> {

    private final HikariDataSource dataSource;

    public GracefulShutdown(HikariDataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void onApplicationEvent(@NonNull ContextClosedEvent event) {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}