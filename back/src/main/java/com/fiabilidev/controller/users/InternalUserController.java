package com.fiabilidev.controller.users;

import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.service.users.InternalUserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * REST controller for handling internalUser's actions
 */
@RestController
@RequestMapping("/api/internalUser")
public class InternalUserController {

    private final InternalUserService internalUserService;

    /**
     * Constructor for AppUserController.
     *
     * @param internalUserService the service to handle user operations
     */
    public InternalUserController(InternalUserService internalUserService) {
        this.internalUserService = internalUserService;
    }

    /**
     * Endpoint for getting all clients.
     *
     * @return a list of AppClient
     */
    @GetMapping("/getSubscribers")
    public List<AppClientDTO> getAppClients() {
        return internalUserService.getAllClients();
    }

    /**
     * Endpoint for updating a user.
     * @param id the id of the user to update
     * @param updatedData the updated data
     * @return the updated user
     */
    @PutMapping("/user/{id}")
    public AppUserDTO updateUser(@PathVariable Long id, @RequestBody AppUserDTO updatedData) {
        return internalUserService.updateUser(id, updatedData);
    }

}