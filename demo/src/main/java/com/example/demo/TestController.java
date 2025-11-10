package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.sql.DataSource;

@RestController
public class TestController {
    
    @Autowired
    DataSource dataSource;
    
    @GetMapping("/test/db")
    public String testConnection() {
        try {
            var connection = dataSource.getConnection();
            return "Connected to: " + connection.getMetaData().getURL();
        } catch (Exception e) {
            return "Connection failed: " + e.getMessage();
        }
    }
}
```

---

## **Your Project Structure Should Look Like This:**
```
src/main/java/com/example/demo/
├── DemoApplication.java       ← Leave this as is (main file)
└── TestController.java        ← NEW file you just created