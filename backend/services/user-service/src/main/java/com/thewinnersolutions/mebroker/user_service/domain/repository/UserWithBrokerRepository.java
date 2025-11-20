package com.thewinnersolutions.mebroker.user_service.domain.repository;

import com.thewinnersolutions.mebroker.user_service.domain.entity.UserWithBroker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserWithBrokerRepository extends JpaRepository<UserWithBroker, Integer> {

        // Search by specific Broker relationships
        List<UserWithBroker> findByBrokerUserId(Long brokerId);

        // Search by specific user relationships
        List<UserWithBroker> findByUserUserId(Long userId);

        // Search with a specific user-Broker relationship
        Optional<UserWithBroker> findByUserUserIdAndBrokerUserId(Long userId, Long brokerId);

        // Check if there is a relationship between a user and a broker
        boolean existsByUserUserIdAndBrokerUserId(Long userId, Long brokerId);

        // Number of clients for a given broker
        long countByBrokerUserId(Long brokerId);

        // Search by parameter with user details
        @Query("SELECT uwb FROM UserWithBroker uwb " +
                        "LEFT JOIN FETCH uwb.user " +
                        "LEFT JOIN FETCH uwb.broker " +
                        "WHERE uwb.broker.userId = :brokerId")
        List<UserWithBroker> findByBrokerIdWithUserDetails(@Param("brokerId") Long brokerId);

        // Search by user with broker details
        @Query("SELECT uwb FROM UserWithBroker uwb " +
                        "LEFT JOIN FETCH uwb.broker " +
                        "LEFT JOIN FETCH uwb.user " +
                        "WHERE uwb.user.userId = :userId")
        List<UserWithBroker> findByUserIdWithBrokerDetails(@Param("userId") Long userId);

        // Delete a relationship between a user and a broker
        void deleteByUserUserIdAndBrokerUserId(Long userId, Long brokerId);
}