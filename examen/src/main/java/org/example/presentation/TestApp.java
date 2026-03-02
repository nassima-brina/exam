package org.example.presentation;

import org.example.entites.*;
import org.example.services.*;

import java.util.Date;
import java.util.List;

public class TestApp {
    public static void main(String[] args) {

        ClientService clientService = new ClientService();
        ContratService contratService = new ContratService();
        AssuranceService assuranceService = new AssuranceService();

        Client client1 = new Client("123", "Dupont", "Jean", "doupton@email" ,"0674367898");
        ClientService.create(client1);



    }
