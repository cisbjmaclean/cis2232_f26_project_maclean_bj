
package ca.hccis.squash.graphql;

import ca.hccis.squash.jpa.entity.SquashMatch;

/**
 * Input class used to receive squash match information
 * through GraphQL queries and mutations.
 *
 * @author BJM
 * @since 20261208
 */
public class SquashMatchInput {

    public String matchDate;
    public String createdDateTime;
    public String player1Name;
    public String player2Name;

    public Byte player1Game1Score;
    public Byte player2Game1Score;
    public Byte player1Game2Score;
    public Byte player2Game2Score;
    public Byte player1Game3Score;
    public Byte player2Game3Score;
    public Byte player1Game4Score;
    public Byte player2Game4Score;
    public Byte player1Game5Score;
    public Byte player2Game5Score;

    /**
     * Converts this input object into a SquashMatch entity.
     *
     * @return SquashMatch entity populated with the input values
     * @author BJM
     * @since 20261208
     */
    public SquashMatch toEntity() {

        SquashMatch e = new SquashMatch();

        if (this.matchDate != null) {
            e.setMatchDate(this.matchDate);
        }

        if (this.createdDateTime != null) {
            e.setCreatedDateTime(this.createdDateTime);
        }

        e.setPlayer1Name(this.player1Name);
        e.setPlayer2Name(this.player2Name);

        if (this.player1Game1Score != null)
            e.setPlayer1Game1Score(this.player1Game1Score);
        if (this.player2Game1Score != null)
            e.setPlayer2Game1Score(this.player2Game1Score);

        if (this.player1Game2Score != null)
            e.setPlayer1Game2Score(this.player1Game2Score);
        if (this.player2Game2Score != null)
            e.setPlayer2Game2Score(this.player2Game2Score);

        if (this.player1Game3Score != null)
            e.setPlayer1Game3Score(this.player1Game3Score);
        if (this.player2Game3Score != null)
            e.setPlayer2Game3Score(this.player2Game3Score);

        if (this.player1Game4Score != null)
            e.setPlayer1Game4Score(this.player1Game4Score);
        if (this.player2Game4Score != null)
            e.setPlayer2Game4Score(this.player2Game4Score);

        if (this.player1Game5Score != null)
            e.setPlayer1Game5Score(this.player1Game5Score);
        if (this.player2Game5Score != null)
            e.setPlayer2Game5Score(this.player2Game5Score);

        // winnerName will be computed in BO before save

        return e;
    }

    public String getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(String matchDate) {
        this.matchDate = matchDate;
    }

    public String getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(String createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public String getPlayer1Name() {
        return player1Name;
    }

    public void setPlayer1Name(String player1Name) {
        this.player1Name = player1Name;
    }

    public String getPlayer2Name() {
        return player2Name;
    }

    public void setPlayer2Name(String player2Name) {
        this.player2Name = player2Name;
    }

    public Byte getPlayer1Game1Score() {
        return player1Game1Score;
    }

    public void setPlayer1Game1Score(Byte player1Game1Score) {
        this.player1Game1Score = player1Game1Score;
    }

    public Byte getPlayer2Game1Score() {
        return player2Game1Score;
    }

    public void setPlayer2Game1Score(Byte player2Game1Score) {
        this.player2Game1Score = player2Game1Score;
    }

    public Byte getPlayer1Game2Score() {
        return player1Game2Score;
    }

    public void setPlayer1Game2Score(Byte player1Game2Score) {
        this.player1Game2Score = player1Game2Score;
    }

    public Byte getPlayer2Game2Score() {
        return player2Game2Score;
    }

    public void setPlayer2Game2Score(Byte player2Game2Score) {
        this.player2Game2Score = player2Game2Score;
    }

    public Byte getPlayer1Game3Score() {
        return player1Game3Score;
    }

    public void setPlayer1Game3Score(Byte player1Game3Score) {
        this.player1Game3Score = player1Game3Score;
    }

    public Byte getPlayer2Game3Score() {
        return player2Game3Score;
    }

    public void setPlayer2Game3Score(Byte player2Game3Score) {
        this.player2Game3Score = player2Game3Score;
    }

    public Byte getPlayer1Game4Score() {
        return player1Game4Score;
    }

    public void setPlayer1Game4Score(Byte player1Game4Score) {
        this.player1Game4Score = player1Game4Score;
    }

    public Byte getPlayer2Game4Score() {
        return player2Game4Score;
    }

    public void setPlayer2Game4Score(Byte player2Game4Score) {
        this.player2Game4Score = player2Game4Score;
    }

    public Byte getPlayer1Game5Score() {
        return player1Game5Score;
    }

    public void setPlayer1Game5Score(Byte player1Game5Score) {
        this.player1Game5Score = player1Game5Score;
    }

    public Byte getPlayer2Game5Score() {
        return player2Game5Score;
    }

    public void setPlayer2Game5Score(Byte player2Game5Score) {
        this.player2Game5Score = player2Game5Score;
    }
}
