package ge.paso22.programmaticbeanregistrationexample.domain;

import lombok.Builder;

@Builder
public record PlayerResponse(String sportName, String playerName) {}
