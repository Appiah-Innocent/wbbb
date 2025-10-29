@Entity
public class MetricConfig {
  @Id @GeneratedValue private Long id;
  private Long deviceId;
  private String metricKey;
  private String displayName;
  private String dataType; // "numeric" or "text"
  // getters/setters
}
