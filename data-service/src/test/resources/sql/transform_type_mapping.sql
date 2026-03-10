create table if not exists transform_type_mapping
(
    rule_id              int                                not null comment '转化规则ID',
    product_transform_id int                                not null comment '产品回传类型ID',
    channel_transform_id int                                not null comment '媒体回传类型ID',
    create_user          int                                null,
    create_time          datetime default CURRENT_TIMESTAMP not null,
    update_time          datetime                           null,
    primary key (rule_id, product_transform_id, channel_transform_id),
    constraint rule_id
        unique (rule_id, product_transform_id, channel_transform_id)
);

