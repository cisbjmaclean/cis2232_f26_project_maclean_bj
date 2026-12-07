package ca.hccis.squash.bo;

import ca.hccis.squash.jpa.entity.SquashMatch;

import java.util.ArrayList;

public class SquashMatchValidationBO {

    public static ArrayList<String> validate(SquashMatch squashMatch) {

        ArrayList<String> errors = new ArrayList<>();

        if(squashMatch.getPlayer1Name().equalsIgnoreCase(squashMatch.getPlayer2Name())){
            errors.add("Player 1 and Player 2 can not be the same person");
        }


        return errors;
    }

}
