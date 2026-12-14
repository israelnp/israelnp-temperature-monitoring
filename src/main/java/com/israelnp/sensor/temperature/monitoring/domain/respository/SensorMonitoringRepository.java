package com.israelnp.sensor.temperature.monitoring.domain.respository;

import com.israelnp.sensor.temperature.monitoring.domain.model.SensorId;
import com.israelnp.sensor.temperature.monitoring.domain.model.SensorMonitoring;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorMonitoringRepository extends  JpaRepository<SensorMonitoring, SensorId> {
}
