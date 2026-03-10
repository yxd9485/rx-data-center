CREATE TABLE IF NOT EXISTS `jd_takeout`
(
    `id`              BIGINT PRIMARY KEY COMMENT '主键ID',
    `click_time`      DATETIME COMMENT '点击时间',
    `register_time`   DATETIME COMMENT '注册时间',
    `form_version`    VARCHAR(50) COMMENT '表单版本',
    `adid`           VARCHAR(100) COMMENT '广告标识符', -- 字段名从 adid 改为 ad_id
    `restaurant_name` VARCHAR(255) COMMENT '餐厅名',
    `contact_name`    VARCHAR(255) COMMENT '联系人姓名',
    `contact_info`    VARCHAR(255) COMMENT '联系方式',
    `contact_type`    int COMMENT '联系方式类型: 0=电话 1微信',
    `e_wechat`        VARCHAR(255) COMMENT '企业微信',
    `captcha`         VARCHAR(20) COMMENT '验证码',
    `note`            TEXT COMMENT '备注',
    `assign_status`   VARCHAR(50) COMMENT '分配状态',
    `create_time`     DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`     DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
     constraint jd_takeout_pk unique (contact_info, contact_type)
);


