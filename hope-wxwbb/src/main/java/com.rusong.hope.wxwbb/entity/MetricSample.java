@Entity
public class MetricSample {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  private Long deviceId;
  private String metricKey;
  private Instant sampleTime;
  private Double numericValue;
  private String textValue;
  // getters/setters
}
