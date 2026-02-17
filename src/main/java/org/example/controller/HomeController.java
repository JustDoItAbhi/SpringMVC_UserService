package org.example.controller;

import org.example.dtos.UserRequestDto;
import org.example.dtos.UserResponseDto;
import org.example.service.iUserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/web")  // Prefix for web pages to distinguish from REST API
public class HomeController {

    @Autowired
    private iUserDao userDao;

    // ==================== HOME PAGE ====================
    @GetMapping({"/", "/home"})
    public String home(Model model) {
        List<UserResponseDto> users = userDao.getAll();
        model.addAttribute("users", users);
        model.addAttribute("pageTitle", "User Management");
        return "home";  // home.html
    }

    // ==================== CREATE USER ====================
    @GetMapping("/user/add")           // ✅ Shows the form (GET)
    public String showAddForm(Model model) {
        model.addAttribute("user", new UserRequestDto());
        return "user-form";
    }

    @PostMapping("/user/add")          // ✅ Processes the form (POST)
    public String addUser(@ModelAttribute UserRequestDto userDto,
                          RedirectAttributes redirectAttributes) {
        try {
            UserResponseDto saved = userDao.createUse(userDto);
            redirectAttributes.addFlashAttribute("success",
                    "User " + saved.getName() + " created!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Error: " + e.getMessage());
        }
        return "redirect:/web/home";
    }

    // ==================== EDIT USER ====================
    @GetMapping("/user/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model,
                               RedirectAttributes redirectAttributes) {

        try {
            UserResponseDto user = userDao.getById(id);
            if (user == null) {
                redirectAttributes.addFlashAttribute("errorMessage",
                        "User not found with ID: " + id);
                return "redirect:/web/home";
            }

            // Convert ResponseDto to RequestDto for form binding
            UserRequestDto userForm = new UserRequestDto();
            userForm.setName(user.getName());
            userForm.setEmail(user.getEmail());
            // Password is not sent back for security

            model.addAttribute("user", userForm);
            model.addAttribute("userId", id);
            model.addAttribute("pageTitle", "Edit User: " + user.getName());
            return "user-form";  // Reuse the same form
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Error fetching user: " + e.getMessage());
            return "redirect:/web/home";
        }
    }

    @PostMapping("/user/update/{id}")
    public String updateUser(@PathVariable("id") int id,
                             @Valid @ModelAttribute("user") UserRequestDto userDto,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "user-form";
        }

        try {
            UserResponseDto updatedUser = userDao.updteUser(id, userDto);
            redirectAttributes.addFlashAttribute("successMessage",
                    "User '" + updatedUser.getName() + "' updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Error updating user: " + e.getMessage());
        }

        return "redirect:/web/home";
    }

    // ==================== DELETE USER ====================
    @GetMapping("/user/delete/{id}")
    public String deleteUser(@PathVariable("id") int id,
                             RedirectAttributes redirectAttributes) {

        try {
            // Optional: Get user name before deletion for success message
            UserResponseDto user = userDao.getById(id);
            boolean deleted = userDao.deleteUser(id);

            if (deleted) {
                redirectAttributes.addFlashAttribute("successMessage",
                        "User '" + user.getName() + "' deleted successfully!");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage",
                        "User not found with ID: " + id);
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Error deleting user: " + e.getMessage());
        }

        return "redirect:/web/home";
    }

    // ==================== VIEW USER DETAILS ====================
    @GetMapping("/user/view/{id}")
    public String viewUser(@PathVariable("id") int id, Model model,
                           RedirectAttributes redirectAttributes) {

        try {
            UserResponseDto user = userDao.getById(id);
            if (user == null) {
                redirectAttributes.addFlashAttribute("errorMessage",
                        "User not found with ID: " + id);
                return "redirect:/web/home";
            }

            model.addAttribute("user", user);
            model.addAttribute("pageTitle", "User Details: " + user.getName());
            return "user-details";  // user-details.html
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Error fetching user: " + e.getMessage());
            return "redirect:/web/home";
        }
    }
}