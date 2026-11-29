package com.hachi.api.Repository;

import com.hachi.api.Entity.TicketDiarioDashboard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketDiarioDashboardRepository extends JpaRepository<TicketDiarioDashboard, LocalDate> {
}
