public interface DeviceRepository extends JpaRepository<Device, Long> {
  Page<Device> findByNameContainingIgnoreCaseOrIpAddressContaining(String name, String ip, Pageable p);
}
public interface MetricConfigRepository extends JpaRepository<MetricConfig, Long> {
  List<MetricConfig> findByDeviceIdAndDataType(Long deviceId, String dataType);
}
public interface MetricSampleRepository extends JpaRepository<MetricSample, Long> {
  @Query("SELECT m FROM MetricSample m WHERE m.deviceId=:deviceId AND m.metricKey=:metricKey AND m.sampleTime BETWEEN :from AND :to ORDER BY m.sampleTime")
  List<MetricSample> findSeries(Long deviceId, String metricKey, Instant from, Instant to);
}
