package com.dbs.rental.controller;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import com.dbs.rental.model.Equipment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.dbs.rental.service.EquipmentService;
import com.dbs.rental.service.CategoryService;

@Controller
@RequestMapping("/equipment")
public class EquipmentController {

    private final EquipmentService equipmentService;
    private final CategoryService categoryService;   // ← add this


    public EquipmentController(EquipmentService equipmentService, CategoryService categoryService) {
        this.equipmentService = equipmentService;
        this.categoryService = categoryService;
    }
    @GetMapping
    public String listEquipment(Model model) {
        model.addAttribute("equipmentList", equipmentService.getAllEquipment());
        return "equipment";
    }

    // Show form to add new equipment
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("equipment", new Equipment());
        model.addAttribute("categories", categoryService.getAllCategories());  // ← add this
        return "equipment-form";
    }

    // Save new or updated equipment
    @PostMapping("/save")
    public String saveEquipment(@Valid @ModelAttribute("equipment") Equipment equipment,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            // We must add the categories again so the dropdown still works
            model.addAttribute("categories", categoryService.getAllCategories());
            return "equipment-form";
        }
        equipmentService.saveEquipment(equipment);
        return "redirect:/equipment";
    }

    // Show form to edit equipment
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Equipment equipment = equipmentService.getEquipmentById(id);
        model.addAttribute("equipment", equipment);
        model.addAttribute("categories", categoryService.getAllCategories());  // ← add this
        return "equipment-form";
    }

    // Delete equipment
    @GetMapping("/delete/{id}")
    public String deleteEquipment(@PathVariable Long id) {
        equipmentService.deleteEquipment(id);
        return "redirect:/equipment";
    }
}