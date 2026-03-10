create table if not exists report_channel_hour_conver
(
    linkid           varchar(100)     not null,
    date             date             not null,
    `hour`             int              not null,
    conver_type      varchar(100)     not null,
    conversion       bigint default 0 not null,
    conversion_media bigint default 0 not null,
    primary key (linkid, date, `hour`, conver_type)
);

create index report_channel_hour_conver_linkid_conver_type_date_index
    on report_channel_hour_conver (linkid, conver_type, date);

