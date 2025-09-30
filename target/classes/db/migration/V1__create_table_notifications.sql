CREATE TABLE IF NOT EXISTS notifications (
  id           BIGSERIAL PRIMARY KEY,
  cpf          VARCHAR(32)  NOT NULL,
  type         VARCHAR(30)  NOT NULL,
  title        VARCHAR(120) NOT NULL,
  message      VARCHAR(1000) NOT NULL,
  channel      VARCHAR(10)  NOT NULL,
  created_at   TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
  delivered    BOOLEAN      NOT NULL DEFAULT FALSE
);

CREATE INDEX IF NOT EXISTS idx_notifications_cpf_created
  ON notifications (cpf, created_at DESC);
