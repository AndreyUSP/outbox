CREATE TABLE user_account (
  user_id varchar(100) PRIMARY KEY,
  balance numeric(18,2) NOT NULL
);

CREATE TABLE money_transfer (
  id bigserial PRIMARY KEY,
  from_user varchar(100) NOT NULL,
  to_user varchar(100) NOT NULL,
  amount numeric(18,2) NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE outbox (
  id uuid PRIMARY KEY,
  aggregate_type varchar(100) NOT NULL,
  aggregate_id varchar(100) NOT NULL,
  event_type varchar(100) NOT NULL,
  payload text NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now(),
  processed boolean DEFAULT false,
  processed_at timestamptz
);

CREATE INDEX idx_outbox_processed_created ON outbox (processed, created_at);
