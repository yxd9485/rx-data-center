create table if not exists channel_monitor_link
(
    link_id              varchar(64)                        not null
        primary key,
    link_name            varchar(255)                       not null,
    channel_id           int                                not null comment '媒体ID',
    product_id           int                                null comment '广告主id',
    task_id              int                                null comment '广告主任务id',
    subject_id           int      default 1                 null comment '主体id: 1: 执象广告（上海）有限公司;   2北京瑞象智航科技有限公司;  3 北京游量信息科技有限公司',
    agent_name           varchar(100)                       null comment '代理名称',
    operation_proxy_name varchar(255)                       null comment '开户代理',
    account_id           varchar(100)                       null comment '账号id',
    advertiser_id        int                                null,
    advertiser_space_id  varchar(128)                       null comment '产品推广位ID',
    adv_url              text                               null comment '广告主链接',
    rule_id              int                                null comment '回传规则id',
    create_time          datetime default CURRENT_TIMESTAMP null,
    operator_id          int                                null,
    ctid                 int                                null comment '回传给媒体的转化比例',
    create_user          int                                null,
    status               int                                null comment '0: 关闭； 1 开启',
    click_track_url      varchar(1024)                      null comment '点击监测地址',
    impress_track_url    varchar(1024)                      null comment '曝光监测地址',
    source               varchar(255)                       null comment '美团子参数id， ocpx上报时用到',
    itid                 int      default 100               null comment '曝光归因比例：将曝光上报按百分比上报给广告主的点击上报',
    device_table_name    varchar(100)                       null comment '设备落表名',
    didi_link_url        varchar(2000)                      null comment '滴滴推广链接',
    app_tracking_code    varchar(100)                       null,
    monitor_spot_code    varchar(100)                       null,
    activity_id          bigint                             null comment '活动id',
    link_type            varchar(50)                        null comment '链接类型',
    promotion_id         bigint                             null comment '推广位id'
);

create index channel_monitor_link_account_id_index
    on channel_monitor_link (account_id);



