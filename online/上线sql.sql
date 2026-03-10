
CREATE TABLE `rta_combined_info` (
                                     `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                     `canl` varchar(20) NOT NULL DEFAULT '' COMMENT '渠道 KS 快手',
                                     `canl_pip` varchar(20) NOT NULL DEFAULT '' COMMENT '媒体类型 QTT 趣头条',
                                     `req_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '请求 ID，请求唯一标识',
                                     `slot_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '该字段已弃用，目前下发值均为 0',
                                     `rta_id` bigint NOT NULL COMMENT 'rta_id',
                                     `os` varchar(10) NOT NULL COMMENT '操作系统：OS_UNKNOWN:0, ANDROID:1, IOS:2',
                                     `dev_id_value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '设备 ID',
                                     `dev_id_type` varchar(10) DEFAULT NULL COMMENT '设备 ID 的类型：DEVID_UNKNOWN:0， IMEI:1, IDFA:2, ANDROIDID:3, MEID:4, OAID:5, TUID:6; CAID:7',
                                     `dev_id_is_md5` tinyint(1) NOT NULL COMMENT '设备 ID 是否 md5 加密',
                                     `dev_id_ver` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT 'CAID 版本号',
                                     `device_ip` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '设备 IP',
                                     `status_code` varchar(10) NOT NULL DEFAULT '0' COMMENT '状态码：①BID_ALL = 0;  //全部参与竞价；②BID_ABANDON = 1; //全部放弃竞价；③BID_EXCLUDE_PART= 2; //部分不参与竞价；',
                                     `exclude_type` varchar(10) DEFAULT NULL COMMENT '不参竞标识：①DEFAULT=0；②USERID=1；③STRATEGYID=2；',
                                     `exclude_user_id` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci COMMENT '不参与竞价的 userid，数组以逗号分隔',
                                     `cost_time` bigint NOT NULL DEFAULT '0' COMMENT '广告主内部耗时，单位毫秒',
                                     `strategy_id` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci COMMENT '参与竞价的策略 id，数组以逗号分隔',
                                     `dsp_tag_str` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '广告主自定义归因串联字段（字符型）',
                                     `success` tinyint(1) DEFAULT '0' COMMENT '服务端是否正确响应，响应为 true 才被当作有效的响应，避免服务异常导致响应为空仍然参竞的情况',
                                     `custom_req_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '广告主自定义请求 ID，用于替换监控链接 PARTY_REQ_ID 宏',
                                     `boost` float DEFAULT NULL COMMENT '流量维度的 CPA 出价提权系数，cpa given = cpa given * boost',
                                     `given_cache_time` tinyint(1) DEFAULT '0' COMMENT '是否回复实时缓存时间',
                                     `cache_time` bigint DEFAULT NULL COMMENT '广告主实时返回的缓存时间，given_cache_time 响应为 true 时生效，单位(秒)',
                                     `user_bid_user_id` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci COMMENT '需要调价的 user_id，数组以逗号分隔',
                                     `user_bid_strategy_id` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci COMMENT '需要调价的 strategy_id， 优先级>user_id，数组以逗号分隔',
                                     `user_bid_boost` float DEFAULT NULL COMMENT 'CPA 出价提权系数',
                                     `user_bid_cpa_given` bigint DEFAULT NULL COMMENT 'cpa 广告出价， 优先级>boost，只填 cpa_given 只影响单出价单元，在曝光点击监控链接中通过宏参数 BID_CPA 获取',
                                     `user_bid_deep_boost` float DEFAULT NULL COMMENT '深度转化出价提权系数，只返回浅层系数，深层系数会同比例自动调整',
                                     `user_bid_deep_cpa_given` bigint DEFAULT NULL COMMENT '深度转化出价，优先级>deep_boost，只返回浅层出价，深层出价会同比例自动调整。在曝光点击监控链接中通过宏参数 BID_DEEP_CPA 获取',
                                     `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                     `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                     PRIMARY KEY (`id`) USING BTREE,
                                     UNIQUE KEY `rta_combined_info_pk` (`req_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='RTA信息表'

CREATE TABLE `rta_channel_info` (
                                    `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                    `canl` varchar(20) NOT NULL DEFAULT '' COMMENT '渠道 KS 快手',
                                    `canl_pip` varchar(20) NOT NULL DEFAULT '' COMMENT '媒体类型 QTT 趣头条',
                                    `request_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '本次请求的唯一标识 id',
                                    `channel` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '渠道标识，需向快手技术申请，测试环境与线上环境不一样',
                                    `request_time` bigint NOT NULL COMMENT '发起调用时的 unix 时间戳，毫秒。快手侧会与服务器当前时间进行比对，两者差值不能大于 10 分钟',
                                    `sign` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '验签值，sign = toLowerCase(md5(request_id + request_time + 渠道令牌 token))。三个字段直接拼接，中间没有 "+" 号',
                                    `device_imei` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'imei 原值',
                                    `device_imeiMd5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'imeiMd5 = toLowerCase(md5(imei 原值))',
                                    `device_oaid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'oaid 原值',
                                    `device_oaidMd5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'oaidMd5 = toLowerCase(md5(oaid 原值))',
                                    `device_idfa` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'idfa 原值',
                                    `device_idfaMd5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'idfaMd5 = toLowerCase(md5(idfa 原值))',
                                    `promotion_type` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '该设备需要问询的推广类型，具体值在线下约定，支持同时传多个类型。默认支持以下 4 种类型：主站新：kwai_laxin，极速版新：kwai_lite_laxin，主站回：kwai_lahui，极速版回：kwai_lite_lahui。其他的值线下另行约定。',
                                    `status_code` int NOT NULL COMMENT '服务状态码，正常:0，异常:非 0。常见错误码：10001：请求失败(多为非法渠道)；10002：签名错误；10003：没有设备指纹；10005：非法渠道；10006：请求已过期;10008：无 promotion_type；10007：无效授权;10009：请求解析异常',
                                    `promotion_result_promotion_type` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '取值对应 RtaRequest.promotion_type',
                                    `promotion_result_accept` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'true:选择该流量，可以参与竞价',
                                    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                    PRIMARY KEY (`id`) USING BTREE,
                                    UNIQUE KEY `rta_channel_info_pk` (`request_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='渠道RTA信息表'

CREATE TABLE `ocpx_channel_info` (
                                     `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                     `canl` varchar(20) NOT NULL DEFAULT '' COMMENT '渠道 KS 快手',
                                     `call_back` varchar(255) DEFAULT '' COMMENT '回调标识',
                                     `action_type` int DEFAULT NULL COMMENT '本次请求的唯一标识 id',
                                     `resp_body` longtext COMMENT '渠道标识，需向快手技术申请，测试环境与线上环境不一样',
                                     `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                     `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                     PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='渠道OCPX信息表'


CREATE TABLE `ocpx_report_info` (
                                    `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                    `canl` varchar(10) NOT NULL DEFAULT '' COMMENT '渠道 KS 快手',
                                    `canl_pip` varchar(10) NOT NULL DEFAULT '' COMMENT '渠道 qtt 快手',
                                    `third_m` varchar(20) NOT NULL DEFAULT '' COMMENT '渠道 qtt 快手',
                                    `iclicashsid` varchar(255) NOT NULL DEFAULT '' COMMENT '渠道 qtt 快手',
                                    `op2` varchar(20) DEFAULT '' COMMENT '0:激活1：注册2：付费6：次留(T1)7：复制报名8：首次拉活26：表单提交28：有效咨询29：表单提交（小程序）30：有效阅读32：快应用添加至桌面34：公众号内付费35：关键行为36：二留(T2)37：三留(T3)38：四留(T4)39：五留(T5)40：六留(T6)41：七留(T7)44：调起小程序47：深度注册48：播放时长49：播放次数50：完播率51：复购52：领取红包',
                                    `opt_active_time` varchar(255) DEFAULT '' COMMENT '转化事件实际发生时间',
                                    `amt` varchar(255) DEFAULT '' COMMENT '回传付费金额，单位为分',
                                    `arpu` varchar(255) DEFAULT '' COMMENT '回传付费金额，单位为分',
                                    `channel_source` varchar(20) DEFAULT '' COMMENT '1.京东联盟2.抖音电商3.多多进宝4.淘宝联盟5.微信小程序商城6.唯品会',
                                    `order_id` varchar(100) DEFAULT '' COMMENT '回传订单号',
                                    `commission` varchar(255) DEFAULT '' COMMENT '回传佣金，单位分 回传commission时，不能和正常op2一起回传，op2需填1001如：…&op2=1001&commission=100',
                                    `commodity` varchar(100) DEFAULT '' COMMENT '回传商品名称',
                                    `price` varchar(255) DEFAULT '' COMMENT '回传商品单价，单位分',
                                    `cid1_name` varchar(100) DEFAULT '' COMMENT '回传一级商品类目名称',
                                    `cid2_name` varchar(100) DEFAULT '' COMMENT '回传二级商品类目名称',
                                    `cid3_name` varchar(100) DEFAULT '' COMMENT '回传三级商品类目名称',
                                    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                    PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='渠道OCPX转化上报信息表'




CREATE TABLE `ocpx_deduction_info` (
                                       `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                       `canl` varchar(20) NOT NULL DEFAULT '' COMMENT '渠道 KS 快手',
                                       `canl_pip` varchar(20) NOT NULL DEFAULT '' COMMENT '渠道 qtt 快手',
                                       `adid` varchar(255) DEFAULT '' COMMENT '渠道标识',
                                       `type` int DEFAULT NULL COMMENT '1快手对接趣头条 2 快手极速版对接趣头条',
                                       `ctid` varchar(50) DEFAULT '' COMMENT '扣量数字',
                                       `uuid` varchar(100) DEFAULT '' COMMENT '用户标识',
                                       `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                       `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                       PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='ocpx扣量信息表'


CREATE TABLE `qtt_account_info` (
                                    `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                    `canl_pip` varchar(20) NOT NULL DEFAULT '' COMMENT '渠道 qtt 快手',
                                    `client_id` varchar(255) DEFAULT NULL COMMENT '客户端ID',
                                    `account_id` varchar(255) DEFAULT NULL COMMENT '账户id',
                                    `name` varchar(255) DEFAULT NULL COMMENT '名字',
                                    `role` varchar(255) DEFAULT NULL COMMENT '权限',
                                    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                    PRIMARY KEY (`id`) USING BTREE,
                                    UNIQUE KEY `qtt_account_info_pk` (`account_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='qtt 账户配置信息表'

CREATE TABLE `qtt_token_config` (
                                    `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                    `canl_pip` varchar(20) NOT NULL DEFAULT '' COMMENT '渠道 qtt 快手',
                                    `client_id` varchar(255) DEFAULT NULL COMMENT '客户端ID',
                                    `token` varchar(255) DEFAULT '' COMMENT 'token',
                                    `access_token` varchar(255) DEFAULT '' COMMENT '刷新token',
                                    `refresh_token` varchar(255) DEFAULT NULL COMMENT '刷新token',
                                    `expires_in` int DEFAULT NULL COMMENT '过期时间戳',
                                    `token_type` varchar(100) DEFAULT '' COMMENT 'header token',
                                    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                    PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='qtt token配置信息表'


CREATE TABLE `qtt_report_info` (
                                   `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                   `account_id` varchar(255) DEFAULT NULL COMMENT '账户ID',
                                   `adgroup_id` varchar(255) DEFAULT NULL,
                                   `adgroup_name` varchar(255) DEFAULT NULL,
                                   `adslot` varchar(255) DEFAULT NULL,
                                   `click` int DEFAULT NULL COMMENT '点击数 ',
                                   `cash_cost` int DEFAULT NULL COMMENT '现金消耗（单位：分） ',
                                   `coupon_cost` int DEFAULT NULL COMMENT '优惠券消耗（单位：分）',
                                   `api_app_active` int DEFAULT NULL COMMENT '激活数，api 回传',
                                   `api_app_register` int DEFAULT NULL COMMENT '注册数，api 回传',
                                   `next_day_open` int DEFAULT NULL COMMENT '次留，api 回传',
                                   `api_app_staytwo` int DEFAULT NULL COMMENT '二留，api 回传',
                                   `api_app_staythree` int DEFAULT NULL COMMENT '三留，api 回传',
                                   `api_app_stayfour` int DEFAULT NULL COMMENT '四留，api 回传',
                                   `api_app_stayfive` int DEFAULT NULL COMMENT '五留，api 回传',
                                   `api_app_staysix` int DEFAULT NULL COMMENT '六留，api 回传',
                                   `api_app_stayseven` int DEFAULT NULL COMMENT '七留，api 回传',
                                   `app_first_pay` int DEFAULT NULL COMMENT '付费，api 回传',
                                   `api_lp_sform` int DEFAULT NULL COMMENT '提交表单（落地页），api 回传',
                                   `api_app_lahuo` int DEFAULT NULL COMMENT '首次拉活，api 回传',
                                   `api_copy_sign` int DEFAULT NULL COMMENT '复制报名，api 回传',
                                   `api_app_keyaction` int DEFAULT NULL COMMENT '关键行为，api 回传',
                                   `api_app_read` int DEFAULT NULL COMMENT '有效阅读，api 回传',
                                   `api_ldy_pay_form` int DEFAULT NULL COMMENT '表单付费，api 回传',
                                   `ct_site_form` int DEFAULT NULL COMMENT '落地页表单提交（赤兔），api 回传',
                                   `site_form` int DEFAULT NULL COMMENT '落地页表单提交（建站），api 回传',
                                   `api_qapp_adddesk` int DEFAULT NULL COMMENT '快应用添加至桌面数，api 回传',
                                   `api_ldy_mpjump` int DEFAULT NULL COMMENT '提交表单（小程序），api 回传',
                                   `api_ldy_yxzx` int DEFAULT NULL COMMENT '有效咨询，api 回传',
                                   `api_follow_wechat` int DEFAULT NULL COMMENT '关注公众号，api 回传',
                                   `api_pay_in_wechat` int DEFAULT NULL COMMENT '公众号内付费，api 回传',
                                   `api_jump_miniprogram` int DEFAULT NULL COMMENT '调起小程序，api 回传',
                                   `api_playback` int DEFAULT NULL COMMENT '播放时长，api 回传',
                                   `api_video_view` int DEFAULT NULL COMMENT '播放次数，api 回传',
                                   `api_red_envelope` int DEFAULT NULL COMMENT '领取红包，api 回传',
                                   `api_app_other` int DEFAULT NULL COMMENT '其他（APP 内），api 回传',
                                   `api_lp_other` int DEFAULT NULL COMMENT '其他（落地页），api 回传',
                                   `sdk_download_start` int DEFAULT NULL COMMENT 'sdk 开始下载数，应用下载',
                                   `sdk_download_finish` int DEFAULT NULL COMMENT 'sdk 下载完成数，应用下载',
                                   `sdk_install_finish` int DEFAULT NULL COMMENT 'sdk 安装完成数，应用下载',
                                   `appstore_download_start` int DEFAULT NULL COMMENT '应用商城开始下载，应用下载',
                                   `appstore_download_finish` int DEFAULT NULL COMMENT '应用商城下载完成，应用下载',
                                   `appstore_install_finish` int DEFAULT NULL COMMENT '应用商城安装完成，应用下载',
                                   `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                   `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                   PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='趣头条报表'

-- 转账提现记录表
CREATE TABLE `red_envelop_record` (
                                      `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                      `parent_merchant_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '商户收款订单号',
                                      `from_merchant_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '下单请求收款的金额',
                                      `to_merchant_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '发起方商户编号',
                                      `to_merchant_user_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '商户收款请求号对应在易宝的收款订单号',
                                      `request_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '商户编号',
                                      `order_amount` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT 'SUCCESS（订单清算成功）',
                                      `fee_charge_side` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '清算完成时间。格式：yyyy-MM-dd HH:mm:ss',
                                      `notify_url` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '商户手续费',
                                      `remark` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '收款订单清算后给商户的入账金额',
                                      `request_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '商户请求号',
                                      `order_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '易宝订单号',
                                      `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '订单状态 可选项如下:CREDITED:转账成功 COMMIT_FAILURE:转账失败 UNCREDITED:已受理-处理中',
                                      `amount` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '金额',
                                      `customer_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '转入方平台商编',
                                      `reason` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '失败原因',
                                      `callback_request` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '触发回调请求',
                                      `callback_response` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '触发回调回调请求',
                                      `gmt_create` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                      `gmt_modified` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                      PRIMARY KEY (`id`) USING BTREE,
                                      UNIQUE KEY `red_envelop_record_pk` (`from_merchant_no`,`to_merchant_no`,`to_merchant_user_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='红包提现记录表'

-- 分账记录表
CREATE TABLE `yibao_divide_record` (
                                       `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                       `merchant_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '收款商户编号',
                                       `order_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '商户收款请求号 商户请求收款的交易单号',
                                       `unique_order_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '易宝收款订单号 收款交易对应在易宝的收款单号',
                                       `divide_request_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '商户分账请求号',
                                       `divide_detail` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '分账详情JSON字符串；ledgerNoFrom：分账发起方编号，非必填。不填默认为收款商编。ledgerNo：分账接收方编号，必填。分账属性为分账给商户时，为接收分账资金的易宝商户编号；分账属性为分账给个人会员时，为接收分账资金的易宝会员amount ：分账金额，必填，两位小数，不可为0divideDetailDesc ：分账说明，非必填。ledgerType：分账属性，非必填。可选项如下：MERCHANT2MERCHANT（分账给商户），MERCHANT2MEMBER（分账给个人会员）。不填默认分账给商户',
                                       `parent_merchant_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '交易发起方商编。与交易下单传入的保持一致',
                                       `account_link_info` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '合作银行信息',
                                       `is_unfreeze_residual_amount` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '是否解冻收单商户剩余可用金额该字段不传入时，代表不解冻收单商剩余可用金额。实时分账订单调用该接口时，必须传TRUE',
                                       `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '分账状态PROCESSING:处理中SUCCESS:分账成功FAIL:分账失败',
                                       `return_divide_detail` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '分账详情:JSON字符串；divideDetailNo:易宝分账明细单号ledgerNo  分账接收方编号amount 分账金额divideDetailDesc 分账说明',
                                       `create_date` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '分账申请时间',
                                       `divide_success_date` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '分账完成时间',
                                       `callback_request` varchar(255) DEFAULT NULL COMMENT '分账请求',
                                       `gmt_create` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                       `gmt_modified` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                       PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='分账记录表'

-- 账户绑定支付账户关系表
CREATE TABLE `payment_account` (
                                   `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                   `account_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '账号id',
                                   `yibao_account_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '易宝账号id',
                                   `lianlian_account_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '' COMMENT '连连账号id',
                                   `account_status` int NOT NULL DEFAULT '0' COMMENT '账号状态 0 正常 1 关闭',
                                   `gmt_create` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录创建时间',
                                   `gmt_modified` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录最后修改时间',
                                   PRIMARY KEY (`id`) USING BTREE,
                                   KEY `payment_account_account_id_index` (`account_id`),
                                   KEY `payment_account_lianlian_account_id_index` (`lianlian_account_id`),
                                   KEY `payment_account_yibao_account_id_index` (`yibao_account_id`),
                                   KEY `payment_account_account_status_index` (`account_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='系统账号绑定支付账号关系表'