package model;

import util.Position;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VirusManager {

  private final List<Virus> viruses;

  public VirusManager(List<Virus> viruses) {
    this.viruses = viruses;
  }

  // conditions simples à changer apres.
  public List<Position> update() {
    return Collections.emptyList();
  }
}
