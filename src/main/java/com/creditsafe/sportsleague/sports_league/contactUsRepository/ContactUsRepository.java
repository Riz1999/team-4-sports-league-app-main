package com.creditsafe.sportsleague.sports_league.contactUsRepository;
import com.creditsafe.sportsleague.sports_league.contactUs.ContactUs;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;




@Repository
public interface ContactUsRepository extends JpaRepository<ContactUs, Integer> {


}
