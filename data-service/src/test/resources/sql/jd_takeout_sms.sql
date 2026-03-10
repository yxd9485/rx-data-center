create table if not exists jd_takeout_sms
(
    `id`              bigint auto_increment comment '主键ID' primary key,
    `click_time`      datetime     null comment '点击时间',
    `send_time`       datetime     null comment '发送时间',
    `form_version`    varchar(50)  null comment '表单版本',
    `adid`            varchar(100) null comment '广告标识符',
    `restaurant_name` varchar(255) null comment '餐厅名',
    `contact_name`    varchar(255) null comment '联系人姓名',
    `contact_info`    varchar(255) null comment '联系电话',
    `captcha`         varchar(20)  null comment '验证码',
    `create_time`     datetime     NOT NULL default CURRENT_TIMESTAMP comment '创建时间',
    `update_time`     datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间'
);



