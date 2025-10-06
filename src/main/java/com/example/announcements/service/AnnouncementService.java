package com.example.announcements.service;

import com.example.announcements.entity.Announcement;
import org.springframework.ui.Model;

import java.util.List;
import java.util.Optional;

public interface AnnouncementService {
    List<Announcement> getAllActiveAnnouncements();

    void createAnnouncement(Announcement announcement);

    void deleteAnnouncement(Long id);

    Announcement update(Long id, Announcement announcementDetails);

    Optional<Announcement> getAnnouncementById(Long id);
}
