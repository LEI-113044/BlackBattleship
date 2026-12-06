package iscteiul.ista.blackbattleship;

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
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page object for US06, automatic ship placement.
 */
public class UserStory06 extends BattleshipPage {
    private static final Pattern CELL_CLASS = Pattern.compile("cell-(\\d+)-(\\d+)");
    private static final List<Integer> EXPECTED_SHIP_LENGTHS = List.of(2, 3, 3, 4, 5);

    @FindBy(css = "#battleships .current-player .table-board td[class^='cell-']")
    private List<WebElement> playerBoardCells;

    @FindBy(css = "#battleships .current-player .ship-cell")
    private List<WebElement> playerShipCells;

    /**
     * Creates the US06 page object.
     *
     * @param driver active browser session
     */
    public UserStory06(WebDriver driver) {
        super(driver);
    }

    /**
     * Starts a robot game using the recorded Portuguese home-page route.
     */
    public void startGame() {
        startRobotGameFromPortugueseHomePage();
    }

    /**
     * Returns the number of cells rendered on the player's board.
     *
     * @return player's board cell count
     */
    public int getPlayerBoardCellCount() {
        wait.until(driver -> playerBoardCells.size() == 100);
        return playerBoardCells.size();
    }

    /**
     * Returns the number of visible ship cells on the player's board.
     *
     * @return rendered fleet cell count
     */
    public int getPlayerShipCellCount() {
        wait.until(driver -> playerShipCells.size() == 17);
        return playerShipCells.size();
    }

    /**
     * Returns ship lengths inferred from the live board's per-ship cell classes.
     *
     * @return sorted ship lengths
     */
    public List<Integer> getPlayerShipLengths() {
        return getShipPlacements().values().stream()
                .map(List::size)
                .sorted()
                .toList();
    }

    /**
     * Checks that all five ships have the expected lengths and occupy straight,
     * contiguous, non-overlapping cells within the observed 10 by 10 board.
     *
     * @return {@code true} when the live placement satisfies those constraints
     */
    public boolean hasValidPlayerFleetPlacement() {
        wait.until(driver -> playerBoardCells.size() == 100 && playerShipCells.size() == 17);
        if (playerBoardCells.size() != 100 || playerShipCells.size() != 17) {
            return false;
        }

        Map<String, List<Coordinate>> ships = getShipPlacements();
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

    private Map<String, List<Coordinate>> getShipPlacements() {
        Map<String, List<Coordinate>> ships = new HashMap<>();
        Set<Coordinate> occupiedCells = new HashSet<>();

        for (WebElement shipCell : playerShipCells) {
            WebElement boardCell = shipCell.findElement(By.xpath(".."));
            String[] classes = boardCell.getAttribute("class").split("\\s+");
            Coordinate coordinate = parseCoordinate(classes);
            String shipIdentifier = Arrays.stream(classes)
                    .filter(name -> !CELL_CLASS.matcher(name).matches())
                    .filter(name -> !name.equals("ng-star-inserted"))
                    .filter(name -> !name.equals("null"))
                    .filter(name -> !name.equals("undefined"))
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException(
                            "A rendered ship cell has no grouping class in the board DOM."));

            if (!occupiedCells.add(coordinate)) {
                throw new IllegalStateException("The player's board contains overlapping ship cells.");
            }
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
        throw new IllegalStateException("A rendered ship cell has no coordinate in the board DOM.");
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
