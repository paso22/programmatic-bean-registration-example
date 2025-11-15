package ge.paso22.programmaticbeanregistrationexample.domain;

import lombok.Getter;

@Getter
public enum BestPlayer {
  CR7("Cristiano Ronaldo"),
  LM10("Leonel Messi"),
  LBJ("Lebron James"),
  MJ("Michael Jordan");

  private final String fullName;

  BestPlayer(String fullName) {
    this.fullName = fullName;
  }
}
