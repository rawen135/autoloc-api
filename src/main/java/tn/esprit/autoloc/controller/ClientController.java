package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IclientService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/clients")
public class ClientController {
    private final IclientService ic;
    @PostMapping("/addClient")
    public Client addClient(@RequestBody Client c)
    {

        return ic.addClient(c);
    }
    @GetMapping("/getClients")
    public List<Client> getAllClients()
    {
        return ic.retrieveAllClients();
    }
    @GetMapping("/getClientId/{idc}")
    public Client getclientbyid(@PathVariable long idc)
    {
        return ic.retrieveClient(idc);
    }

    @DeleteMapping("/deleteClient/{idcc}")
    public void deleteClient(@PathVariable long idcc)
    {
        ic.removeClient(idcc);
    }

    @PutMapping("/updateClient")
    public Client updateClient (@RequestBody Client c)
    {
        return ic.updateClient(c);
    }



}
