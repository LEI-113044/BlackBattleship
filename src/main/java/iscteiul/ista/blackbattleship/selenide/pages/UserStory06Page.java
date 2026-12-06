package iscteiul.ista.blackbattleship.selenide.pages;

import static com.codeborne.selenide.Selenide.$$;

import com.codeborne.selenide.SelenideElement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

/**
 * Selenide page object for US06 automatic ship placement.
 */
public class UserStory06Page extends BattleshipSelenidePage {
    private static final Pattern CELL_CLASS = Pattern.compile("cell-(\\d+)-(\\d+)");
    private static final List<Integer> EXPECTED_SHIP_LENGTHS = List.of(2, 3, 3, 4, 5);

    @FindBy(css = "#battleships .current-player .table-board td[class^='cell-']")
    private List<SelenideElement> playerBoardCells;

    @FindBy(css = "#battleships .current-player .ship-cell")
    private List<SelenideElement> playerShipCells;

    /**
     * Opens the recorded Portuguese route and starts the robot game.
     */
    public void startGame() {
        openPortugueseBattleship();
        completeRobotMatchSetup();
    }

    /**
     * Returns the number of cells rendered on the player's board.
     *
     * @return player's board cell count
     */
    public int getPlayerBoardCellCount() {
        return playerBoardCells.size();
    }

    /**
     * Returns the number of visible ship cells on the player's board.
     *
     * @return rendered ship-cell count
     */
    public int getPlayerShipCellCount() {
        return playerShipCells.size();
    }

    /**
     * Returns the sorted ship lengths read from randomized board placement.
     *
     * @return sorted fleet lengths
     */
    public List<Integer> getPlayerShipLengths() {
        return shipPlacements().values().stream()
                .map(List::size)
                .sorted()
                .toList();
    }

    /**
     * Checks the fleet's expected sizes and that each ship is straight and contiguous.
     *
     * @return {@code true} when the observed fleet placement is valid
     */
    public boolean hasValidFleetPlacement() {
        if (playerBoardCells.size() != 100 || playerShipCells.size() != 17) {
            return false;
        }

        Map<String, List<Coordinate>> ships = shipPlacements();
        if (ships.size() != EXPECTED_SHIP_LENGTHS.size()
                || !ships.values().stream().map(List::size).sorted().toList()
                        .equals(EXPECTED_SHIP_LENGTHS)) {
            return false;
        }

        Set<Coordinate> occupiedCells = new HashSet<>();
        for (List<Coordinate> ship : ships.values()) {
            if (!isStraightAndContiguous(ship)) {
                return false;
            }
            for (Coordinate coordinate : ship) {
                if (coordinate.row() < 0 || coordinate.row() > 9
                        || coordinate.column() < 0 || coordinate.column() > 9
                        || !occupiedCells.add(coordinate)) {
                    return false;
                }
            }
        }
        return occupiedCells.size() == 17;
    }

    private Map<String, List<Coordinate>> shipPlacements() {
        Map<String, List<Coordinate>> ships = new HashMap<>();
        for (SelenideElement shipCell : playerShipCells) {
            String[] classes = shipCell.$(By.xpath("..")).getAttribute("class").split("\\s+");
            Coordinate coordinate = parseCoordinate(classes);
            String shipIdentifier = Arrays.stream(classes)
                    .filter(name -> !CELL_CLASS.matcher(name).matches())
                    .filter(name -> !name.equals("ng-star-inserted"))
                    .filter(name -> !name.equals("null"))
                    .filter(name -> !name.equals("undefined"))
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException(
                            "A rendered ship cell has no grouping class in the board DOM."));
            ships.computeIfAbsent(shipIdentifier, ignored -> new ArrayList<>()).add(coordinate);
        }
        return ships;
    }

    private Coordinate parseCoordinate(String[] classes) {
        for (String name : classes) {
            Matcher matcher = CELL_CLASS.matcher(name);
            if (matcher.matches()) {
                return new Coordinate(
                        Integer.parseInt(matcher.group(1)),
                        Integer.parseInt(matcher.group(2)));
            }
        }
        throw new IllegalStateException("A rendered ship cell has no board coordinate.");
    }

    private boolean isStraightAndContiguous(List<Coordinate> ship) {
        boolean sameRow = ship.stream().allMatch(cell -> cell.row() == ship.get(0).row());
        boolean sameColumn = ship.stream().allMatch(cell -> cell.column() == ship.get(0).column());
        if (!sameRow && !sameColumn) {
            return false;
        }

        List<Integer> positions = ship.stream()
                .map(cell -> sameRow ? cell.column() : cell.row())
                .sorted()
                .toList();
        for (int index = 1; index < positions.size(); index++) {
            if (positions.get(index) != positions.get(index - 1) + 1) {
                return false;
            }
        }
        return true;
    }

    private record Coordinate(int row, int column) {
    }
}
