package com.proyecto.android;

import com.proyecto.controlador.ControladorAccionSostenible;
import com.proyecto.controlador.ControladorActividad;
import com.proyecto.controlador.ControladorHidratacion;
import com.proyecto.modelo.AccionSostenible;
import com.proyecto.modelo.Actividad;
import com.proyecto.modelo.Prioridad;
import com.proyecto.modelo.Sesion;
import com.proyecto.modelo.SesionPomodoro;
import com.proyecto.modelo.Tipo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public final class AndroidDemoData {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private AndroidDemoData() {
    }

    public static SampleState createSampleState() {
        ControladorActividad controladorActividad = new ControladorActividad();
        ControladorHidratacion controladorHidratacion = new ControladorHidratacion();
        ControladorAccionSostenible controladorSostenible = new ControladorAccionSostenible(LocalDate.now());

        controladorActividad.crearActividadPer(
                "Cita Médica",
                "Revisión resultados exámenes",
                "30/11/2025",
                Prioridad.ALTA,
                30,
                Tipo.PERSONAL,
                "Hospital Ceibos IESS"
        );

        controladorActividad.crearActividadAc(
                "Proyecto POO",
                "Avance 2",
                "30/11/2025",
                Prioridad.ALTA,
                250,
                Tipo.PROYECTO,
                "POO"
        );
        controladorActividad.buscarPorId(2).setAvance(70);
        Sesion pomodoro1 = new SesionPomodoro(4, "15/11/2025");
        controladorActividad.buscarPorId(2).getSesiones().add(pomodoro1);
        Sesion pomodoro2 = new SesionPomodoro(3, "18/11/2025");
        controladorActividad.buscarPorId(2).getSesiones().add(pomodoro2);

        controladorActividad.crearActividadAc(
                "Tarea #2",
                "Tarea de 45 problemas",
                "03/12/2025",
                Prioridad.MEDIA,
                240,
                Tipo.TAREA,
                "CV"
        );

        controladorActividad.crearActividadAc(
                "Taller Sumativo",
                "TS Acumulativo",
                "10/12/2025",
                Prioridad.ALTA,
                90,
                Tipo.EXAMEN,
                "AL"
        );

        controladorHidratacion.registrarIngesta(LocalTime.of(16, 0), 400);
        controladorHidratacion.registrarIngesta(LocalTime.of(19, 45), 350);

        controladorSostenible.registrarAccionSostenible(
                LocalDate.of(2025, 11, 23),
                1,
                "Uso de transporte público",
                10
        );
        controladorSostenible.registrarAccionSostenible(
                LocalDate.of(2025, 11, 24),
                2,
                "Reciclar plástico",
                8
        );

        return new SampleState(controladorActividad, controladorHidratacion, controladorSostenible);
    }

    public static void agregarIngestaRapida(ControladorHidratacion controladorHidratacion) {
        controladorHidratacion.registrarIngesta(LocalTime.now(), 250);
    }

    public static void agregarAccionRapida(ControladorAccionSostenible controladorSostenible) {
        List<AccionSostenible> acciones = controladorSostenible.listarAcciones();
        int siguienteId = acciones.size() + 1;
        controladorSostenible.crearYAgregarAccion(siguienteId, "Acción rápida", 5);
    }

    public static String formatearActividades(ControladorActividad controladorActividad) {
        StringBuilder sb = new StringBuilder();
        for (Actividad actividad : controladorActividad.getList()) {
            sb.append("#").append(actividad.getId())
                    .append(" · ").append(actividad.getNombre())
                    .append("\n")
                    .append("Tipo: ").append(actividad.getTipo())
                    .append(" | Prioridad: ").append(actividad.getPrioridad())
                    .append(" | Avance: ").append(actividad.getAvance()).append("%\n")
                    .append("Vence: ").append(actividad.getFechaVencimiento())
                    .append(" | Tiempo: ").append(actividad.getMinsEstimados()).append(" min\n")
                    .append("Sesiones: ").append(actividad.getSesiones().size())
                    .append("\n\n");
        }
        return sb.toString().trim();
    }

    public static String formatearHidratacion(ControladorHidratacion controladorHidratacion) {
        StringBuilder sb = new StringBuilder();
        sb.append("Meta diaria: ").append((int) controladorHidratacion.getMetaDiaria()).append(" ml\n")
                .append("Progreso: ").append(controladorHidratacion.progreso()).append("\n\n")
                .append("Registros:\n");

        controladorHidratacion.getRegistros().forEach(registro -> sb.append("• ")
                .append(registro.getHora().format(TIME_FORMATTER))
                .append(" - ")
                .append((int) registro.getCantidadMl())
                .append(" ml\n"));

        return sb.toString().trim();
    }

    public static String formatearSostenibilidad(ControladorAccionSostenible controladorSostenible) {
        StringBuilder sb = new StringBuilder();
        sb.append(controladorSostenible.resumenDelDia()).append("\n\n");
        controladorSostenible.listarAcciones().forEach(accion -> sb.append("• ")
                .append(accion.getDescripcion())
                .append(" (")
                .append(accion.getPuntos())
                .append(" pts)\n"));
        return sb.toString().trim();
    }

    public static class SampleState {
        private final ControladorActividad controladorActividad;
        private final ControladorHidratacion controladorHidratacion;
        private final ControladorAccionSostenible controladorSostenible;

        public SampleState(ControladorActividad controladorActividad,
                           ControladorHidratacion controladorHidratacion,
                           ControladorAccionSostenible controladorSostenible) {
            this.controladorActividad = controladorActividad;
            this.controladorHidratacion = controladorHidratacion;
            this.controladorSostenible = controladorSostenible;
        }

        public ControladorActividad getControladorActividad() {
            return controladorActividad;
        }

        public ControladorHidratacion getControladorHidratacion() {
            return controladorHidratacion;
        }

        public ControladorAccionSostenible getControladorSostenible() {
            return controladorSostenible;
        }
    }
}
