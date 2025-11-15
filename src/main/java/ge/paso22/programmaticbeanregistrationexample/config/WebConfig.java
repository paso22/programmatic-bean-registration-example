package ge.paso22.programmaticbeanregistrationexample.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(PlayerServiceBeanRegistrar.class)
public class WebConfig {}
