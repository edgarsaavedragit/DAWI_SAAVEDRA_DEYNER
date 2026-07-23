package com.cibertec.DAWI_T1_SAAVEDRA_DEYNER.services.implementations;

import com.cibertec.DAWI_T1_SAAVEDRA_DEYNER.models.Trabajador;
import com.cibertec.DAWI_T1_SAAVEDRA_DEYNER.services.ITrabajadorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TrabajadorService implements ITrabajadorService {

    private final List<Trabajador> trabajadores = new ArrayList<>(List.of(
            Trabajador.builder().id(1L).nombres("Juan").apellidos("Pérez Gómez").cargo("Desarrollador").salario(2500.0).estado("Activo").build(),
            Trabajador.builder().id(2L).nombres("María").apellidos("López Torres").cargo("Diseñadora UX").salario(2300.0).estado("Activo").build(),
            Trabajador.builder().id(3L).nombres("Carlos").apellidos("Ramírez Ruiz").cargo("Analista QA").salario(2100.0).estado("Inactivo").build(),
            Trabajador.builder().id(4L).nombres("Ana").apellidos("Martínez Silva").cargo("Jefe de Proyecto").salario(4500.0).estado("Activo").build(),
            Trabajador.builder().id(5L).nombres("Luis").apellidos("Gonzales Castro").cargo("Soporte TI").salario(1800.0).estado("Inactivo").build()
    ));

    private final AtomicLong counter = new AtomicLong(6);

    @Override
    public List<Trabajador> getAllTrabajadores() {
        return trabajadores;
    }

    @Override
    public Trabajador getTrabajadorById(Long id) {
        for (Trabajador tra : trabajadores) {
            if (tra.getId().equals(id)) {
                return tra;
            }
        }
        return null;
    }

    @Override
    public Trabajador saveTrabajador(Trabajador trabajador) {
        trabajador.setId(counter.getAndIncrement());
        trabajadores.add(trabajador);
        return trabajador;
    }

    @Override
    public void deleteTrabajador(Long id) {
        trabajadores.removeIf(trabajador -> trabajador.getId().equals(id));
    }

    @Override
    public Trabajador updateTrabajador(Long id, Trabajador trabajadorActualizado) {
        for (Trabajador trabajador : trabajadores) {
            if (trabajador.getId().equals(id)) {
                trabajador.setNombres(trabajadorActualizado.getNombres());
                trabajador.setApellidos(trabajadorActualizado.getApellidos());
                trabajador.setCargo(trabajadorActualizado.getCargo());
                trabajador.setSalario(trabajadorActualizado.getSalario());
                trabajador.setEstado(trabajadorActualizado.getEstado());
                break;
            }
        }
        return trabajadorActualizado;
    }
}