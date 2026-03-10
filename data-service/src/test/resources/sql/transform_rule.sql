create table if not exists transform_rule
(
    id          int auto_increment
        primary key,
    name        varchar(255) not null,
    channel_id  int          not null,
    product_id  int          null,
    adv_id      int          null,
    rule_desc   varchar(255) null,
    create_time datetime     null
);

create index transform_rule_channel_id_product_id_index
    on transform_rule (channel_id, product_id);

