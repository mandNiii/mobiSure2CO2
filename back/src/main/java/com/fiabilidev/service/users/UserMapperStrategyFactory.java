package com.fiabilidev.service.users;

import com.fiabilidev.domain.users.enums.UserRole;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Factory for creating UserStrategy instances based on user role at runtime.
 */
@Component
public class UserMapperStrategyFactory {

    private final Map<UserRole, UserStrategy> strategies;

    public UserMapperStrategyFactory(List<UserStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .flatMap(strategy ->
                        Stream.of(UserRole.values())
                                .filter(strategy::supports)
                                .map(role -> Map.entry(role, strategy)))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public UserStrategy getStrategy(UserRole role) {
        UserStrategy strategy = strategies.get(role);
        if (strategy == null) {
            throw new IllegalArgumentException("No strategy found for role: " + role);
        }
        return strategy;
    }

}
