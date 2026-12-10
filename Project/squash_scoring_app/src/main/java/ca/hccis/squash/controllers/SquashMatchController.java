
package ca.hccis.squash.controllers;

import ca.hccis.squash.bo.SquashMatchBO;
import ca.hccis.squash.bo.SquashMatchValidationBO;
import ca.hccis.squash.entity.SquashMatchDto;
import ca.hccis.squash.jpa.entity.SquashMatch;
import ca.hccis.squash.repositories.SquashMatchRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Optional;

/**
 * Controller to administer CRUD operations for squash matches.
 * Provides functionality to list, add, edit, delete, and update
 * multiple squash matches.
 *
 * Note that the code was taken from Fred Campos' project from 2021
 * which also had modifications from Ferhad in 2022.
 *
 * @author BJM
 * @since 20261023
 */
@Controller
@RequestMapping("/squashmatch")
public class SquashMatchController {

    private final SquashMatchRepository _smr;

    /**
     * Constructor for the SquashMatchController.
     *
     * @param smr Squash match repository used to access the database
     * @author BJM
     * @since 20261208
     */
    @Autowired
    public SquashMatchController(SquashMatchRepository smr) {
        _smr = smr;
    }

    @Autowired
    private MessageSource messageSource;

    private static final Logger logger =
            LoggerFactory.getLogger(SquashMatchController.class);

    /**
     * Displays the list of all squash matches.
     * Also demonstrates retrieving matches played during May.
     *
     * @param model Model used to pass squash matches to the view
     * @return The squash match list page
     * @author BJM
     * @since 20261023
     */
    @RequestMapping("")
    public String home(Model model) {

        /***********************************************
         * Show all the squash matches in May
         * S5 Note this is using a method from the repository other than
         * findAllById which is one of the requirements for S5.
         ***********************************************/
        for (SquashMatch current : _smr.findByMatchDateContaining("-05-")) {
            System.out.println(current);
        }

        Iterable<SquashMatch> squashMatches = _smr.findAll();
        model.addAttribute("squashMatches", squashMatches);
        return "squashmatch/list";
    }

    /**
     * Loads an existing squash match for editing.
     *
     * @param id ID of the squash match to edit
     * @param model Model used to pass the match to the view
     * @param session Current HTTP session
     * @return The add/edit page or the list page if the match cannot be found
     * @author BJM
     * @since 20261208
     */
    @RequestMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model, HttpSession session) {

        Optional<SquashMatch> squashMatch = _smr.findById(id);
        if (squashMatch.isPresent()) {
            model.addAttribute("squashMatch", squashMatch.get());
            return "squashmatch/add";
        }

        //todo How can we best communicate this to the view.
        model.addAttribute("messageError", "Could not load the matches");
        Iterable<SquashMatch> squashMatches = _smr.findAll();
        model.addAttribute("squashMatches", squashMatches);
        model.addAttribute("squashMatch", new SquashMatch());
        return "squashmatch/list";
    }

    /**
     * Displays an empty form for adding a new squash match.
     *
     * @param model Model used to pass the new match to the view
     * @return The add squash match page
     * @author BJM
     * @since 20261208
     */
    @RequestMapping("/add")
    public String add(Model model) {
        SquashMatch newSquashMatch = new SquashMatch();
        model.addAttribute("squashMatch", newSquashMatch);
        return "squashmatch/add";
    }

    /**
     * Processes the submission of a squash match form.
     * Performs Bean Validation and business validation before saving.
     * Determines the match winner before saving the match.
     *
     * @param model Model used to pass information to the view
     * @param request HTTP request containing the submitted form
     * @param squashMatch Squash match being added or modified
     * @param bindingResult Contains the results of Bean Validation
     * @return Redirect to the match list or return to the form if validation fails
     * @author BJM
     * @since 20261208
     */
    @RequestMapping("/submit")
    public String submit(Model model, HttpServletRequest request,
                         @Valid @ModelAttribute("squashMatch") SquashMatch squashMatch,
                         BindingResult bindingResult) {

        boolean valid = true;

        // Sprint 5 business validation
        ArrayList<String> validationErrors =
                SquashMatchValidationBO.validate(squashMatch);

        if (validationErrors.size() > 0) {
            valid = false;
        }

        if (!valid || bindingResult.hasErrors()) {
            System.out.println("--------------------------------------------");
            System.out.println("Validation error - BJM");
            for (ObjectError error : bindingResult.getAllErrors()) {
                System.out.println(error.getObjectName() + "-"
                        + error.toString() + "-"
                        + error.getDefaultMessage());
            }
            System.out.println("--------------------------------------------");

            model.addAttribute("squashMatch", squashMatch);
            model.addAttribute("businessValidationErrorsPlayer1Name",
                    validationErrors);
            return "squashmatch/add";
        }

        // BJM 20261105 determine the winner
        squashMatch.setWinnerName(SquashMatchBO.determineWinner(squashMatch));

        _smr.save(squashMatch);
        return "redirect:/squashmatch";
    }

    /**
     * Displays a form that allows multiple squash matches to be edited
     * on a single page.
     *
     * @param model Model used to pass the list of matches to the view
     * @return The list edit page
     * @author BJM
     * @since 20261208
     */
    @RequestMapping("/list/edit")
    public String showCreateForm(Model model) {
        SquashMatchDto squashMatchForm = new SquashMatchDto();

        Iterable<SquashMatch> squashMatches = _smr.findAll();
        ArrayList<SquashMatch> tempList = new ArrayList<>();

        for (SquashMatch current : squashMatches) {
            tempList.add(current);
        }

        squashMatchForm.setSquashMatches(tempList);
        model.addAttribute("form", squashMatchForm);
        return "squashmatch/listedit";
    }

    /**
     * Processes the submission of the multiple-match edit form.
     * Determines the winner for each match and saves all matches.
     *
     * @param form DTO containing the list of squash matches being edited
     * @param model Model used to pass updated information to the view
     * @return The list edit page with refreshed match information
     * @author BJM
     * @since 20261208
     */
    @RequestMapping("/list/edit/submit")
    public String listEditSubmit(@ModelAttribute SquashMatchDto form,
                                 Model model) {

        // TODO calculate winners before saving
        for (SquashMatch current : form.getSquashMatches()) {
            current.setWinnerName(SquashMatchBO.determineWinner(current));
        }

        _smr.saveAll(form.getSquashMatches());

        SquashMatchDto squashMatchForm = new SquashMatchDto();

        Iterable<SquashMatch> squashMatches = _smr.findAll();
        ArrayList<SquashMatch> tempList = new ArrayList<>();

        for (SquashMatch current : squashMatches) {
            tempList.add(current);
        }

        squashMatchForm.setSquashMatches(tempList);
        model.addAttribute("form", squashMatchForm);
        return "squashmatch/listedit";
    }

    /**
     * Deletes a squash match from the database.
     * Reloads the match list after deletion.
     *
     * @param id ID of the squash match to delete
     * @param model Model used to pass information to the view
     * @return The squash match list page
     * @author BJM
     * @since 20261208
     */
    @RequestMapping("/delete/{id}")
    public String delete(@PathVariable int id, Model model) {

        _smr.deleteById(id);

        //todo How can we best communicate this to the view.
        model.addAttribute("messageSuccess", "Deleted squash match");

        // reload the list
        Iterable<SquashMatch> squashMatches = _smr.findAll();
        model.addAttribute("squashMatches", squashMatches);
        model.addAttribute("squashMatch", new SquashMatch());
        return "squashmatch/list";
    }
}
