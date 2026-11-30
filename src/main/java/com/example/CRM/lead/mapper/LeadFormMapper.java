package com.example.CRM.lead.mapper;

import com.example.CRM.lead.entity.Lead;
import com.example.CRM.lead.web.LeadForm;
import org.springframework.stereotype.Component;

@Component
public class LeadFormMapper {
    public LeadForm toForm(Lead lead) {
        LeadForm form = new LeadForm();
        form.setFirstName(lead.getFirstName());
        form.setLastName(lead.getLastName());
        form.setCompanyName(lead.getCompanyName());
        form.setEmail(lead.getEmail());
        form.setPhone(lead.getPhone());
        form.setSource(lead.getSource());
        form.setStatus(lead.getStatus());
        form.setNotes(lead.getNotes());
        form.setAssignedToId(lead.getAssignedTo() == null ? null : lead.getAssignedTo().getId());
        return form;
    }
}
