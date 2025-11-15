package ge.paso22.programmaticbeanregistrationexample.controller;

import ge.paso22.programmaticbeanregistrationexample.domain.PlayerResponse;
import ge.paso22.programmaticbeanregistrationexample.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/players")
@RequiredArgsConstructor
public class PlayerController {

  private final PlayerService playerService;

  @GetMapping
  PlayerResponse getPlayerInfo() {
    String bestPlayerName = playerService.getBestPlayerName();
    String sportName = playerService.getSportName();

    return PlayerResponse.builder().playerName(bestPlayerName).sportName(sportName).build();
  }
}
