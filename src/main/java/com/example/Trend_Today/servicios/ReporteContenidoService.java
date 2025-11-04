package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.ReporteContenidoEntity;
import com.example.Trend_Today.persistencia.repository.ReporteContenidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReporteContenidoService {

    private final ReporteContenidoRepository reporteContenidoRepository;

    public ReporteContenidoService(ReporteContenidoRepository reporteContenidoRepository) {
        this.reporteContenidoRepository = reporteContenidoRepository;
    }

    public List<ReporteContenidoEntity> verTodosLosReportesContenido() {
        return reporteContenidoRepository.findAll();
    }

    public ReporteContenidoEntity guardarReporteContenido(ReporteContenidoEntity reporteContenidoEntity) {
        return reporteContenidoRepository.save(reporteContenidoEntity);
    }
}
