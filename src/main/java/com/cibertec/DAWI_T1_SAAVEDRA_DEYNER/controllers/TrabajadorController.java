package com.cibertec.DAWI_T1_SAAVEDRA_DEYNER.controllers;

import com.cibertec.DAWI_T1_SAAVEDRA_DEYNER.models.Trabajador;
import com.cibertec.DAWI_T1_SAAVEDRA_DEYNER.services.ITrabajadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/trabajador")
public class TrabajadorController {

    private final ITrabajadorService iTrabajadorService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("trabajadores", iTrabajadorService.getAllTrabajadores());
        return "listadoApellido";
    }

    @GetMapping("/formulario")
    public String formulario(Model model) {
        model.addAttribute("trabajador", new Trabajador());
        model.addAttribute("ruta", "/trabajador/guardar");
        return "registroApellido";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Trabajador trabajador) {
        iTrabajadorService.saveTrabajador(trabajador);
        return "redirect:/trabajador";
    }

    @GetMapping("/formulario/{id}")
    public String formulario(@PathVariable("id") Long id, Model model) {
        model.addAttribute("trabajador", iTrabajadorService.getTrabajadorById(id));
        model.addAttribute("ruta", "/trabajador/actualizar/" + id);
        return "registroApellido";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable("id") Long id, @ModelAttribute Trabajador trabajador) {
        iTrabajadorService.updateTrabajador(id, trabajador);
        return "redirect:/trabajador";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        iTrabajadorService.deleteTrabajador(id);
        return "redirect:/trabajador";
    }
}