package com.example.announcements.service.impl;

import com.example.announcements.entity.Announcement;
import com.example.announcements.repository.AnnouncementRepository;
import com.example.announcements.service.AnnouncementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AnnouncementServiceImpl implements AnnouncementService {

    @Autowired
    private AnnouncementRepository announcementRepository;

    @Override
    public List<Announcement> getAllActiveAnnouncements() {
//        return announcementRepository.findAll();
        return announcementRepository.findByIsActiveTrueOrderByCreatedAtDesc();
    }

    @Override
    public void createAnnouncement(Announcement announcement) {
        announcement.setCreatedAt(LocalDateTime.now());
        announcementRepository.save(announcement);
    }


    @Override
    public Announcement update(Long id, Announcement announcementDetails) {
        return announcementRepository.findById(id)
                .map(
                        announcement -> {
                            announcement.setTitle(announcementDetails.getTitle());
                            announcement.setContent(announcementDetails.getContent());
                            announcement.setActive(announcementDetails.isActive());
                            announcement.setExpirationDate(announcementDetails.getExpirationDate());
                            return announcementRepository.save(announcement);
                        }
                )
                .orElseGet(() -> {
                    announcementDetails.setId(id);
                    return announcementRepository.save(announcementDetails);
                });
    }

    @Override
    public Optional<Announcement> getAnnouncementById(Long id) {
       return announcementRepository.findById(id);
    }

    @Override
    public void deleteAnnouncement(Long id) {
        announcementRepository.deleteById(id);
    }
}
