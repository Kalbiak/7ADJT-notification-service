package br.com.hackathon.notificationservice.adapters.in.web;

import br.com.hackathon.notificationservice.adapters.in.web.dto.ManualNotificationRequest;
import br.com.hackathon.notificationservice.adapters.in.web.response.ApiResponse;
import br.com.hackathon.notificationservice.application.port.in.ListHistoryUseCase;
import br.com.hackathon.notificationservice.application.port.in.SendManualNotificationUseCase;
import br.com.hackathon.notificationservice.domain.Notification;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
@Tag(name = "Notifications", description = "Envio manual e histórico")
public class NotificationController {

    private final SendManualNotificationUseCase manualUC;
    private final ListHistoryUseCase historyUC;

    @Operation(summary = "Enviar notificação manual")
    @PostMapping("/send")
    public ResponseEntity<ApiResponse<Void>> send(@Valid @RequestBody ManualNotificationRequest req) {
        manualUC.send(req.cpf(), req.type(), req.title(), req.message(), req.channel());
        return ResponseEntity.ok(new ApiResponse<>("Enviado", null));
    }

    @Operation(summary = "Histórico por CPF")
    @GetMapping("/history/{cpf}")
    public ResponseEntity<ApiResponse<List<Notification>>> history(@PathVariable String cpf) {
        return ResponseEntity.ok(new ApiResponse<>("OK", historyUC.listByCpf(cpf)));
    }
}
