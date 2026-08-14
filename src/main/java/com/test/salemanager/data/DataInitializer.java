package com.test.salemanager.data;

import com.test.salemanager.entity.Activities;
import com.test.salemanager.entity.SaleLead;
import com.test.salemanager.repository.ActivitiesRepository;
import com.test.salemanager.repository.SaleLeadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final SaleLeadRepository saleLeadRepository;
    private final ActivitiesRepository activityRepository;

    @Override
    public void run(String... args) {
        if (saleLeadRepository.count() == 0) {
            sampleData();
        }
    }

    private void sampleData() {
        SaleLead lead1 = new SaleLead();
        lead1.setCustomerName("John Smith");
        lead1.setEmail("smith@mail.com");
        lead1.setStatus("QUALIFIED");
        SaleLead savedLead1 = saleLeadRepository.save(lead1);

        Activities activity1 = new Activities();
        activity1.setNote("Sale lead 1 note 1");
        activity1.setTimestamp(LocalDateTime.now().minusDays(2));
        activity1.setSaleLead(savedLead1);
        activityRepository.save(activity1);

        Activities activity2 = new Activities();
        activity2.setNote("Sale lead 1 note 2");
        activity2.setTimestamp(LocalDateTime.now().minusDays(1));
        activity2.setSaleLead(savedLead1);
        activityRepository.save(activity2);

        SaleLead lead2 = new SaleLead();
        lead2.setCustomerName("Sarah Connor");
        lead2.setEmail("sarah@mail.com");
        lead2.setStatus("NEW");
        SaleLead savedLead2 = saleLeadRepository.save(lead2);

        Activities activity3 = new Activities();
        activity3.setNote("Sale lead 2 note 1");
        activity3.setTimestamp(LocalDateTime.now().minusHours(3));
        activity3.setSaleLead(savedLead2);
        activityRepository.save(activity3);

        SaleLead lead3 = new SaleLead();
        lead3.setCustomerName("David Lee");
        lead3.setEmail("david@mail.com");
        lead3.setStatus("REJECTED");
        saleLeadRepository.save(lead3);

        SaleLead lead4 = new SaleLead();
        lead4.setCustomerName("Logan Joe");
        lead4.setEmail("joe@mail.com");
        lead4.setStatus("NEW");
        SaleLead savedLead4 = saleLeadRepository.save(lead4);

        Activities activity4 = new Activities();
        activity4.setNote("Sale lead 4 note 1");
        activity4.setTimestamp(LocalDateTime.now().minusHours(4));
        activity4.setSaleLead(savedLead4);
        activityRepository.save(activity4);

        Activities activity5 = new Activities();
        activity5.setNote("Sale lead 4 note 2");
        activity5.setTimestamp(LocalDateTime.now().minusHours(5));
        activity5.setSaleLead(savedLead4);
        activityRepository.save(activity5);

        SaleLead lead5 = new SaleLead();
        lead5.setCustomerName("Dean Paul");
        lead5.setEmail("dean@mail.com");
        lead5.setStatus("QUALIFIED");
        SaleLead savedLead5 = saleLeadRepository.save(lead5);

        Activities activity6 = new Activities();
        activity6.setNote("Sale lead 5 note 1");
        activity6.setTimestamp(LocalDateTime.now().minusHours(6));
        activity6.setSaleLead(savedLead5);
        activityRepository.save(activity6);


    }
}
