package com.israelnp.sensor.temperature.monitoring.domain.respository;

import com.israelnp.sensor.temperature.monitoring.domain.model.SensorAlert;
import com.israelnp.sensor.temperature.monitoring.domain.model.SensorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorAlertRepository extends JpaRepository<SensorAlert, SensorId> {
}