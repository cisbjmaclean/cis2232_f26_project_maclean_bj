
package ca.hccis.squash.graphql;

import ca.hccis.squash.bo.SquashMatchBO;
import ca.hccis.squash.jpa.entity.SquashMatch;
import ca.hccis.squash.repositories.SquashMatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

/**
 * GraphQL controller for administering squash matches.
 * Provides queries and mutations to retrieve, create, update,
 * and delete squash matches.
 *
 * @author BJM
 * @since 20261208
 */
@Controller
public class SquashMatchGraphQLController {

    private final SquashMatchRepository repo;

    /**
     * Constructor for the GraphQL controller.
     *
     * @param repo repository used to access squash matches
     * @author BJM
     * @since 20261208
     */
    @Autowired
    public SquashMatchGraphQLController(SquashMatchRepository repo) {
        this.repo = repo;
    }

    /**
     * Retrieves all squash matches.
     *
     * @return list of all squash matches
     * @author BJM
     * @since 20261208
     */
    @QueryMapping
    public Iterable<SquashMatch> squashMatches() {
        return repo.findAll();
    }

    /**
     * Retrieves a squash match using its ID.
     *
     * @param id unique squash match identifier
     * @return squash match if found, otherwise null
     * @author BJM
     * @since 20261208
     */
    @QueryMapping
    public SquashMatch squashMatchById(@Argument Integer id) {
        Optional<SquashMatch> match = repo.findById(id);
        return match.orElse(null);
    }


    /**
     * Creates a new squash match.
     * Converts the input to an entity and determines the winner
     * before saving the match.
     *
     * @param input squash match information
     * @return saved squash match
     * @author BJM
     * @since 20261208
     */
    @MutationMapping
    public SquashMatch createSquashMatch(@Argument SquashMatchInput input) {

        SquashMatch entity = input.toEntity();

        entity.setWinnerName(SquashMatchBO.determineWinner(entity));

        return repo.save(entity);
    }

    /**
     * Updates an existing squash match.
     *
     * @param id unique identifier of the match to update
     * @param input updated squash match information
     * @return updated squash match
     * @author BJM
     * @since 20261208
     */
    @MutationMapping
    public SquashMatch updateSquashMatch(
            @Argument Integer id,
            @Argument SquashMatchInput input) {

        SquashMatch entity = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Squash match not found: " + id));

        SquashMatch updated = input.toEntity();

        entity.setMatchDate(updated.getMatchDate());
        entity.setCreatedDateTime(updated.getCreatedDateTime());
        entity.setPlayer1Name(updated.getPlayer1Name());
        entity.setPlayer2Name(updated.getPlayer2Name());

        entity.setPlayer1Game1Score(updated.getPlayer1Game1Score());
        entity.setPlayer2Game1Score(updated.getPlayer2Game1Score());
        entity.setPlayer1Game2Score(updated.getPlayer1Game2Score());
        entity.setPlayer2Game2Score(updated.getPlayer2Game2Score());
        entity.setPlayer1Game3Score(updated.getPlayer1Game3Score());
        entity.setPlayer2Game3Score(updated.getPlayer2Game3Score());
        entity.setPlayer1Game4Score(updated.getPlayer1Game4Score());
        entity.setPlayer2Game4Score(updated.getPlayer2Game4Score());
        entity.setPlayer1Game5Score(updated.getPlayer1Game5Score());
        entity.setPlayer2Game5Score(updated.getPlayer2Game5Score());

        entity.setWinnerName(SquashMatchBO.determineWinner(entity));

        return repo.save(entity);
    }

    /**
     * Deletes a squash match using its ID.
     *
     * @param id unique identifier of the match to delete
     * @return true if deletion was successful
     * @author BJM
     * @since 20261208
     */
    @MutationMapping
    public Boolean deleteSquashMatch(@Argument Integer id) {

        if (!repo.existsById(id)) {
            return false;
        }

        repo.deleteById(id);
        return true;
    }
}
