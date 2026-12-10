
package ca.hccis.squash.rest;

import ca.hccis.squash.jpa.entity.SquashMatch;
import ca.hccis.squash.repositories.SquashMatchRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SquashMatchServiceTest {

    @Mock
    private SquashMatchRepository repo;

    @InjectMocks
    private SquashMatchService service;

    /**
     * Tests that creating a squash match calculates the winner
     * and returns the saved match.
     *
     * @author BJM
     * @since 20261208
     */
    @Test
    void create_calculatesWinnerAndReturnsSavedMatch() {

        SquashMatch input = new SquashMatch();

        input.setMatchDate("2026-12-08");
        input.setCreatedDateTime("20261208120000");
        input.setPlayer1Name("Jane Doe");
        input.setPlayer2Name("John Smith");

        // Game 1: Jane wins 11-5
        input.setPlayer1Game1Score((byte) 11);
        input.setPlayer2Game1Score((byte) 5);

        // Game 2: Jane wins 11-7
        input.setPlayer1Game2Score((byte) 11);
        input.setPlayer2Game2Score((byte) 7);

        // Game 3: John wins 11-9
        input.setPlayer1Game3Score((byte) 9);
        input.setPlayer2Game3Score((byte) 11);

        // Game 4: Jane wins 11-8
        input.setPlayer1Game4Score((byte) 11);
        input.setPlayer2Game4Score((byte) 8);

        // Game 5: Not played
        input.setPlayer1Game5Score((byte) 0);
        input.setPlayer2Game5Score((byte) 0);

        when(repo.save(any(SquashMatch.class))).thenAnswer(invocation -> {
            SquashMatch saved = invocation.getArgument(0);
            saved.setId(1);
            return saved;
        });

        ResponseEntity<SquashMatch> response = service.create(input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());
        assertEquals("Jane Doe", response.getBody().getWinnerName());
        assertEquals("Jane Doe", response.getBody().getPlayer1Name());

        ArgumentCaptor<SquashMatch> captor =
                ArgumentCaptor.forClass(SquashMatch.class);

        verify(repo).save(captor.capture());

        assertEquals("Jane Doe", captor.getValue().getWinnerName());
    }


    /**
     * Tests that creating a squash match calculates the winner
     * and returns the saved match.
     *
     * @author BJM
     * @since 20261208
     */

    @Test
    void getAll_returnsListOfMatches() {

        SquashMatch match1 = new SquashMatch();
        match1.setPlayer1Name("Jane Doe");
        match1.setPlayer2Name("John Smith");

        SquashMatch match2 = new SquashMatch();
        match2.setPlayer1Name("Mike Jones");
        match2.setPlayer2Name("Bob Brown");

        when(repo.findAll()).thenReturn(List.of(match1, match2));

        ResponseEntity<List<SquashMatch>> response = service.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());

        assertEquals("Jane Doe", response.getBody().get(0).getPlayer1Name());
        assertEquals("John Smith", response.getBody().get(0).getPlayer2Name());

        verify(repo).findAll();
    }



}
