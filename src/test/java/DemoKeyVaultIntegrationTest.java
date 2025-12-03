import static org.assertj.core.api.Assertions.assertThat;

import org.example.demo.DemoApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(classes = DemoApplication.class)
@ActiveProfiles("test")
class DemoKeyVaultIntegrationTest {

    @Autowired
    private Environment environment;

    @Test
    void contextLoads_andSecretIsAvailable() {
        String secret = environment.getProperty("db.password");

        assertThat(secret)
                .isNotNull()
                .isEqualTo("test-secret-123");
    }
}
