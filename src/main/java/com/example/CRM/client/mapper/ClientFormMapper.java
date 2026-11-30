package com.example.CRM.client.mapper;

import com.example.CRM.client.entity.Client;
import com.example.CRM.client.web.ClientForm;
import org.springframework.stereotype.Component;

@Component
public class ClientFormMapper {
    public ClientForm toForm(Client client) {
        ClientForm form = new ClientForm();
        form.setClientType(client.getClientType());
        form.setFirstName(client.getFirstName());
        form.setLastName(client.getLastName());
        form.setCompanyName(client.getCompanyName());
        form.setDocumentNumber(client.getDocumentNumber());
        form.setEmail(client.getEmail());
        form.setPhone(client.getPhone());
        form.setAddress(client.getAddress());
        form.setActive(client.isActive());
        form.setAssignedToId(client.getAssignedTo() == null ? null : client.getAssignedTo().getId());
        return form;
    }
}
