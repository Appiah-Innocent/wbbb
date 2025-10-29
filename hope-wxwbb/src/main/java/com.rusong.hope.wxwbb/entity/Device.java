@Entity
public class Device {
  @Id @GeneratedValue private Long id;
  private String name;
  private String ipAddress;
  private String deviceType;
  private String status;
  private String description;
  // getters/setters
}
