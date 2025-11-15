package ge.paso22.programmaticbeanregistrationexample.service;

import ge.paso22.programmaticbeanregistrationexample.domain.BestPlayer;
import ge.paso22.programmaticbeanregistrationexample.domain.Sport;

public class FootballPlayerService implements PlayerService {

  @Override
  public String getSportName() {
    return Sport.FOOTBALL.name();
  }

  @Override
  public String getBestPlayerName() {
    return BestPlayer.CR7.getFullName();
  }
}
