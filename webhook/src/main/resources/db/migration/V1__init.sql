CREATE TABLE endpoint (
                          id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          url         VARCHAR(2048) NOT NULL,
                          secret      VARCHAR(255)  NOT NULL,
                          status      VARCHAR(20)   NOT NULL,
                          created_at  TIMESTAMP     NOT NULL DEFAULT now()
);
CREATE TABLE event (
                       id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       type        VARCHAR(100) NOT NULL,
                       payload     TEXT         NOT NULL,
                       created_at  TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE TABLE delivery (
                          id               BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          event_id         BIGINT      NOT NULL REFERENCES event(id),
                          endpoint_id      BIGINT      NOT NULL REFERENCES endpoint(id),
                          status           VARCHAR(20) NOT NULL,
                          attempt_count    INT         NOT NULL DEFAULT 0,
                          next_attempt_at  TIMESTAMP   NOT NULL DEFAULT now()
);

CREATE TABLE delivery_attempt (
                                  id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                  delivery_id    BIGINT    NOT NULL REFERENCES delivery(id),
                                  attempt_no     INT       NOT NULL,
                                  response_code  INT,
                                  error_message  VARCHAR(1000),
                                  duration_ms    INT,
                                  attempted_at   TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX idx_delivery_status_next ON delivery(status, next_attempt_at);