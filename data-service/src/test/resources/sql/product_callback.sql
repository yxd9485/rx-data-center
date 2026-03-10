create table if not exists product_callback
(
    id              int auto_increment
        primary key,
    product_id      int             not null,
    transform_value varchar(32)     not null comment '广告主回传值',
    transform_name  varchar(50)     not null comment '回传值名称',
    callback_rate   int default 100 not null comment '伪回传配置:  占媒体点击上报次数的比例；',
    tb_remark       varchar(255)    null comment '备注',
    create_time     datetime        null,
    update_time     datetime        null,
    constraint product_uindex
        unique (product_id, transform_value)
);

