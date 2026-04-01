package com.douaa.accessoires.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.douaa.accessoires.entities.Accessoire;
import com.douaa.accessoires.service.AccessoireService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AccessoireRESTController {

    @Autowired
    AccessoireService accessoireService;

    // GET all
    @RequestMapping(method = RequestMethod.GET)
    public List<Accessoire> getAllAccessoires() {
        return accessoireService.getAllAccessoires();
    }

    // GET by id
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Accessoire getAccessoireById(@PathVariable("id") Long id) {
        return accessoireService.getAccessoire(id);
    }

    // POST
    @RequestMapping(method = RequestMethod.POST)
    public Accessoire createAccessoire(@RequestBody Accessoire accessoire) {
        return accessoireService.saveAccessoire(accessoire);
    }

    // PUT
    @RequestMapping(method = RequestMethod.PUT)
    public Accessoire updateAccessoire(@RequestBody Accessoire accessoire) {
        return accessoireService.updateAccessoire(accessoire);
    }

    // DELETE
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteAccessoire(@PathVariable("id") Long id) {
        accessoireService.deleteAccessoireById(id);
    }

    // GET by couleur
    @RequestMapping(value = "/acccoul/{idCoul}", method = RequestMethod.GET)
    public List<Accessoire> getAccessoiresByCoulId(@PathVariable("idCoul") Long idCoul) {
        return accessoireService.findByCouleurIdCoul(idCoul);
    }
}