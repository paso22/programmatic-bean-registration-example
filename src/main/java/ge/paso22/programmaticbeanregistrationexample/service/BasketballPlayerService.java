package ge.paso22.programmaticbeanregistrationexample.service;

import ge.paso22.programmaticbeanregistrationexample.domain.BestPlayer;
import ge.paso22.programmaticbeanregistrationexample.domain.Sport;

public class BasketballPlayerService implements PlayerService {

  @Override
  public String getSportName() {
    return Sport.BASKETBALL.name();
  }

  @Override
  public String getBestPlayerName() {
    return BestPlayer.MJ.getFullName();
  }
}
