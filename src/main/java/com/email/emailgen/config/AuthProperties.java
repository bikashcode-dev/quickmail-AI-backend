package com.email.emailgen.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

@Getter
@Setter
@Validated
@ConfigurationProperties(prefix = "app.auth")
public class AuthProperties {

    private Jwt jwt = new Jwt();
    private Otp otp = new Otp();
    private Mail mail = new Mail();

    @Getter
    @Setter
    public static class Jwt {
        @NotBlank
        private String secret;

        @Min(60000)
        private long expiration;
    }

    @Getter
    @Setter
    public static class Otp {
        private Duration expiry;
    }

    @Getter @Setter
    public static class Mail {
        @NotBlank
        private String subject;
        @NotBlank
        private String fromName;

        private boolean logOnly;
        private SslFallback sslFallback = new SslFallback();
    }

    @Getter
    @Setter
    public static class SslFallback {
        private boolean enabled;

        @NotBlank
        private String host;

        @Min(1)
        private int port;

        @NotBlank
        private String protocol;

        private boolean auth;
        private boolean sslEnabled;
        private boolean starttlsEnabled;

        @Min(1)
        private int connectionTimeout;

        @Min(1)
        private int timeout;

        @Min(1)
        private int writeTimeout;

        private boolean debug;
    }
}
