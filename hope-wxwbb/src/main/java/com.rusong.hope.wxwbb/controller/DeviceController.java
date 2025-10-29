@RestController
@RequestMapping("/api/devices")
public class DeviceController {
  private final DeviceRepository deviceRepo;
  private final MetricConfigRepository configRepo;
  private final MetricSampleRepository sampleRepo;

  public DeviceController(DeviceRepository d, MetricConfigRepository c, MetricSampleRepository s){
    this.deviceRepo=d; this.configRepo=c; this.sampleRepo=s;
  }

  @GetMapping
  public Page<Device> listDevices(@RequestParam(required=false) String q,
                                  @PageableDefault(size=20) Pageable p) {
    if(q==null || q.isBlank()) return deviceRepo.findAll(p);
    return deviceRepo.findByNameContainingIgnoreCaseOrIpAddressContaining(q, q, p);
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> getDevice(@PathVariable Long id){
    return deviceRepo.findById(id).map(d -> ResponseEntity.ok(d))
                     .orElse(ResponseEntity.notFound().build());
  }

  // Return all numeric metrics configured for the device
  @GetMapping("/{id}/metrics/config")
  public List<MetricConfig> getNumericMetricConfigs(@PathVariable Long id){
    return configRepo.findByDeviceIdAndDataType(id, "numeric");
  }

  // Return time series data for a metricKey with optional from/to ISO timestamps
  @GetMapping("/{id}/metrics/{metricKey}")
  public List<Map<String,Object>> getMetricSeries(@PathVariable Long id,
                                                  @PathVariable String metricKey,
                                                  @RequestParam(required=false) Instant from,
                                                  @RequestParam(required=false) Instant to){
    Instant tFrom = (from==null) ? Instant.now().minus(7, ChronoUnit.DAYS) : from;
    Instant tTo = (to==null) ? Instant.now() : to;
    List<MetricSample> samples = sampleRepo.findSeries(id, metricKey, tFrom, tTo);
    return samples.stream()
      .map(s -> Map.of("ts", s.getSampleTime(), "value", s.getNumericValue()))
      .collect(Collectors.toList());
  }
}
