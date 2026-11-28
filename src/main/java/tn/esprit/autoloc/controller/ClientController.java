package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IclientService;
import tn.esprit.autoloc.web.dto.ClientDTO;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/clients")
public class ClientController {
    private final IclientService ic;
    @PostMapping("/addClient")
    public ClientDTO addClient(@RequestBody ClientDTO client)
    {
        return ic.addClient(client);
    }
    @GetMapping("/getClients")
    public List<ClientDTO> getAllClients()
    {
        return ic.retrieveAllClients();
    }
    @GetMapping("/getClientId/{idc}")
    public ClientDTO getclientbyid(@PathVariable long idc)
    {
        return ic.retrieveClient(idc);
    }

    @DeleteMapping("/deleteClient/{idcc}")
    public void deleteClient(@PathVariable long idcc)
    {
        ic.removeClient(idcc);
    }

    @PutMapping("/updateClient")
    public ClientDTO updateClient (@RequestBody ClientDTO client)
    {
        return ic.updateClient(client);
    }



}
