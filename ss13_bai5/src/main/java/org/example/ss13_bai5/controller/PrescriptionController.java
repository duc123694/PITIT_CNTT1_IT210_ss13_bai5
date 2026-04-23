package org.example.ss13_bai5.controller;

import org.example.ss13_bai5.model.Prescription;
import org.example.ss13_bai5.model.PrescriptionDetail;
import org.example.ss13_bai5.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {
    @Autowired
    private PrescriptionService service;

    @GetMapping
    public String list(@RequestParam(value = "search", required = false) String search, Model model) {
        List<Prescription> list = (search != null) ? service.searchByPatient(search) : service.getAll();
        model.addAttribute("list", list);
        return "prescription-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        Prescription p = new Prescription();
        for(int i=0; i<3; i++) p.getDetails().add(new PrescriptionDetail());
        model.addAttribute("prescription", p);
        return "prescription-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("prescription") Prescription p, RedirectAttributes ra) {
        for (PrescriptionDetail d : p.getDetails()) {
            if (d.getQuantity() != null && d.getQuantity() < 0) {
                ra.addFlashAttribute("error", "Số lượng thuốc không được âm!");
                return "redirect:/prescriptions/add";
            }
        }
        service.createPrescription(p);
        return "redirect:/prescriptions";
    }
}