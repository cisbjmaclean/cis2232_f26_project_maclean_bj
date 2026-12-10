package ca.hccis.squash.bo;

import ca.hccis.squash.jpa.entity.SquashMatch;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SquashMatchBOTest {

    /**
     * Test 1 created by BJ following TDD
     *
     * @author BJM
     * @since 20260921
     */
    @Test
    void testDetermineWinnerPlayer1_11_0s() {

        SquashMatch match = new SquashMatch();

        match.setPlayer1Game1Score((byte) 11);
        match.setPlayer2Game1Score((byte) 0);
        match.setPlayer1Game2Score((byte) 11);
        match.setPlayer2Game2Score((byte) 0);
        match.setPlayer1Game3Score((byte) 11);
        match.setPlayer2Game3Score((byte) 0);

        String actual = SquashMatchBO.determineWinner(match);
        assertEquals(match.getPlayer1Name(), actual);
    }

    /**
     * Test 2 created by BJ following TDD
     *
     * @author BJM
     * @since 20260921
     */
    @Test
    void testDetermineWinnerPlayer1_13_11s() {

        SquashMatch match = new SquashMatch();

        match.setPlayer1Game1Score((byte) 13);
        match.setPlayer2Game1Score((byte) 11);
        match.setPlayer1Game2Score((byte) 13);
        match.setPlayer2Game2Score((byte) 11);
        match.setPlayer1Game3Score((byte) 13);
        match.setPlayer2Game3Score((byte) 11);

        String actual = SquashMatchBO.determineWinner(match);

        assertEquals(match.getPlayer1Name(), actual);
    }
}