package com.hachi.api.Mapper;

import com.hachi.api.Entity.CompraDashboard;
import com.hachi.api.DTO.CompraDashboardRespostaDTO;
import com.hachi.api.Entity.FeedbackDashboard;
import com.hachi.api.DTO.FeedbackDashboardRespostaDTO;
import com.hachi.api.Entity.TicketDiarioDashboard;
import com.hachi.api.DTO.TicketDiarioDashboardRespostaDTO;
import com.hachi.api.Entity.NovoClienteDashboard;
import com.hachi.api.DTO.NovoClienteDashboardRespostaDTO;
import com.hachi.api.Entity.CartaoConcluidoDashboard;
import com.hachi.api.DTO.CartaoConcluidoDashboardRespostaDTO;
import com.hachi.api.Entity.FrequenciaClienteDashboard;
import com.hachi.api.DTO.FrequenciaClienteDashboardRespostaDTO;
import com.hachi.api.Entity.OrigemClienteDashboard;
import com.hachi.api.DTO.OrigemClienteDashboardRespostaDTO;
import com.hachi.api.Entity.HorarioVisitaDashboard;
import com.hachi.api.DTO.HorarioVisitaDashboardRespostaDTO;
import com.hachi.api.Entity.PerfilClienteDashboard;
import com.hachi.api.DTO.PerfilClienteDashboardRespostaDTO;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DashboardMapper {

    public CompraDashboardRespostaDTO paraCompra(CompraDashboard entidade) {
        return new CompraDashboardRespostaDTO(entidade.getIdResgate(), entidade.getIdUsuario(), entidade.getNomeCliente(), entidade.getIdCodigo(), entidade.getValor(), entidade.getDataHora(), entidade.getDataCompra(), entidade.getDiaSemana(), entidade.getHora());
    }

    public List<CompraDashboardRespostaDTO> paraCompraLista(List<CompraDashboard> entidades) {
        return entidades.stream().map(this::paraCompra).toList();
    }

    public FeedbackDashboardRespostaDTO paraFeedback(FeedbackDashboard entidade) {
        return new FeedbackDashboardRespostaDTO(entidade.getIdFeedback(), entidade.getNota(), entidade.getComentario(), entidade.getDataHora(), entidade.getIdUsuario(), entidade.getNomeCliente());
    }

    public List<FeedbackDashboardRespostaDTO> paraFeedbackLista(List<FeedbackDashboard> entidades) {
        return entidades.stream().map(this::paraFeedback).toList();
    }

    public TicketDiarioDashboardRespostaDTO paraTicketDiario(TicketDiarioDashboard entidade) {
        return new TicketDiarioDashboardRespostaDTO(entidade.getDataCompra(), entidade.getQuantidadeCompras(), entidade.getTicketMedio(), entidade.getValorTotal());
    }

    public List<TicketDiarioDashboardRespostaDTO> paraTicketDiarioLista(List<TicketDiarioDashboard> entidades) {
        return entidades.stream().map(this::paraTicketDiario).toList();
    }

    public NovoClienteDashboardRespostaDTO paraNovoCliente(NovoClienteDashboard entidade) {
        return new NovoClienteDashboardRespostaDTO(entidade.getIdUsuario(), entidade.getNome(), entidade.getCriadoEm(), entidade.getDtNasc(), entidade.getCidade(), entidade.getRegiao());
    }

    public List<NovoClienteDashboardRespostaDTO> paraNovoClienteLista(List<NovoClienteDashboard> entidades) {
        return entidades.stream().map(this::paraNovoCliente).toList();
    }

    public CartaoConcluidoDashboardRespostaDTO paraCartaoConcluido(CartaoConcluidoDashboard entidade) {
        return new CartaoConcluidoDashboardRespostaDTO(entidade.getIdConclusao(), entidade.getIdUsuario(), entidade.getNomeCliente(), entidade.getDataConclusao());
    }

    public List<CartaoConcluidoDashboardRespostaDTO> paraCartaoConcluidoLista(List<CartaoConcluidoDashboard> entidades) {
        return entidades.stream().map(this::paraCartaoConcluido).toList();
    }

    public FrequenciaClienteDashboardRespostaDTO paraFrequenciaCliente(FrequenciaClienteDashboard entidade) {
        return new FrequenciaClienteDashboardRespostaDTO(entidade.getIdUsuario(), entidade.getNomeCliente(), entidade.getQuantidadeVisitas(), entidade.getPrimeiraVisita(), entidade.getUltimaVisita());
    }

    public List<FrequenciaClienteDashboardRespostaDTO> paraFrequenciaClienteLista(List<FrequenciaClienteDashboard> entidades) {
        return entidades.stream().map(this::paraFrequenciaCliente).toList();
    }

    public OrigemClienteDashboardRespostaDTO paraOrigemCliente(OrigemClienteDashboard entidade) {
        return new OrigemClienteDashboardRespostaDTO(entidade.getLocalidade(), entidade.getQuantidadeClientes());
    }

    public List<OrigemClienteDashboardRespostaDTO> paraOrigemClienteLista(List<OrigemClienteDashboard> entidades) {
        return entidades.stream().map(this::paraOrigemCliente).toList();
    }

    public HorarioVisitaDashboardRespostaDTO paraHorarioVisita(HorarioVisitaDashboard entidade) {
        return new HorarioVisitaDashboardRespostaDTO(entidade.getDiaSemana(), entidade.getNomeDia(), entidade.getHora(), entidade.getQuantidadeVisitas());
    }

    public List<HorarioVisitaDashboardRespostaDTO> paraHorarioVisitaLista(List<HorarioVisitaDashboard> entidades) {
        return entidades.stream().map(this::paraHorarioVisita).toList();
    }

    public PerfilClienteDashboardRespostaDTO paraPerfilCliente(PerfilClienteDashboard entidade) {
        return new PerfilClienteDashboardRespostaDTO(entidade.getIdUsuario(), entidade.getNome(), entidade.getTelefone(), entidade.getIdade(), entidade.getCidade(), entidade.getRegiao(), entidade.getQuantidadeVisitas(), entidade.getValorTotalGasto(), entidade.getTicketMedio(), entidade.getUltimaCompra());
    }

    public List<PerfilClienteDashboardRespostaDTO> paraPerfilClienteLista(List<PerfilClienteDashboard> entidades) {
        return entidades.stream().map(this::paraPerfilCliente).toList();
    }
}
