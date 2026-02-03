CREATE TABLE event
(
    id          UUID NOT NULL,
    title       VARCHAR(255),
    description VARCHAR(255),
    img_url     VARCHAR(255),
    event_url   VARCHAR(255),
    remote      BOOLEAN,
    date        TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_event PRIMARY KEY (id)
);