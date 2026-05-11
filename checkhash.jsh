import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
var e = new BCryptPasswordEncoder();
String h = "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh7y";
System.out.println("password123=" + e.matches("password123", h));
System.out.println("password=" + e.matches("password", h));
System.out.println("admin123=" + e.matches("admin123", h));
