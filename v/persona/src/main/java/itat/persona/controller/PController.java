package itat.persona.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import itat.persona.model.Persona;

@Controller

public class PController {

    private List<Persona> personas = new ArrayList<>();

    public PController(){
    personas.add(new Persona("Juan","Pérez",19));
    personas.add(new Persona("Maria","Gonzales",30));  

}
@GetMapping("/")
public String home(){
    return "home";
}
@GetMapping("/personas")
public String mostrarFormularioYLista(Model model){
    model.addAttribute("persona", new Persona());
    model.addAttribute("personas", personas);
    return "crud-persona";
}
@PostMapping("/guardar")
public String guardarPersona(Persona persona) {
    personas.add(persona);
    return "redirect:/personas";
}
}