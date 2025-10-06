package com.example.announcements.controller;

import com.example.announcements.entity.Announcement;
import com.example.announcements.service.impl.AnnouncementServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/announcements")
public class AnnouncementController {

    @Autowired
    private AnnouncementServiceImpl announcementService;

    @GetMapping
    public String getAllActiveAnnouncements(Model model) {
        List<Announcement> announcementList = announcementService.getAllActiveAnnouncements();
        model.addAttribute("announcements", announcementList);
        return "announcements/list";
    }

        @GetMapping("/admin")
    public String getAdminPanel(Model model) {
        List<Announcement> announcements = announcementService.getAllActiveAnnouncements();
        model.addAttribute("announcements", announcements);
        return "announcements/admin";
    }
//    @GetMapping("/admin")
//    public String getAdminPanel(Model model) {
//        model.addAttribute("title", "Admin Panel");
//        model.addAttribute("announcements", announcementService.getAllActiveAnnouncements());
//        return "announcements/admin";
//    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("announcement", new Announcement());
        return "announcements/create";
    }

    @PostMapping
    public String createAnnouncement(@ModelAttribute Announcement announcement) {
        announcementService.createAnnouncement(announcement);
        return "redirect:/announcements/admin";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("announcement", announcementService.getAnnouncementById(id).orElseThrow());
        return "announcements/edit";
    }

    @PostMapping("/update/{id}")
    public String updateAnnouncement(@PathVariable Long id, @ModelAttribute Announcement announcement) {
        announcementService.update(id, announcement);
        return "redirect:/announcements/admin";

    }

    @GetMapping("/delete/{id}")
    public String deleteAnnouncement(@PathVariable Long id) {
        announcementService.deleteAnnouncement(id);
        return "redirect:/announcements/admin";
    }
}
