# Notification Service

## Visão Geral
Serviço responsável por enviar notificações **SMS** e **PUSH** aos pacientes.  
Garante comunicação clara sobre posição, chamadas e atualizações da fila.

## Funcionalidade
- Envio manual de notificações.
- Notificação automática em eventos de fila.
- Histórico de notificações por paciente.

## Arquitetura
- Clean Architecture / Hexagonal.
- RabbitMQ para eventos assíncronos.
- PostgreSQL para histórico.
- Exposição de APIs REST com Swagger/OpenAPI.

## Endpoints
- `POST /api/v1/notifications/send` - envia notificação manual.
- `GET /api/v1/notifications/history/{cpf}` - histórico por CPF.

## Mensageria
- Consome eventos `queue.updated` do `queue-service`.

## Banco de Dados
- Tabela: `notifications`.

## Execução
```bash
mvn clean install

```

## Testes
- Testes unitários para envio PUSH e SMS.
- Testes de integração com banco.
- Cobertura garantida com JaCoCo.

## Próximos Passos
- Integração com gateway oficial do SUS.
- Suporte a notificações por e-mail.
