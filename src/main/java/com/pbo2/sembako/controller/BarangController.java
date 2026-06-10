package com.pbo2.sembako.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.pbo2.sembako.model.Barang;
import com.pbo2.sembako.service.BarangService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/barang")
public class BarangController {

    private final BarangService barangService;

    public BarangController(BarangService barangService) {
        this.barangService = barangService;
    }

    private boolean belumLogin(HttpSession session) {
        return session.getAttribute("loggedInUser") == null;
    }

    @GetMapping
    public String index(HttpSession session, Model model) {
        if (belumLogin(session)) {
            return "redirect:/";
        }

        model.addAttribute("listBarang", barangService.getAllBarang());
        return "barang/index";
    }

    @GetMapping("/tambah")
    public String tambahForm(HttpSession session, Model model) {
        if (belumLogin(session)) {
            return "redirect:/";
        }

        model.addAttribute("barang", new Barang());
        model.addAttribute("mode", "tambah");
        return "barang/form";
    }

    @PostMapping("/simpan")
    public String simpan(@ModelAttribute Barang barang, RedirectAttributes redirectAttributes) {
        barangService.tambahBarang(barang);
        redirectAttributes.addFlashAttribute("successMessage", "Data barang berhasil ditambahkan!");
        return "redirect:/barang";
    }

    @GetMapping("/edit/{id}")
    public String editForm(
            @PathVariable int id,
            HttpSession session,
            Model model) {

        if (belumLogin(session)) {
            return "redirect:/";
        }
        Barang barang = barangService.getBarangById(id);

        model.addAttribute("barang", barang);
        model.addAttribute("mode", "edit");
        return "barang/form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Barang barang, RedirectAttributes redirectAttributes) {
        barangService.updateBarang(barang);
        redirectAttributes.addFlashAttribute("successMessage", "Data barang berhasil diperbarui!");
        return "redirect:/barang";
    }

    @GetMapping("/hapus/{id}")
    public String hapus(@PathVariable int id, RedirectAttributes redirectAttributes) {
        barangService.hapusBarang(id);
        redirectAttributes.addFlashAttribute("successMessage", "Data barang berhasil dihapus!");
        return "redirect:/barang";
    }
}