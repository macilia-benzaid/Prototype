package model;

import model.firefighter.Board;
import model.firefighter.FirefighterBoard;
import model.firefighter.ModelElement;
import model.firefighter.BoardInitializer;
import org.junit.jupiter.api.Test;
import util.Position;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class FirefighterBoardTest {

  private FirefighterBoard makeBoard() {
    return new FirefighterBoard(
      20,   // columns
      10,   // rows
      1,    // initialFireCount
      3,    // initialFirefighterCount
      3,    // initialMountainCount
      4,    // initialRoadCount
      4,    // initialRockCount
      new BoardInitializer()  // required by new constructor ✔
    );
  }

  @Test
  void testColumnCount() {
    Board<List<ModelElement>> board = makeBoard();
    assertThat(board.columnCount()).isEqualTo(20);
  }

  @Test
  void testRowCount() {
    Board<List<ModelElement>> board = makeBoard();
    assertThat(board.rowCount()).isEqualTo(10);
  }

  @Test
  void testStepNumber() {
    Board<List<ModelElement>> board = makeBoard();
    for (int index = 0; index < 10; index++) {
      assertThat(board.stepNumber()).isEqualTo(index);
      board.updateToNextGeneration();
    }
    assertThat(board.stepNumber()).isEqualTo(10);
  }

  @Test
  void testGetState_afterSet() {
    Board<List<ModelElement>> board = makeBoard();
    Position position = new Position(1,2);

    assertThat(board.getState(position)).isEmpty();

    board.setState(List.of(ModelElement.FIRE), position);

    assertThat(board.getState(position))
      .containsExactly(ModelElement.FIRE);
  }
}
