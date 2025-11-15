package ge.paso22.programmaticbeanregistrationexample.config;

import ge.paso22.programmaticbeanregistrationexample.domain.Sport;
import ge.paso22.programmaticbeanregistrationexample.service.BasketballPlayerService;
import ge.paso22.programmaticbeanregistrationexample.service.FootballPlayerService;
import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.core.env.Environment;

public class PlayerServiceBeanRegistrar implements BeanRegistrar {

  @Override
  public void register(BeanRegistry registry, Environment env) {
    String sportName = env.getProperty("spring.application.type", Sport.FOOTBALL.name());

    switch (sportName.toLowerCase()) {
      case "football" ->
          registry.registerBean("footballPlayerService", FootballPlayerService.class);
      case "basketball" ->
          registry.registerBean("basketballPlayerService", BasketballPlayerService.class);
      default -> throw new IllegalArgumentException("Unexpected sport name detected");
    }
  }
}
