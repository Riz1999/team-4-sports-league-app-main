package com.creditsafe.sportsleague.sports_league.contactUsService;
import com.creditsafe.sportsleague.sports_league.contactUs.ContactUs;
import com.creditsafe.sportsleague.sports_league.contactUsRepository.ContactUsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class ContactUsService {
    private final ContactUsRepository contactUsRepository;

    @Autowired
    public ContactUsService(ContactUsRepository contactUsRepository) {
        this.contactUsRepository = contactUsRepository;
    }

    public ContactUs saveContact(ContactUs contactUs) {
        return contactUsRepository.save(contactUs);
    }


    public List<ContactUs> getAllContacts() {
        return contactUsRepository.findAll();
    }
    public void deleteContactById(int id) {
        contactUsRepository.deleteById(id);
    }
    public Page<ContactUs> getPaginatedContacts(Pageable pageable) {
        return contactUsRepository.findAll(pageable);
    }
    public void markAsResolved(int id) {
        ContactUs message = contactUsRepository.findById(id).orElseThrow(() -> new RuntimeException("Message not found"));
        message.setStatus("Resolved");
        contactUsRepository.save(message);
    }
    public void unresolveMessage(int id) {
        ContactUs message = contactUsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        message.setStatus("Unresolved");
        contactUsRepository.save(message);
    }



}
