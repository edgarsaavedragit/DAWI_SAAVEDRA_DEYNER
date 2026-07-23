package com.cibertec.DAWI_T1_SAAVEDRA_DEYNER.services;

import com.cibertec.DAWI_T1_SAAVEDRA_DEYNER.models.Trabajador;
import java.util.List;

public interface ITrabajadorService {
    List<Trabajador> getAllTrabajadores();
    Trabajador getTrabajadorById(Long id);
    Trabajador saveTrabajador(Trabajador trabajador);
    void deleteTrabajador(Long id);
    Trabajador updateTrabajador(Long id, Trabajador trabajador);
}