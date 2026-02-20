```mermaid
erDiagram
  USERS ||--o{ ALERT_RULES : has
  USERS ||--o{ ALERTS : receives
  ALERT_RULES ||--o{ ALERTS : triggers

  USERS {
    BIGINT id PK
    VARCHAR email "UNIQUE"
    TIMESTAMPTZ created_at
  }

  ALERT_RULES {
    BIGINT id PK
    BIGINT user_id FK
    VARCHAR symbol
    VARCHAR rule_type
    NUMERIC threshold
    INT cooldown_seconds
    BOOLEAN is_active
    TIMESTAMPTZ created_at
  }

  ALERTS {
    BIGINT id PK
    BIGINT user_id FK
    BIGINT rule_id FK
    VARCHAR symbol
    NUMERIC triggered_value
    TEXT message
    VARCHAR status
    TIMESTAMPTZ created_at
  }
```
