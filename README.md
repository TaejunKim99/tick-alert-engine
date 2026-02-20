erDiagram
  USERS ||--o{ ALERT_RULES : has
  USERS ||--o{ ALERTS : receives
  ALERT_RULES ||--o{ ALERTS : triggers

  USERS {
    bigint id PK
    varchar email "UNIQUE"
    timestamptz created_at
  }

  ALERT_RULES {
    bigint id PK
    bigint user_id FK
    varchar symbol
    varchar rule_type
    numeric threshold
    int cooldown_seconds
    boolean is_active
    timestamptz created_at
  }

  ALERTS {
    bigint id PK
    bigint user_id FK
    bigint rule_id FK
    varchar symbol
    numeric triggered_value
    text message
    varchar status
    timestamptz created_at
  }

  MARKET_TICKS {
    bigint id PK
    varchar symbol
    numeric price
    numeric change_rate
    bigint volume
    timestamptz ts
  }
