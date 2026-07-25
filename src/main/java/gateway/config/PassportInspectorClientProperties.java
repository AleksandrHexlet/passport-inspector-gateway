package gateway.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "passport-inspector.client")
public class PassportInspectorClientProperties {
    /**
     * Адрес внутреннего PassportInspector. * Например: http://localhost:8080
     */
    private String url;
    /**
     * Временная заглушка до Security. * Позже merchantId будем брать из JWT или пользовательского контекста.
     */
    private String merchantId;
    /**
     * Внутренний технический токен для вызовов PassportInspector.
     */
    private String token;
}