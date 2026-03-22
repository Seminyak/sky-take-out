/*
 Navicat Premium Dump SQL

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80012 (8.0.12)
 Source Host           : localhost:3306
 Source Schema         : llmsuite

 Target Server Type    : MySQL
 Target Server Version : 80012 (8.0.12)
 File Encoding         : 65001

 Date: 30/10/2025 09:23:01
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for anti_fraud_clue
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_clue`;
CREATE TABLE `anti_fraud_clue`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '线索ID',
  `clue_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '线索编号',
  `category_id` bigint(20) NOT NULL COMMENT '分类ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '线索标题',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '线索描述',
  `evidence_files` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '证据文件（JSON数组）',
  `contact_info` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系方式',
  `location` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '事发地点',
  `occur_time` datetime NULL DEFAULT NULL COMMENT '发生时间',
  `is_anonymous` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否匿名（0否 1是）',
  `submit_user_id` bigint(20) NULL DEFAULT NULL COMMENT '提交用户ID',
  `submit_time` datetime NULL DEFAULT NULL COMMENT '提交时间',
  `priority_level` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '2' COMMENT '紧急程度（1紧急 2一般 3不紧急）',
  `process_status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '处理状态（0待处理 1处理中 2已处理 3已关闭）',
  `assign_to` bigint(20) NULL DEFAULT NULL COMMENT '分配给（用户ID）',
  `assign_time` datetime NULL DEFAULT NULL COMMENT '分配时间',
  `process_result` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '处理结果',
  `process_time` datetime NULL DEFAULT NULL COMMENT '处理时间',
  `close_time` datetime NULL DEFAULT NULL COMMENT '关闭时间',
  `feedback_content` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '反馈内容',
  `feedback_time` datetime NULL DEFAULT NULL COMMENT '反馈时间',
  `is_verified` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否已核实（0未核实 1已核实）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_clue_no`(`clue_no` ASC) USING BTREE,
  INDEX `idx_category_id`(`category_id` ASC) USING BTREE,
  INDEX `idx_process_status`(`process_status` ASC) USING BTREE,
  INDEX `idx_submit_user_id`(`submit_user_id` ASC) USING BTREE,
  INDEX `idx_assign_to`(`assign_to` ASC) USING BTREE,
  CONSTRAINT `fk_clue_assign_user` FOREIGN KEY (`assign_to`) REFERENCES `sys_user` (`user_id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `fk_clue_category` FOREIGN KEY (`category_id`) REFERENCES `anti_fraud_clue_category` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_clue_submit_user` FOREIGN KEY (`submit_user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '线索信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_clue
-- ----------------------------
INSERT INTO `anti_fraud_clue` VALUES (1, 'CLUE202510280001', 1, '测试', '测试', NULL, '15512345678', '测试', '2025-10-28 15:06:38', '0', NULL, '2025-10-28 15:06:46', '2', '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '', '2025-10-28 15:06:46', '', NULL, '测试测试');
INSERT INTO `anti_fraud_clue` VALUES (2, 'CLUE202510290001', 2, '这是线索上报测试', '这是线索上报测试这是线索上报测试这是线索上报测试这是线索上报测试这是线索上报测试', '', '15512345678', '测试地址', '2025-10-29 13:08:14', '0', 100, '2025-10-29 13:08:30', '2', '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '', '2025-10-29 13:08:30', '', NULL, NULL);
INSERT INTO `anti_fraud_clue` VALUES (3, 'CLUE202510300001', 2, '可疑短信测试线索上报11223344', '可疑短信测试线索上报11223344，这是线索测试', 'http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/1462e69b21e54b9e81e7f163c7fc3125.docx', '15512345678', '', NULL, '0', 100, '2025-10-30 00:18:05', '3', '2', NULL, NULL, '第二次测试结果处理第二次测试结果处理第二次测试结果处理', '2025-10-30 09:13:25', NULL, '您的线索已处理完成：第二次测试结果处理第二次测试结果处理第二次测试结果处理', '2025-10-30 09:13:25', '0', '', '2025-10-30 00:18:05', '', NULL, NULL);

-- ----------------------------
-- Table structure for anti_fraud_clue_audit_log
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_clue_audit_log`;
CREATE TABLE `anti_fraud_clue_audit_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `clue_id` bigint(20) NOT NULL COMMENT '线索ID',
  `process_id` bigint(20) NULL DEFAULT NULL COMMENT '处理记录ID',
  `audit_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '审计类型（CREATE创建 UPDATE更新 DELETE删除 AUDIT审核 MATERIAL材料上传）',
  `audit_action` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '审计动作描述',
  `old_value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '旧值（JSON格式）',
  `new_value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '新值（JSON格式）',
  `audit_user_id` bigint(20) NULL DEFAULT NULL COMMENT '操作人用户ID',
  `audit_user_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作人姓名',
  `audit_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作IP',
  `audit_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  `audit_remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审计备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_clue_id`(`clue_id` ASC) USING BTREE,
  INDEX `idx_process_id`(`process_id` ASC) USING BTREE,
  INDEX `idx_audit_type`(`audit_type` ASC) USING BTREE,
  INDEX `idx_audit_time`(`audit_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '线索处理审计日志表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_clue_audit_log
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_clue_category
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_clue_category`;
CREATE TABLE `anti_fraud_clue_category`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `category_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `category_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类编码',
  `sort_order` int(4) NULL DEFAULT 0 COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_category_code`(`category_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '线索分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_clue_category
-- ----------------------------
INSERT INTO `anti_fraud_clue_category` VALUES (1, '可疑电话', 'suspicious_call', 1, '0', 'admin', '2025-10-28 10:19:21', '', NULL, '可疑诈骗电话');
INSERT INTO `anti_fraud_clue_category` VALUES (2, '可疑短信', 'suspicious_sms', 2, '0', 'admin', '2025-10-28 10:19:22', '', NULL, '可疑诈骗短信');

-- ----------------------------
-- Table structure for anti_fraud_clue_process
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_clue_process`;
CREATE TABLE `anti_fraud_clue_process`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `clue_id` bigint(20) NOT NULL COMMENT '线索ID',
  `process_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '处理类型（1分配 2处理 3反馈 4关闭）',
  `process_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '处理内容',
  `process_result` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '处理结果',
  `process_remark` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '处理备注',
  `process_status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '处理状态（0待审核 1已通过 2已驳回）',
  `material_count` int(11) NULL DEFAULT 0 COMMENT '处理材料数量',
  `material_status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '材料审核状态（0待审核 1已通过 2不完整）',
  `audit_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人',
  `audit_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `audit_remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核意见',
  `is_valid` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '是否有效（0无效 1有效）',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '更新人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `process_files` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '处理附件（JSON数组）',
  `process_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '处理人',
  `process_user_id` bigint(20) NULL DEFAULT NULL COMMENT '处理人用户ID',
  `process_time` datetime NULL DEFAULT NULL COMMENT '处理时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_clue_id`(`clue_id` ASC) USING BTREE,
  CONSTRAINT `fk_clue_process_clue` FOREIGN KEY (`clue_id`) REFERENCES `anti_fraud_clue` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '线索处理记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_clue_process
-- ----------------------------
INSERT INTO `anti_fraud_clue_process` VALUES (1, 3, '2', '测试处理结果测试处理结果测试处理结果', '测试处理结果测试处理结果测试处理结果', '测试处理结果测试处理结果测试处理结果', '2', 0, '2', 'admin', '2025-10-30 09:12:36', '审核不通过', '1', 'admin', '2025-10-30 09:12:36', NULL, 'admin', 1, '2025-10-30 08:58:49');
INSERT INTO `anti_fraud_clue_process` VALUES (2, 3, '2', '第二次测试结果处理第二次测试结果处理第二次测试结果处理', '第二次测试结果处理第二次测试结果处理第二次测试结果处理', '第二次测试结果处理第二次测试结果处理第二次测试结果处理', '1', 0, '1', 'admin', '2025-10-30 09:18:05', '测试审核同意', '1', 'admin', '2025-10-30 09:18:05', NULL, 'admin', 1, '2025-10-30 09:13:26');

-- ----------------------------
-- Table structure for anti_fraud_customer_conversation
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_customer_conversation`;
CREATE TABLE `anti_fraud_customer_conversation`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '会话ID',
  `conversation_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '会话编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户ID（关联sys_user表，匿名用户为NULL）',
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '访客' COMMENT '用户名称',
  `service_id` bigint(20) NULL DEFAULT NULL COMMENT '客服ID',
  `service_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '客服名称',
  `service_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '咨询类型（1诈骗咨询 2线索咨询 3系统使用 4其他）',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '结束时间',
  `duration` int(11) NULL DEFAULT 0 COMMENT '会话时长（秒）',
  `message_count` int(11) NULL DEFAULT 0 COMMENT '消息数量',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '会话状态（0等待中 1进行中 2已结束 3已转接）',
  `satisfaction` int(2) NULL DEFAULT NULL COMMENT '满意度评分（1-5星）',
  `satisfaction_comment` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '评价内容',
  `is_anonymous` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否匿名（0否 1是）',
  `client_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '客户端IP',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_conversation_no`(`conversation_no` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_service_id`(`service_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_start_time`(`start_time` ASC) USING BTREE,
  CONSTRAINT `fk_conversation_service` FOREIGN KEY (`service_id`) REFERENCES `anti_fraud_customer_service` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `fk_conversation_user` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客服会话表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_customer_conversation
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_customer_faq
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_customer_faq`;
CREATE TABLE `anti_fraud_customer_faq`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '问题ID',
  `category` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '问题分类（1诈骗识别 2防范措施 3线索上报 4账号使用 5其他）',
  `question` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '问题标题',
  `answer` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '问题答案（富文本）',
  `keywords` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '关键词（多个用逗号分隔）',
  `view_count` int(11) NULL DEFAULT 0 COMMENT '浏览次数',
  `useful_count` int(11) NULL DEFAULT 0 COMMENT '有用次数',
  `useless_count` int(11) NULL DEFAULT 0 COMMENT '无用次数',
  `sort_order` int(4) NULL DEFAULT 0 COMMENT '排序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客服常见问题表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_customer_faq
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_customer_message
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_customer_message`;
CREATE TABLE `anti_fraud_customer_message`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '消息ID',
  `conversation_id` bigint(20) NOT NULL COMMENT '会话ID',
  `sender_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '发送者类型（1用户 2客服 3系统）',
  `sender_id` bigint(20) NULL DEFAULT NULL COMMENT '发送者ID',
  `sender_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '发送者名称',
  `message_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '1' COMMENT '消息类型（1文字 2图片 3语音 4文件）',
  `message_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '消息内容（文字内容或文件URL）',
  `file_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件名称',
  `file_size` bigint(20) NULL DEFAULT NULL COMMENT '文件大小（字节）',
  `is_read` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否已读（0未读 1已读）',
  `read_time` datetime NULL DEFAULT NULL COMMENT '阅读时间',
  `send_time` datetime NOT NULL COMMENT '发送时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_conversation_id`(`conversation_id` ASC) USING BTREE,
  INDEX `idx_sender_id`(`sender_id` ASC) USING BTREE,
  INDEX `idx_send_time`(`send_time` ASC) USING BTREE,
  CONSTRAINT `fk_message_conversation` FOREIGN KEY (`conversation_id`) REFERENCES `anti_fraud_customer_conversation` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客服消息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_customer_message
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_customer_service
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_customer_service`;
CREATE TABLE `anti_fraud_customer_service`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '客服ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID（关联sys_user表）',
  `service_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客服名称',
  `service_types` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '服务类型（多选，逗号分隔：1诈骗咨询,2线索咨询,3系统使用,4其他）',
  `max_sessions` int(4) NULL DEFAULT 5 COMMENT '最大接待数',
  `work_time` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '工作时间（如：09:00-18:00）',
  `online_status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '在线状态（0离线 1在线 2忙碌 3离开）',
  `total_sessions` int(11) NULL DEFAULT 0 COMMENT '总接待数',
  `avg_response_time` int(11) NULL DEFAULT 0 COMMENT '平均响应时间（秒）',
  `satisfaction_rate` decimal(5, 2) NULL DEFAULT 0.00 COMMENT '满意度（0-100）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_online_status`(`online_status` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  CONSTRAINT `fk_customer_service_user` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客服人员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_customer_service
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_feedback
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_feedback`;
CREATE TABLE `anti_fraud_feedback`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '反馈ID',
  `feedback_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '反馈编号',
  `feedback_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '反馈类型（1投诉 2建议）',
  `category_id` bigint(20) NOT NULL COMMENT '分类ID',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '反馈标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '反馈内容',
  `images` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '截图（多张用逗号分隔）',
  `contact` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系方式',
  `submit_user_id` bigint(20) NULL DEFAULT NULL COMMENT '提交人ID（匿名为NULL）',
  `submit_user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '匿名用户' COMMENT '提交人姓名',
  `is_anonymous` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否匿名（0否 1是）',
  `priority` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '2' COMMENT '优先级（1高 2中 3低）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '处理状态（0待处理 1处理中 2已处理 3已关闭）',
  `assign_to` bigint(20) NULL DEFAULT NULL COMMENT '处理人ID',
  `assign_time` datetime NULL DEFAULT NULL COMMENT '分配时间',
  `finish_time` datetime NULL DEFAULT NULL COMMENT '完成时间',
  `is_adopted` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否采纳（0未处理 1已采纳 2未采纳）',
  `user_satisfaction` int(2) NULL DEFAULT NULL COMMENT '用户满意度（1-5星）',
  `submit_time` datetime NOT NULL COMMENT '提交时间',
  `client_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '提交IP',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_feedback_no`(`feedback_no` ASC) USING BTREE,
  INDEX `idx_feedback_type`(`feedback_type` ASC) USING BTREE,
  INDEX `idx_category_id`(`category_id` ASC) USING BTREE,
  INDEX `idx_submit_user_id`(`submit_user_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_submit_time`(`submit_time` ASC) USING BTREE,
  INDEX `idx_assign_to`(`assign_to` ASC) USING BTREE,
  CONSTRAINT `fk_feedback_assign_user` FOREIGN KEY (`assign_to`) REFERENCES `sys_user` (`user_id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `fk_feedback_category` FOREIGN KEY (`category_id`) REFERENCES `anti_fraud_feedback_category` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_feedback_submit_user` FOREIGN KEY (`submit_user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '反馈表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_feedback
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_feedback_category
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_feedback_category`;
CREATE TABLE `anti_fraud_feedback_category`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `category_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `category_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类编码',
  `sort_order` int(4) NULL DEFAULT 0 COMMENT '排序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_category_code`(`category_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '反馈分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_feedback_category
-- ----------------------------
INSERT INTO `anti_fraud_feedback_category` VALUES (1, '内容问题', 'content_problem', 1, '0', 'admin', '2025-10-28 10:19:26', '', NULL, '知识内容、帖子内容等问题');
INSERT INTO `anti_fraud_feedback_category` VALUES (2, '功能问题', 'function_problem', 2, '0', 'admin', '2025-10-28 10:19:27', '', NULL, '功能缺陷、使用体验等问题');

-- ----------------------------
-- Table structure for anti_fraud_feedback_process
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_feedback_process`;
CREATE TABLE `anti_fraud_feedback_process`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `feedback_id` bigint(20) NOT NULL COMMENT '反馈ID',
  `process_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '处理类型（1分配 2处理 3回复 4关闭）',
  `process_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '处理内容',
  `process_user_id` bigint(20) NULL DEFAULT NULL COMMENT '处理人ID',
  `process_user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '处理人姓名',
  `process_time` datetime NOT NULL COMMENT '处理时间',
  `is_internal` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否内部备注（0否用户可见 1是仅内部）',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_feedback_id`(`feedback_id` ASC) USING BTREE,
  INDEX `idx_process_time`(`process_time` ASC) USING BTREE,
  CONSTRAINT `fk_feedback_process` FOREIGN KEY (`feedback_id`) REFERENCES `anti_fraud_feedback` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '反馈处理记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_feedback_process
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_forum_board
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_forum_board`;
CREATE TABLE `anti_fraud_forum_board`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '板块ID',
  `board_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '板块名称',
  `board_desc` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '板块描述',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '板块图标',
  `sort_order` int(4) NULL DEFAULT 0 COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '论坛板块表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_forum_board
-- ----------------------------
INSERT INTO `anti_fraud_forum_board` VALUES (1, '反诈经验分享', '分享你的反诈经验，帮助他人防范诈骗', 'share', 1, '0', 'admin', '2025-10-28 10:19:23', '', NULL);
INSERT INTO `anti_fraud_forum_board` VALUES (2, '受骗案例警示', '真实案例警示，引以为戒', 'warning', 2, '0', 'admin', '2025-10-28 10:19:24', '', NULL);

-- ----------------------------
-- Table structure for anti_fraud_forum_post
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_forum_post`;
CREATE TABLE `anti_fraud_forum_post`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '帖子ID',
  `board_id` bigint(20) NOT NULL COMMENT '板块ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '帖子标题',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '帖子内容',
  `images` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片（JSON数组）',
  `is_top` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否置顶（0否 1是）',
  `is_essence` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否精华（0否 1是）',
  `view_count` int(11) NULL DEFAULT 0 COMMENT '浏览次数',
  `like_count` int(11) NULL DEFAULT 0 COMMENT '点赞次数',
  `reply_count` int(11) NULL DEFAULT 0 COMMENT '回复次数',
  `last_reply_time` datetime NULL DEFAULT NULL COMMENT '最后回复时间',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '状态（0待审核 1已发布 2已隐藏）',
  `create_time` datetime NULL DEFAULT NULL COMMENT '发布时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_board_id`(`board_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  CONSTRAINT `fk_post_board` FOREIGN KEY (`board_id`) REFERENCES `anti_fraud_forum_board` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_post_user` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '论坛帖子表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_forum_post
-- ----------------------------
INSERT INTO `anti_fraud_forum_post` VALUES (1, 1, 100, '测试帖子sss', '<p>测试帖子</p>', '', '0', '0', 1, 0, 0, NULL, '1', '2025-10-29 13:07:15', NULL);

-- ----------------------------
-- Table structure for anti_fraud_forum_reply
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_forum_reply`;
CREATE TABLE `anti_fraud_forum_reply`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '回复ID',
  `post_id` bigint(20) NOT NULL COMMENT '帖子ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `parent_id` bigint(20) NULL DEFAULT 0 COMMENT '父回复ID（0为直接回复帖子）',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '回复内容',
  `images` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片（JSON数组）',
  `like_count` int(11) NULL DEFAULT 0 COMMENT '点赞次数',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '状态（0隐藏 1正常）',
  `create_time` datetime NULL DEFAULT NULL COMMENT '回复时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_post_id`(`post_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_parent_id`(`parent_id` ASC) USING BTREE,
  CONSTRAINT `fk_reply_post` FOREIGN KEY (`post_id`) REFERENCES `anti_fraud_forum_post` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_reply_user` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '论坛回复表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_forum_reply
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_knowledge
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_knowledge`;
CREATE TABLE `anti_fraud_knowledge`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '知识ID',
  `category_id` bigint(20) NOT NULL COMMENT '分类ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标题',
  `content_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '内容类型（1文章 2图片 3视频 4案例）',
  `cover_image` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '封面图片',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '文章内容（富文本）',
  `media_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '媒体文件URL（图片/视频）',
  `author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '作者',
  `source` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '来源',
  `view_count` int(11) NULL DEFAULT 0 COMMENT '浏览次数',
  `like_count` int(11) NULL DEFAULT 0 COMMENT '点赞次数',
  `collect_count` int(11) NULL DEFAULT 0 COMMENT '收藏次数',
  `share_count` int(11) NULL DEFAULT 0 COMMENT '分享次数',
  `is_top` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否置顶（0否 1是）',
  `is_recommend` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否推荐（0否 1是）',
  `publish_status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '发布状态（0草稿 1待审核 2已发布 3已下架）',
  `publish_time` datetime NULL DEFAULT NULL COMMENT '发布时间',
  `audit_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人',
  `audit_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `audit_remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核意见',
  `tags` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标签（逗号分隔）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category_id`(`category_id` ASC) USING BTREE,
  INDEX `idx_publish_status`(`publish_status` ASC) USING BTREE,
  INDEX `idx_publish_time`(`publish_time` ASC) USING BTREE,
  CONSTRAINT `fk_knowledge_category` FOREIGN KEY (`category_id`) REFERENCES `anti_fraud_knowledge_category` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '反诈知识内容表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_knowledge
-- ----------------------------
INSERT INTO `anti_fraud_knowledge` VALUES (1, 2, '测试文档', '1', 'http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/89cef70cf8304313bf3fdca130ef2798.png', '<p>这是测试文章的测试内容，主要是测试文章是否能正常发布</p>', NULL, 'test', 'test', 0, 0, 0, 0, '0', '0', '0', NULL, NULL, NULL, NULL, 'test', 'admin', '2025-10-28 13:41:35', 'admin', '2025-10-30 00:15:53', 'test');
INSERT INTO `anti_fraud_knowledge` VALUES (2, 2, '网络购物诈骗防范指南', '1', 'http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/1dfd813967a04370b890ab710c0e163f.jpg', '<h2>什么是网络购物诈骗</h2><p>网络购物诈骗是指不法分子利用虚假网络购物平台或冒充正规电商进行诈骗的行为...</p><h2>常见手法</h2><p>1. 低价诱惑<br/>2. 虚假客服<br/>3. 钓鱼网站</p>', NULL, '反诈中心', '公安部', 1, 0, 0, 0, '0', '1', '2', '2025-10-28 16:21:03', NULL, NULL, NULL, '网络购物,防范,反诈', 'admin', '2025-10-28 16:21:03', 'admin', '2025-10-30 00:15:41', NULL);
INSERT INTO `anti_fraud_knowledge` VALUES (3, 3, '投资理财诈骗案例警示', '4', 'http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/5bd1c046f8834d2588994d83ca318a58.jpg', '<h2>真实案例</h2><p>2024年1月,张女士被所谓的\"投资专家\"诱导投资虚拟货币...</p><h2>防范建议</h2><p>1. 不要轻信高收益承诺<br/>2. 核实平台资质<br/>3. 谨慎投资</p>', NULL, '王警官', '反诈大队', 0, 0, 0, 0, '1', '1', '2', '2025-10-28 16:21:03', NULL, NULL, NULL, '投资理财,案例,警示', 'admin', '2025-10-28 16:21:03', 'admin', '2025-10-30 00:15:03', NULL);
INSERT INTO `anti_fraud_knowledge` VALUES (4, 11, '如何识别冒充公检法诈骗', '1', 'http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/14b99ca793884db9a19c311019846700.jpg', '<h2>诈骗特征</h2><p>不法分子冒充公检法工作人员,声称受害人涉嫌犯罪...</p><h2>识别方法</h2><p>1. 公检法不会电话办案<br/>2. 不会要求转账到安全账户<br/>3. 及时报警核实</p>', NULL, '李警官', '反诈中心', 1, 0, 0, 0, '1', '0', '2', '2025-10-28 16:21:03', NULL, NULL, NULL, '冒充公检法,识别,防范', 'admin', '2025-10-28 16:21:03', 'admin', '2025-10-30 00:14:42', NULL);
INSERT INTO `anti_fraud_knowledge` VALUES (5, 2, '防范电信诈骗宣传视频', '3', 'http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/ff755905818146718aa53e00caf4335e.png', '', NULL, '制作组', '反诈中心', 0, 0, 0, 0, '0', '1', '2', '2025-10-28 16:21:17', 'admin', '2025-10-28 16:21:17', '内容优质,审核通过', '视频,宣传,防范', 'admin', '2025-10-28 16:21:03', 'admin', '2025-10-30 00:15:20', NULL);
INSERT INTO `anti_fraud_knowledge` VALUES (6, 3, '常见金融诈骗手法图解', '2', 'http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/50fa86139f87432192f0d9d352ecc12f.jpg', '', NULL, '设计部', '反诈中心', 0, 0, 0, 0, '0', '0', '3', '2025-10-28 16:21:03', NULL, NULL, NULL, '图片,金融诈骗,图解', 'admin', '2025-10-28 16:21:03', 'admin', '2025-10-30 00:15:30', NULL);

-- ----------------------------
-- Table structure for anti_fraud_knowledge_category
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_knowledge_category`;
CREATE TABLE `anti_fraud_knowledge_category`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `parent_id` bigint(20) NULL DEFAULT 0 COMMENT '父分类ID',
  `category_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `category_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类编码',
  `sort_order` int(4) NULL DEFAULT 0 COMMENT '显示顺序',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类图标',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_category_code`(`category_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '反诈知识分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_knowledge_category
-- ----------------------------
INSERT INTO `anti_fraud_knowledge_category` VALUES (2, 0, '网络诈骗', 'network_fraud', 2, 'online', '0', 'admin', '2025-10-28 10:19:17', '', NULL, '互联网诈骗');
INSERT INTO `anti_fraud_knowledge_category` VALUES (3, 0, '金融诈骗', 'financial_fraud', 3, 'money', '0', 'admin', '2025-10-28 10:19:18', '', NULL, '金融投资诈骗');
INSERT INTO `anti_fraud_knowledge_category` VALUES (11, 1, '冒充公检法', 'fake_authority', 1, '', '0', 'admin', '2025-10-28 10:19:20', '', NULL, '');
INSERT INTO `anti_fraud_knowledge_category` VALUES (21, 2, '网络购物诈骗', 'online_shopping', 1, '', '0', 'admin', '2025-10-28 10:19:20', '', NULL, '');
INSERT INTO `anti_fraud_knowledge_category` VALUES (22, 11, '测试', '12314', 0, NULL, '0', 'admin', '2025-10-28 13:40:05', '', NULL, NULL);

-- ----------------------------
-- Table structure for anti_fraud_knowledge_collect
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_knowledge_collect`;
CREATE TABLE `anti_fraud_knowledge_collect`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '收藏ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `knowledge_id` bigint(20) NOT NULL COMMENT '知识ID',
  `create_time` datetime NULL DEFAULT NULL COMMENT '收藏时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_knowledge`(`user_id` ASC, `knowledge_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_knowledge_id`(`knowledge_id` ASC) USING BTREE,
  CONSTRAINT `fk_collect_knowledge` FOREIGN KEY (`knowledge_id`) REFERENCES `anti_fraud_knowledge` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_collect_user` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户知识收藏表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_knowledge_collect
-- ----------------------------
INSERT INTO `anti_fraud_knowledge_collect` VALUES (4, 100, 2, '2025-10-28 16:39:47');
INSERT INTO `anti_fraud_knowledge_collect` VALUES (5, 100, 3, '2025-10-28 16:39:47');

-- ----------------------------
-- Table structure for anti_fraud_knowledge_comment
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_knowledge_comment`;
CREATE TABLE `anti_fraud_knowledge_comment`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '评论ID',
  `knowledge_id` bigint(20) NOT NULL COMMENT '知识ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `parent_id` bigint(20) NULL DEFAULT 0 COMMENT '父评论ID（0为顶级评论）',
  `content` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评论内容',
  `like_count` int(11) NULL DEFAULT 0 COMMENT '点赞数',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1隐藏）',
  `create_time` datetime NULL DEFAULT NULL COMMENT '评论时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_knowledge_id`(`knowledge_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_parent_id`(`parent_id` ASC) USING BTREE,
  CONSTRAINT `fk_comment_knowledge` FOREIGN KEY (`knowledge_id`) REFERENCES `anti_fraud_knowledge` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_comment_user` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '知识评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_knowledge_comment
-- ----------------------------
INSERT INTO `anti_fraud_knowledge_comment` VALUES (4, 2, 100, 0, '这篇文章写得很好，对我很有帮助！', 5, '0', '2025-10-28 16:39:49');
INSERT INTO `anti_fraud_knowledge_comment` VALUES (5, 2, 100, 0, '感谢分享,学到了很多反诈知识', 3, '0', '2025-10-28 16:39:49');
INSERT INTO `anti_fraud_knowledge_comment` VALUES (6, 3, 100, 0, '非常实用的案例分析', 8, '0', '2025-10-28 16:39:49');

-- ----------------------------
-- Table structure for anti_fraud_knowledge_view
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_knowledge_view`;
CREATE TABLE `anti_fraud_knowledge_view`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `knowledge_id` bigint(20) NOT NULL COMMENT '知识ID',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户ID（未登录为NULL）',
  `view_duration` int(11) NULL DEFAULT 0 COMMENT '浏览时长（秒）',
  `ip_address` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'IP地址',
  `device_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设备类型（PC/Mobile）',
  `view_date` date NULL DEFAULT NULL COMMENT '浏览日期',
  `create_time` datetime NULL DEFAULT NULL COMMENT '浏览时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_knowledge_id`(`knowledge_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_view_date`(`view_date` ASC) USING BTREE,
  CONSTRAINT `fk_view_knowledge` FOREIGN KEY (`knowledge_id`) REFERENCES `anti_fraud_knowledge` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_view_user` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '知识浏览记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_knowledge_view
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_notice
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_notice`;
CREATE TABLE `anti_fraud_notice`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公告标题',
  `notice_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公告类型（1通知 2公告 3活动）',
  `notice_content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '公告内容',
  `cover_image` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '封面图片',
  `is_top` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否置顶（0否 1是）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1关闭）',
  `publish_time` datetime NULL DEFAULT NULL COMMENT '发布时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_notice_type`(`notice_type` ASC) USING BTREE,
  INDEX `idx_publish_time`(`publish_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '社区公告表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_notice
-- ----------------------------
INSERT INTO `anti_fraud_notice` VALUES (1, '欢迎使用社区反诈平台', '1', '欢迎来到社区反诈平台！', NULL, '1', '1', '2025-10-28 22:15:56', 'admin', '2025-10-28 22:15:56', '', NULL, NULL);
INSERT INTO `anti_fraud_notice` VALUES (2, '防范电信诈骗安全提醒', '3', '近期电信诈骗活动频繁，请大家提高警惕', NULL, '1', '1', '2025-10-28 22:15:56', 'admin', '2025-10-28 22:15:56', '', NULL, NULL);
INSERT INTO `anti_fraud_notice` VALUES (3, '社区论坛使用规则', '1', '为了维护良好的社区环境，请遵守规则', NULL, '0', '1', '2025-10-28 22:15:56', 'admin', '2025-10-28 22:15:56', '', NULL, NULL);

-- ----------------------------
-- Table structure for anti_fraud_statistics
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_statistics`;
CREATE TABLE `anti_fraud_statistics`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '统计ID',
  `stat_date` date NOT NULL COMMENT '统计日期',
  `stat_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '统计类型',
  `stat_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '统计键',
  `stat_value` bigint(20) NULL DEFAULT 0 COMMENT '统计值',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_stat`(`stat_date` ASC, `stat_type` ASC, `stat_key` ASC) USING BTREE,
  INDEX `idx_stat_date`(`stat_date` ASC) USING BTREE,
  INDEX `idx_stat_type`(`stat_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '数据统计表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_statistics
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_user_points_log
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_user_points_log`;
CREATE TABLE `anti_fraud_user_points_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `points` int(11) NOT NULL COMMENT '积分变化（正数为增加，负数为减少）',
  `reason` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '变化原因',
  `relate_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '关联类型',
  `relate_id` bigint(20) NULL DEFAULT NULL COMMENT '关联ID',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  CONSTRAINT `fk_points_log_user` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户积分记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_user_points_log
-- ----------------------------

-- ----------------------------
-- Table structure for anti_fraud_user_profile
-- ----------------------------
DROP TABLE IF EXISTS `anti_fraud_user_profile`;
CREATE TABLE `anti_fraud_user_profile`  (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID（关联sys_user表）',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `id_card` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '身份证号',
  `dept_id` bigint(20) NULL DEFAULT NULL COMMENT '所属社区ID（关联sys_dept表）',
  `building_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '楼栋号',
  `room_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '房间号',
  `id_card_front` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '身份证正面照片URL',
  `id_card_back` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '身份证反面照片URL',
  `is_verified` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '是否实名认证（0否 1是 2审核中 3已拒绝）',
  `verify_time` datetime NULL DEFAULT NULL COMMENT '认证时间',
  `verify_remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '认证备注（拒绝原因）',
  `points` int(11) NULL DEFAULT 0 COMMENT '积分',
  `level` int(4) NULL DEFAULT 1 COMMENT '等级',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  INDEX `idx_dept_id`(`dept_id` ASC) USING BTREE,
  INDEX `idx_is_verified`(`is_verified` ASC) USING BTREE,
  CONSTRAINT `fk_user_profile_dept` FOREIGN KEY (`dept_id`) REFERENCES `sys_dept` (`dept_id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `fk_user_profile_user` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '社区用户信息扩展表（关联sys_user）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of anti_fraud_user_profile
-- ----------------------------

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`  (
  `table_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `tpl_web_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '前端模板类型（element-ui模版 element-plus模版）',
  `package_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代码生成业务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table
-- ----------------------------

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`  (
  `column_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint(20) NULL DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典类型',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_blob_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_blob_triggers`;
CREATE TABLE `qrtz_blob_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `blob_data` blob NULL,
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_blob_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Blob类型的触发器表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_blob_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_calendars
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_calendars`;
CREATE TABLE `qrtz_calendars`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `calendar` blob NOT NULL,
  PRIMARY KEY (`sched_name`, `calendar_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '日历信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_calendars
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_cron_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_cron_triggers`;
CREATE TABLE `qrtz_cron_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `cron_expression` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `time_zone_id` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_cron_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Cron类型的触发器表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_cron_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_fired_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_fired_triggers`;
CREATE TABLE `qrtz_fired_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `entry_id` varchar(95) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `fired_time` bigint(13) NOT NULL,
  `sched_time` bigint(13) NOT NULL,
  `priority` int(11) NOT NULL,
  `state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`sched_name`, `entry_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '已触发的触发器表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_fired_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_job_details
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_job_details`;
CREATE TABLE `qrtz_job_details`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务组名',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `job_class_name` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '执行任务类名称',
  `is_durable` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '是否持久化',
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '是否并发',
  `is_update_data` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '是否更新数据',
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '是否接受恢复执行',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '任务详细信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_job_details
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_locks
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_locks`;
CREATE TABLE `qrtz_locks`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `lock_name` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`sched_name`, `lock_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '存储的悲观锁信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_locks
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_paused_trigger_grps
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_paused_trigger_grps`;
CREATE TABLE `qrtz_paused_trigger_grps`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`sched_name`, `trigger_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '暂停的触发器表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_paused_trigger_grps
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_scheduler_state
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_scheduler_state`;
CREATE TABLE `qrtz_scheduler_state`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `last_checkin_time` bigint(13) NOT NULL,
  `checkin_interval` bigint(13) NOT NULL,
  PRIMARY KEY (`sched_name`, `instance_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '调度器状态表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_scheduler_state
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simple_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simple_triggers`;
CREATE TABLE `qrtz_simple_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `repeat_count` bigint(7) NOT NULL,
  `repeat_interval` bigint(12) NOT NULL,
  `times_triggered` bigint(10) NOT NULL,
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_simple_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '简单触发器的信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_simple_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simprop_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simprop_triggers`;
CREATE TABLE `qrtz_simprop_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `str_prop_1` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `str_prop_2` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `str_prop_3` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `int_prop_1` int(11) NULL DEFAULT NULL,
  `int_prop_2` int(11) NULL DEFAULT NULL,
  `long_prop_1` bigint(20) NULL DEFAULT NULL,
  `long_prop_2` bigint(20) NULL DEFAULT NULL,
  `dec_prop_1` decimal(13, 4) NULL DEFAULT NULL,
  `dec_prop_2` decimal(13, 4) NULL DEFAULT NULL,
  `bool_prop_1` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `bool_prop_2` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_simprop_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '同步机制的行锁表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_simprop_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_triggers`;
CREATE TABLE `qrtz_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '触发器的名字',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '触发器所属组的名字',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_job_details表job_name的外键',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_job_details表job_group的外键',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `next_fire_time` bigint(13) NULL DEFAULT NULL COMMENT '上一次触发时间（毫秒）',
  `prev_fire_time` bigint(13) NULL DEFAULT NULL COMMENT '下一次触发时间（默认为-1表示不触发）',
  `priority` int(11) NULL DEFAULT NULL COMMENT '优先级',
  `trigger_state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '触发器状态',
  `trigger_type` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '触发器的类型',
  `start_time` bigint(13) NOT NULL COMMENT '开始时间',
  `end_time` bigint(13) NULL DEFAULT NULL COMMENT '结束时间',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '日程表名称',
  `misfire_instr` smallint(2) NULL DEFAULT NULL COMMENT '补偿执行的策略',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  INDEX `sched_name`(`sched_name` ASC, `job_name` ASC, `job_group` ASC) USING BTREE,
  CONSTRAINT `qrtz_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `qrtz_job_details` (`sched_name`, `job_name`, `job_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '触发器详细信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `config_id` int(5) NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '参数键名',
  `config_value` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '参数键值',
  `config_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 109 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '参数配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (100, '反诈系统-文件上传大小限制', 'antifraud.upload.maxSize', '50', 'Y', 'admin', '2025-10-28 10:19:32', '', NULL, '文件上传大小限制（MB）');
INSERT INTO `sys_config` VALUES (101, '反诈系统-每日签到积分', 'antifraud.points.signin', '5', 'Y', 'admin', '2025-10-28 10:19:33', '', NULL, '每日签到获得积分');
INSERT INTO `sys_config` VALUES (102, '反诈系统-阅读知识积分', 'antifraud.points.read', '2', 'Y', 'admin', '2025-10-28 10:51:42', '', NULL, '用户阅读一篇知识获得的积分');
INSERT INTO `sys_config` VALUES (103, '反诈系统-上报线索积分', 'antifraud.points.clue', '10', 'Y', 'admin', '2025-10-28 10:51:43', '', NULL, '用户上报一条线索获得的积分');
INSERT INTO `sys_config` VALUES (104, '反诈系统-发帖积分', 'antifraud.points.post', '5', 'Y', 'admin', '2025-10-28 10:51:44', '', NULL, '用户发布一个帖子获得的积分');
INSERT INTO `sys_config` VALUES (105, '反诈系统-回帖积分', 'antifraud.points.reply', '2', 'Y', 'admin', '2025-10-28 10:51:45', '', NULL, '用户回复一个帖子获得的积分');
INSERT INTO `sys_config` VALUES (106, '反诈系统-紧急线索响应时间', 'antifraud.clue.urgent.time', '2', 'Y', 'admin', '2025-10-28 10:51:47', '', NULL, '紧急线索要求响应时间，单位：小时');
INSERT INTO `sys_config` VALUES (107, '反诈系统-一般线索响应时间', 'antifraud.clue.normal.time', '24', 'Y', 'admin', '2025-10-28 10:51:48', '', NULL, '一般线索要求响应时间，单位：小时');
INSERT INTO `sys_config` VALUES (108, '反诈系统-每日阅读积分上限', 'antifraud.points.read.dailyMax', '20', 'Y', 'admin', '2025-10-28 10:51:50', '', NULL, '用户每日通过阅读知识获得积分的上限');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `dept_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint(20) NULL DEFAULT 0 COMMENT '父部门id',
  `ancestors` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '部门名称',
  `order_num` int(4) NULL DEFAULT 0 COMMENT '显示顺序',
  `leader` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 201 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '部门表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, 0, '0', '若依科技', 0, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-10-28 10:09:44', '', NULL);
INSERT INTO `sys_dept` VALUES (103, 100, '0,100', '研发部门', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-10-28 10:09:45', '', NULL);
INSERT INTO `sys_dept` VALUES (200, 100, '0,100', '阳光社区', 10, '张主任', '13800138001', 'yangguang@example.com', '0', '0', 'admin', '2025-10-28 10:09:48', '', NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `dict_code` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int(4) NULL DEFAULT 0 COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 259 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '字典数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (200, 1, '文章', '1', 'knowledge_content_type', '', 'primary', 'Y', '0', 'admin', '2025-10-28 10:19:30', '', NULL, '');
INSERT INTO `sys_dict_data` VALUES (210, 1, '待处理', '0', 'clue_process_status', '', 'info', 'Y', '0', 'admin', '2025-10-28 10:19:31', '', NULL, '');
INSERT INTO `sys_dict_data` VALUES (211, 1, '紧急', 'urgent', 'priority_level', '', 'danger', 'N', '0', 'admin', '2025-10-28 10:51:03', '', NULL, '需要立即处理');
INSERT INTO `sys_dict_data` VALUES (212, 2, '一般', 'normal', 'priority_level', '', 'warning', 'Y', '0', 'admin', '2025-10-28 10:51:03', '', NULL, '正常处理流程');
INSERT INTO `sys_dict_data` VALUES (213, 3, '不紧急', 'low', 'priority_level', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:03', '', NULL, '可延后处理');
INSERT INTO `sys_dict_data` VALUES (214, 1, '草稿', 'draft', 'publish_status', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:06', '', NULL, '草稿状态');
INSERT INTO `sys_dict_data` VALUES (215, 2, '待审核', 'pending', 'publish_status', '', 'warning', 'N', '0', 'admin', '2025-10-28 10:51:06', '', NULL, '等待审核');
INSERT INTO `sys_dict_data` VALUES (216, 3, '已发布', 'published', 'publish_status', '', 'success', 'Y', '0', 'admin', '2025-10-28 10:51:06', '', NULL, '已发布');
INSERT INTO `sys_dict_data` VALUES (217, 4, '已下架', 'offline', 'publish_status', '', 'danger', 'N', '0', 'admin', '2025-10-28 10:51:06', '', NULL, '已下架');
INSERT INTO `sys_dict_data` VALUES (218, 1, '通知', 'notice', 'antifraud_notice_type', '', 'primary', 'Y', '0', 'admin', '2025-10-28 10:51:08', '', NULL, '通知公告');
INSERT INTO `sys_dict_data` VALUES (219, 2, '公告', 'announcement', 'antifraud_notice_type', '', 'warning', 'N', '0', 'admin', '2025-10-28 10:51:08', '', NULL, '重要公告');
INSERT INTO `sys_dict_data` VALUES (220, 3, '活动', 'activity', 'antifraud_notice_type', '', 'success', 'N', '0', 'admin', '2025-10-28 10:51:08', '', NULL, '活动通知');
INSERT INTO `sys_dict_data` VALUES (221, 1, '分配', 'assign', 'process_type', '', 'primary', 'N', '0', 'admin', '2025-10-28 10:51:11', '', NULL, '分配线索');
INSERT INTO `sys_dict_data` VALUES (222, 2, '处理', 'process', 'process_type', '', 'warning', 'N', '0', 'admin', '2025-10-28 10:51:11', '', NULL, '正在处理');
INSERT INTO `sys_dict_data` VALUES (223, 3, '反馈', 'feedback', 'process_type', '', 'success', 'N', '0', 'admin', '2025-10-28 10:51:11', '', NULL, '反馈结果');
INSERT INTO `sys_dict_data` VALUES (224, 4, '关闭', 'close', 'process_type', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:11', '', NULL, '关闭线索');
INSERT INTO `sys_dict_data` VALUES (225, 1, '未认证', 'unverified', 'verify_status', '', 'info', 'Y', '0', 'admin', '2025-10-28 10:51:13', '', NULL, '未提交认证');
INSERT INTO `sys_dict_data` VALUES (226, 2, '审核中', 'pending', 'verify_status', '', 'warning', 'N', '0', 'admin', '2025-10-28 10:51:13', '', NULL, '审核中');
INSERT INTO `sys_dict_data` VALUES (227, 3, '已认证', 'verified', 'verify_status', '', 'success', 'N', '0', 'admin', '2025-10-28 10:51:13', '', NULL, '认证通过');
INSERT INTO `sys_dict_data` VALUES (228, 4, '已拒绝', 'rejected', 'verify_status', '', 'danger', 'N', '0', 'admin', '2025-10-28 10:51:13', '', NULL, '认证被拒绝');
INSERT INTO `sys_dict_data` VALUES (229, 1, '诈骗咨询', 'fraud', 'customer_service_type', '', 'danger', 'Y', '0', 'admin', '2025-10-28 10:51:16', '', NULL, '诈骗相关咨询');
INSERT INTO `sys_dict_data` VALUES (230, 2, '线索咨询', 'clue', 'customer_service_type', '', 'warning', 'N', '0', 'admin', '2025-10-28 10:51:16', '', NULL, '线索上报咨询');
INSERT INTO `sys_dict_data` VALUES (231, 3, '系统使用', 'system', 'customer_service_type', '', 'primary', 'N', '0', 'admin', '2025-10-28 10:51:16', '', NULL, '系统使用问题');
INSERT INTO `sys_dict_data` VALUES (232, 4, '其他', 'other', 'customer_service_type', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:16', '', NULL, '其他咨询');
INSERT INTO `sys_dict_data` VALUES (233, 1, '离线', 'offline', 'service_online_status', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:18', '', NULL, '客服离线');
INSERT INTO `sys_dict_data` VALUES (234, 2, '在线', 'online', 'service_online_status', '', 'success', 'Y', '0', 'admin', '2025-10-28 10:51:18', '', NULL, '客服在线');
INSERT INTO `sys_dict_data` VALUES (235, 3, '忙碌', 'busy', 'service_online_status', '', 'warning', 'N', '0', 'admin', '2025-10-28 10:51:18', '', NULL, '客服忙碌');
INSERT INTO `sys_dict_data` VALUES (236, 4, '离开', 'away', 'service_online_status', '', 'danger', 'N', '0', 'admin', '2025-10-28 10:51:18', '', NULL, '暂时离开');
INSERT INTO `sys_dict_data` VALUES (237, 1, '等待中', 'waiting', 'conversation_status', '', 'warning', 'N', '0', 'admin', '2025-10-28 10:51:21', '', NULL, '等待接入');
INSERT INTO `sys_dict_data` VALUES (238, 2, '进行中', 'active', 'conversation_status', '', 'success', 'Y', '0', 'admin', '2025-10-28 10:51:21', '', NULL, '会话进行中');
INSERT INTO `sys_dict_data` VALUES (239, 3, '已结束', 'ended', 'conversation_status', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:21', '', NULL, '会话已结束');
INSERT INTO `sys_dict_data` VALUES (240, 4, '已转接', 'transferred', 'conversation_status', '', 'primary', 'N', '0', 'admin', '2025-10-28 10:51:21', '', NULL, '已转接');
INSERT INTO `sys_dict_data` VALUES (241, 1, '投诉', 'complaint', 'feedback_type', '', 'danger', 'N', '0', 'admin', '2025-10-28 10:51:22', '', NULL, '用户投诉');
INSERT INTO `sys_dict_data` VALUES (242, 2, '建议', 'suggestion', 'feedback_type', '', 'primary', 'Y', '0', 'admin', '2025-10-28 10:51:22', '', NULL, '意见建议');
INSERT INTO `sys_dict_data` VALUES (243, 1, '待处理', 'pending', 'feedback_status', '', 'warning', 'Y', '0', 'admin', '2025-10-28 10:51:25', '', NULL, '待处理');
INSERT INTO `sys_dict_data` VALUES (244, 2, '处理中', 'processing', 'feedback_status', '', 'primary', 'N', '0', 'admin', '2025-10-28 10:51:25', '', NULL, '处理中');
INSERT INTO `sys_dict_data` VALUES (245, 3, '已处理', 'processed', 'feedback_status', '', 'success', 'N', '0', 'admin', '2025-10-28 10:51:25', '', NULL, '已处理');
INSERT INTO `sys_dict_data` VALUES (246, 4, '已关闭', 'closed', 'feedback_status', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:25', '', NULL, '已关闭');
INSERT INTO `sys_dict_data` VALUES (247, 1, '高', 'high', 'feedback_priority', '', 'danger', 'N', '0', 'admin', '2025-10-28 10:51:30', '', NULL, '高优先级');
INSERT INTO `sys_dict_data` VALUES (248, 2, '中', 'medium', 'feedback_priority', '', 'warning', 'Y', '0', 'admin', '2025-10-28 10:51:30', '', NULL, '中优先级');
INSERT INTO `sys_dict_data` VALUES (249, 3, '低', 'low', 'feedback_priority', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:30', '', NULL, '低优先级');
INSERT INTO `sys_dict_data` VALUES (250, 1, '文字', 'text', 'message_type', '', 'primary', 'Y', '0', 'admin', '2025-10-28 10:51:32', '', NULL, '文字消息');
INSERT INTO `sys_dict_data` VALUES (251, 2, '图片', 'image', 'message_type', '', 'success', 'N', '0', 'admin', '2025-10-28 10:51:32', '', NULL, '图片消息');
INSERT INTO `sys_dict_data` VALUES (252, 3, '语音', 'voice', 'message_type', '', 'warning', 'N', '0', 'admin', '2025-10-28 10:51:32', '', NULL, '语音消息');
INSERT INTO `sys_dict_data` VALUES (253, 4, '文件', 'file', 'message_type', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:32', '', NULL, '文件消息');
INSERT INTO `sys_dict_data` VALUES (254, 1, '诈骗识别', 'identify', 'faq_category', '', 'danger', 'N', '0', 'admin', '2025-10-28 10:51:36', '', NULL, '如何识别诈骗');
INSERT INTO `sys_dict_data` VALUES (255, 2, '防范措施', 'prevent', 'faq_category', '', 'warning', 'N', '0', 'admin', '2025-10-28 10:51:36', '', NULL, '防范措施');
INSERT INTO `sys_dict_data` VALUES (256, 3, '线索上报', 'report', 'faq_category', '', 'primary', 'Y', '0', 'admin', '2025-10-28 10:51:36', '', NULL, '线索上报问题');
INSERT INTO `sys_dict_data` VALUES (257, 4, '账号使用', 'account', 'faq_category', '', 'success', 'N', '0', 'admin', '2025-10-28 10:51:36', '', NULL, '账号使用问题');
INSERT INTO `sys_dict_data` VALUES (258, 5, '其他', 'other', 'faq_category', '', 'info', 'N', '0', 'admin', '2025-10-28 10:51:36', '', NULL, '其他问题');

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `dict_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典类型',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 115 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '字典类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (100, '知识内容类型', 'knowledge_content_type', '0', 'admin', '2025-10-28 10:19:28', '', NULL, '反诈知识内容类型');
INSERT INTO `sys_dict_type` VALUES (101, '线索处理状态', 'clue_process_status', '0', 'admin', '2025-10-28 10:19:28', '', NULL, '线索处理状态');
INSERT INTO `sys_dict_type` VALUES (102, '紧急程度', 'priority_level', '0', 'admin', '2025-10-28 10:50:43', '', NULL, '线索紧急程度等级');
INSERT INTO `sys_dict_type` VALUES (103, '发布状态', 'publish_status', '0', 'admin', '2025-10-28 10:50:44', '', NULL, '知识内容发布状态');
INSERT INTO `sys_dict_type` VALUES (104, '公告类型', 'antifraud_notice_type', '0', 'admin', '2025-10-28 10:50:44', '', NULL, '社区公告类型');
INSERT INTO `sys_dict_type` VALUES (105, '处理类型', 'process_type', '0', 'admin', '2025-10-28 10:50:45', '', NULL, '线索处理操作类型');
INSERT INTO `sys_dict_type` VALUES (106, '实名认证状态', 'verify_status', '0', 'admin', '2025-10-28 10:50:45', '', NULL, '用户实名认证状态');
INSERT INTO `sys_dict_type` VALUES (107, '咨询类型', 'customer_service_type', '0', 'admin', '2025-10-28 10:50:46', '', NULL, '在线客服咨询类型');
INSERT INTO `sys_dict_type` VALUES (108, '客服状态', 'service_online_status', '0', 'admin', '2025-10-28 10:50:47', '', NULL, '客服人员在线状态');
INSERT INTO `sys_dict_type` VALUES (109, '会话状态', 'conversation_status', '0', 'admin', '2025-10-28 10:50:48', '', NULL, '客服会话状态');
INSERT INTO `sys_dict_type` VALUES (110, '反馈类型', 'feedback_type', '0', 'admin', '2025-10-28 10:50:49', '', NULL, '投诉建议类型');
INSERT INTO `sys_dict_type` VALUES (111, '反馈状态', 'feedback_status', '0', 'admin', '2025-10-28 10:50:50', '', NULL, '投诉建议处理状态');
INSERT INTO `sys_dict_type` VALUES (112, '反馈优先级', 'feedback_priority', '0', 'admin', '2025-10-28 10:50:55', '', NULL, '投诉建议优先级');
INSERT INTO `sys_dict_type` VALUES (113, '消息类型', 'message_type', '0', 'admin', '2025-10-28 10:50:56', '', NULL, '客服消息内容类型');
INSERT INTO `sys_dict_type` VALUES (114, '常见问题分类', 'faq_category', '0', 'admin', '2025-10-28 10:50:57', '', NULL, '客服常见问题分类');

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS `sys_job`;
CREATE TABLE `sys_job`  (
  `job_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'DEFAULT',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `cron_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `misfire_policy` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '3',
  `concurrent` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `create_time` datetime NULL DEFAULT NULL,
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `update_time` datetime NULL DEFAULT NULL,
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  PRIMARY KEY (`job_id`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '定时任务调度表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2025-10-28 12:33:03', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2025-10-28 12:33:04', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2025-10-28 12:33:05', '', NULL, '');

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_job_log`;
CREATE TABLE `sys_job_log`  (
  `job_log_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `job_message` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0',
  `exception_info` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `create_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '定时任务调度日志表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`  (
  `info_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0',
  `msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `login_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`info_id`) USING BTREE,
  INDEX `idx_sys_logininfor_s`(`status` ASC) USING BTREE,
  INDEX `idx_sys_logininfor_lt`(`login_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 142 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统访问记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (100, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 14:45:02');
INSERT INTO `sys_logininfor` VALUES (101, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 16:29:53');
INSERT INTO `sys_logininfor` VALUES (102, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-28 16:31:52');
INSERT INTO `sys_logininfor` VALUES (103, 'testadmin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 16:32:00');
INSERT INTO `sys_logininfor` VALUES (104, 'testadmin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-28 16:32:17');
INSERT INTO `sys_logininfor` VALUES (105, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 16:32:30');
INSERT INTO `sys_logininfor` VALUES (106, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-28 16:32:58');
INSERT INTO `sys_logininfor` VALUES (107, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 16:33:03');
INSERT INTO `sys_logininfor` VALUES (108, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-28 16:45:35');
INSERT INTO `sys_logininfor` VALUES (109, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 16:45:49');
INSERT INTO `sys_logininfor` VALUES (110, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-28 16:46:20');
INSERT INTO `sys_logininfor` VALUES (111, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 16:46:29');
INSERT INTO `sys_logininfor` VALUES (112, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 17:22:21');
INSERT INTO `sys_logininfor` VALUES (113, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-28 17:25:21');
INSERT INTO `sys_logininfor` VALUES (114, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 17:25:33');
INSERT INTO `sys_logininfor` VALUES (115, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 21:50:06');
INSERT INTO `sys_logininfor` VALUES (116, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-28 21:50:12');
INSERT INTO `sys_logininfor` VALUES (117, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 21:50:32');
INSERT INTO `sys_logininfor` VALUES (118, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 22:03:07');
INSERT INTO `sys_logininfor` VALUES (119, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '1', '验证码错误', '2025-10-28 22:47:04');
INSERT INTO `sys_logininfor` VALUES (120, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-28 22:47:10');
INSERT INTO `sys_logininfor` VALUES (121, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-29 12:31:58');
INSERT INTO `sys_logininfor` VALUES (122, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-29 13:18:26');
INSERT INTO `sys_logininfor` VALUES (123, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-29 13:18:41');
INSERT INTO `sys_logininfor` VALUES (124, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-29 13:27:56');
INSERT INTO `sys_logininfor` VALUES (125, 'testadmin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-29 13:28:02');
INSERT INTO `sys_logininfor` VALUES (126, 'testadmin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-29 13:43:30');
INSERT INTO `sys_logininfor` VALUES (127, 'testadmin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-29 14:04:52');
INSERT INTO `sys_logininfor` VALUES (128, 'testadmin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-29 15:07:22');
INSERT INTO `sys_logininfor` VALUES (129, 'testadmin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-29 15:24:48');
INSERT INTO `sys_logininfor` VALUES (130, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-29 15:25:03');
INSERT INTO `sys_logininfor` VALUES (131, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '退出成功', '2025-10-29 15:30:23');
INSERT INTO `sys_logininfor` VALUES (132, 'test', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-29 15:30:35');
INSERT INTO `sys_logininfor` VALUES (133, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-29 20:55:25');
INSERT INTO `sys_logininfor` VALUES (134, 'test', '127.0.0.1', '内网IP', 'Firefox 13', 'Windows 10', '0', '登录成功', '2025-10-29 20:58:04');
INSERT INTO `sys_logininfor` VALUES (135, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-30 00:04:15');
INSERT INTO `sys_logininfor` VALUES (136, 'test', '127.0.0.1', '内网IP', 'Firefox 13', 'Windows 10', '0', '登录成功', '2025-10-30 00:16:08');
INSERT INTO `sys_logininfor` VALUES (137, 'testadmin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-30 00:19:05');
INSERT INTO `sys_logininfor` VALUES (138, 'testadmin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-30 01:07:58');
INSERT INTO `sys_logininfor` VALUES (139, 'test', '127.0.0.1', '内网IP', 'Firefox 13', 'Windows 10', '0', '登录成功', '2025-10-30 08:47:12');
INSERT INTO `sys_logininfor` VALUES (140, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '1', '验证码错误', '2025-10-30 08:47:55');
INSERT INTO `sys_logininfor` VALUES (141, 'admin', '127.0.0.1', '内网IP', 'Chrome 14', 'Windows 10', '0', '登录成功', '2025-10-30 08:48:04');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '菜单名称',
  `parent_id` bigint(20) NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int(4) NULL DEFAULT 0 COMMENT '显示顺序',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '组件路径',
  `query` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '路由参数',
  `route_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '路由名称',
  `is_frame` int(1) NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
  `is_cache` int(1) NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4707 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '菜单权限表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 1, 'system', NULL, '', '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2025-10-28 13:36:41', '', NULL, '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 2, 'monitor', NULL, '', '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2025-10-28 13:36:41', '', NULL, '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 3, 'tool', NULL, '', '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2025-10-28 13:36:41', '', NULL, '系统工具目录');
INSERT INTO `sys_menu` VALUES (4, '若依官网', 0, 4, 'http://ruoyi.vip', NULL, '', '', 0, 0, 'M', '1', '0', '', 'guide', 'admin', '2025-10-28 13:36:41', '', NULL, '若依官网地址');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2025-10-28 13:36:41', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2025-10-28 13:36:41', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2025-10-28 13:36:41', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2025-10-28 13:36:41', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2025-10-28 13:36:41', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2025-10-28 13:36:41', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2025-10-28 13:36:41', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2025-10-28 13:36:41', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2025-10-28 13:36:41', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2025-10-28 13:36:41', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2025-10-28 13:36:41', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2025-10-28 13:36:41', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2025-10-28 13:36:41', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2025-10-28 13:36:41', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2025-10-28 13:36:41', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2025-10-28 13:36:41', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2025-10-28 13:36:41', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2025-10-28 13:36:41', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2025-10-28 13:36:41', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2025-10-28 13:36:41', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000, '用户查询', 100, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1001, '用户新增', 100, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户修改', 100, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户删除', 100, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户导出', 100, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导入', 100, 6, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '重置密码', 100, 7, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '日志导出', 500, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '登录查询', 501, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录删除', 501, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '日志导出', 501, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '账户解锁', 501, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '任务查询', 110, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务新增', 110, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务修改', 110, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务删除', 110, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '状态修改', 110, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '任务导出', 110, 6, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 116, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 116, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 116, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 116, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 116, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 116, 6, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2025-10-28 13:36:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2000, '知识管理', 0, 1, 'knowledge', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'education', 'admin', '2025-10-28 10:58:00', '', NULL, '反诈知识管理菜单');
INSERT INTO `sys_menu` VALUES (2001, '知识分类管理', 2000, 1, 'category', 'antifraud/knowledge/category/index', NULL, '', 1, 0, 'C', '0', '0', 'antifraud:knowledge:category:list', 'tree', 'admin', '2025-10-28 10:58:08', '', NULL, '知识分类管理菜单');
INSERT INTO `sys_menu` VALUES (2002, '知识分类查询', 2001, 1, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:category:query', '#', 'admin', '2025-10-28 10:58:15', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2003, '知识分类新增', 2001, 2, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:category:add', '#', 'admin', '2025-10-28 10:58:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2004, '知识分类修改', 2001, 3, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:category:edit', '#', 'admin', '2025-10-28 10:58:18', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2005, '知识分类删除', 2001, 4, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:category:remove', '#', 'admin', '2025-10-28 10:58:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2006, '知识分类导出', 2001, 5, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:category:export', '#', 'admin', '2025-10-28 10:58:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2007, '知识内容管理', 2000, 2, 'content', 'antifraud/knowledge/index', NULL, '', 1, 0, 'C', '0', '0', 'antifraud:knowledge:list', 'documentation', 'admin', '2025-10-28 11:49:34', '', NULL, '知识内容管理菜单');
INSERT INTO `sys_menu` VALUES (2008, '知识查询', 2007, 1, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:query', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2009, '知识新增', 2007, 2, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:add', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2010, '知识修改', 2007, 3, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:edit', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2011, '知识删除', 2007, 4, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:remove', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2012, '知识审核', 2007, 5, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:audit', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2013, '知识发布', 2007, 6, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:publish', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2014, '知识下架', 2007, 7, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:offline', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2015, '知识置顶', 2007, 8, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:top', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2016, '知识推荐', 2007, 9, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:recommend', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2017, '知识导出', 2007, 10, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:knowledge:export', '#', 'admin', '2025-10-28 11:49:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2018, '知识收藏管理', 2000, 3, '/antifraud/knowledge/collect', 'antifraud/knowledge/collect/index', NULL, NULL, 1, 0, 'C', '0', '0', 'antifraud:collect:list', 'star', 'admin', '2025-10-28 14:31:43', '', NULL, '知识收藏管理菜单');
INSERT INTO `sys_menu` VALUES (2019, '收藏查询', 2018, 1, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:collect:query', '#', 'admin', '2025-10-28 14:31:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2020, '收藏删除', 2018, 2, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:collect:remove', '#', 'admin', '2025-10-28 14:31:45', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2021, '收藏导出', 2018, 3, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:collect:export', '#', 'admin', '2025-10-28 14:31:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2022, '知识评论管理', 2000, 4, '/antifraud/knowledge/comment', 'antifraud/knowledge/comment/index', NULL, NULL, 1, 0, 'C', '0', '0', 'antifraud:comment:list', 'message', 'admin', '2025-10-28 14:31:47', '', NULL, '知识评论管理菜单');
INSERT INTO `sys_menu` VALUES (2023, '评论查询', 2022, 1, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:comment:query', '#', 'admin', '2025-10-28 14:31:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2024, '评论删除', 2022, 2, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:comment:remove', '#', 'admin', '2025-10-28 14:31:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2025, '评论审核', 2022, 3, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:comment:audit', '#', 'admin', '2025-10-28 14:31:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2026, '评论点赞', 2022, 4, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:comment:like', '#', 'admin', '2025-10-28 14:31:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2027, '评论导出', 2022, 5, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:comment:export', '#', 'admin', '2025-10-28 14:31:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2100, '社区互动', 0, 6, 'community', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'peoples', 'admin', '2025-10-28 15:21:02', '', NULL, '社区论坛和公告');
INSERT INTO `sys_menu` VALUES (2101, '论坛管理', 2100, 1, 'forum', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'message', 'admin', '2025-10-28 15:21:11', '', NULL, '论坛板块和帖子管理');
INSERT INTO `sys_menu` VALUES (2102, '板块管理', 2101, 1, 'board', 'antifraud/forum/board/index', NULL, '', 1, 0, 'C', '0', '0', 'antifraud:forum:board:list', 'table', 'admin', '2025-10-28 15:21:11', '', NULL, '论坛板块管理');
INSERT INTO `sys_menu` VALUES (2103, '板块查询', 2102, 1, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:board:query', '#', 'admin', '2025-10-28 15:21:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2104, '板块新增', 2102, 2, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:board:add', '#', 'admin', '2025-10-28 15:21:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2105, '板块修改', 2102, 3, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:board:edit', '#', 'admin', '2025-10-28 15:21:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2106, '板块删除', 2102, 4, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:board:remove', '#', 'admin', '2025-10-28 15:21:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2107, '板块导出', 2102, 5, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:board:export', '#', 'admin', '2025-10-28 15:21:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2110, '帖子管理', 2101, 2, 'post', 'antifraud/forum/post/index', NULL, '', 1, 0, 'C', '0', '0', 'antifraud:forum:post:list', 'edit', 'admin', '2025-10-29 13:27:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2120, '公告管理', 2100, 2, 'notice', 'antifraud/notice/index', NULL, '', 1, 0, 'C', '0', '0', 'antifraud:notice:list', 'message', 'admin', '2025-10-28 15:21:19', '', NULL, '社区公告管理');
INSERT INTO `sys_menu` VALUES (2121, '公告查询', 2120, 1, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:notice:query', '#', 'admin', '2025-10-28 15:21:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2122, '公告新增', 2120, 2, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:notice:add', '#', 'admin', '2025-10-28 15:21:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2123, '公告修改', 2120, 3, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:notice:edit', '#', 'admin', '2025-10-28 15:21:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2124, '公告删除', 2120, 4, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:notice:remove', '#', 'admin', '2025-10-28 15:21:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2125, '公告导出', 2120, 5, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:notice:export', '#', 'admin', '2025-10-28 15:21:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3000, '线索管理', 0, 2, '/antifraud/clue', NULL, NULL, NULL, 1, 0, 'M', '0', '0', '', 'guide', 'admin', '2025-10-28 14:54:22', '', NULL, '线索管理菜单');
INSERT INTO `sys_menu` VALUES (3001, '线索分类管理', 3000, 1, '/antifraud/clue/category', 'antifraud/clue/category/index', NULL, NULL, 1, 0, 'C', '0', '0', 'antifraud:clue:category:list', 'tree', 'admin', '2025-10-28 14:54:27', '', NULL, '线索分类管理菜单');
INSERT INTO `sys_menu` VALUES (3002, '线索分类查询', 3001, 1, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:category:query', '#', 'admin', '2025-10-28 14:54:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3003, '线索分类新增', 3001, 2, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:category:add', '#', 'admin', '2025-10-28 14:54:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3004, '线索分类修改', 3001, 3, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:category:edit', '#', 'admin', '2025-10-28 14:54:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3005, '线索分类删除', 3001, 4, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:category:remove', '#', 'admin', '2025-10-28 14:54:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3006, '线索分类导出', 3001, 5, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:category:export', '#', 'admin', '2025-10-28 14:54:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3007, '线索信息管理', 3000, 2, '/antifraud/clue/index', 'antifraud/clue/index', NULL, NULL, 1, 0, 'C', '0', '0', 'antifraud:clue:list', 'list', 'admin', '2025-10-28 14:54:32', '', NULL, '线索信息管理菜单');
INSERT INTO `sys_menu` VALUES (3008, '线索查询', 3007, 1, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:query', '#', 'admin', '2025-10-28 14:54:32', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3009, '线索新增', 3007, 2, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:add', '#', 'admin', '2025-10-28 14:54:32', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3010, '线索修改', 3007, 3, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:edit', '#', 'admin', '2025-10-28 14:54:32', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3011, '线索删除', 3007, 4, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:remove', '#', 'admin', '2025-10-28 14:54:32', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3012, '线索导出', 3007, 5, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:export', '#', 'admin', '2025-10-28 14:54:32', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3013, '线索分配', 3007, 6, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:assign', '#', 'admin', '2025-10-28 14:54:32', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3014, '线索处理', 3007, 7, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:process', '#', 'admin', '2025-10-28 14:54:32', '', NULL, '');
INSERT INTO `sys_menu` VALUES (3016, '线索关闭', 3007, 9, '#', '', NULL, NULL, 1, 0, 'F', '0', '0', 'antifraud:clue:close', '#', 'admin', '2025-10-28 14:54:32', '', NULL, '');
INSERT INTO `sys_menu` VALUES (4000, '前台门户', 0, 10, 'portal', NULL, NULL, '', 1, 0, 'M', '1', '0', '', 'guide', 'admin', '2025-10-28 15:44:30', '', NULL, '前台用户访问的功能菜单');
INSERT INTO `sys_menu` VALUES (4100, '反诈知识', 4000, 1, 'knowledge', 'portal/knowledge/index', NULL, '', 1, 0, 'C', '0', '0', NULL, 'education', 'admin', '2025-10-28 15:44:40', '', NULL, '浏览反诈知识');
INSERT INTO `sys_menu` VALUES (4101, '知识详情', 4100, 1, 'detail', 'portal/knowledge/detail', NULL, '', 1, 0, 'C', '1', '0', NULL, '#', 'admin', '2025-10-28 15:44:40', '', NULL, '知识详情页');
INSERT INTO `sys_menu` VALUES (4102, '我的收藏', 4100, 2, 'collect', 'portal/knowledge/collect', NULL, '', 1, 0, 'C', '0', '0', NULL, 'star', 'admin', '2025-10-28 15:44:40', '', NULL, '我收藏的知识');
INSERT INTO `sys_menu` VALUES (4200, '线索上报', 4000, 2, 'submit', 'portal/clue/submit', NULL, '', 1, 0, 'C', '0', '0', NULL, 'form', 'admin', '2025-10-28 15:44:53', '', NULL, '上报诈骗线索');
INSERT INTO `sys_menu` VALUES (4201, '我的线索', 4000, 1, 'my', 'portal/clue/my', NULL, '', 1, 0, 'C', '0', '0', NULL, 'list', 'admin', '2025-10-28 15:44:53', '', NULL, '查看我的线索');
INSERT INTO `sys_menu` VALUES (4202, '线索详情', 4200, 2, 'detail', 'portal/clue/detail', NULL, '', 1, 0, 'C', '1', '0', NULL, '#', 'admin', '2025-10-28 15:44:53', '', NULL, '线索详情页');
INSERT INTO `sys_menu` VALUES (4300, '社区论坛', 4000, 3, 'forum', 'portal/forum/index', NULL, '', 1, 0, 'C', '0', '0', NULL, 'peoples', 'admin', '2025-10-28 22:39:05', '', NULL, '社区论坛首页');
INSERT INTO `sys_menu` VALUES (4301, '我的帖子', 4000, 4, 'my-posts', 'portal/forum/my', NULL, '', 1, 0, 'C', '0', '0', NULL, 'edit', 'admin', '2025-10-28 22:39:07', '', NULL, '我的帖子列表');
INSERT INTO `sys_menu` VALUES (4400, '社区公告', 4000, 5, 'notice', 'portal/notice/index', NULL, '', 1, 0, 'C', '0', '0', NULL, 'bell', 'admin', '2025-10-28 22:39:09', '', NULL, '社区公告列表');
INSERT INTO `sys_menu` VALUES (4702, '帖子查询', 2110, 1, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:post:query', '', '', '2025-10-29 14:46:18', '', NULL, '');
INSERT INTO `sys_menu` VALUES (4703, '帖子删除', 2110, 2, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:post:remove', '', '', '2025-10-29 14:46:22', '', NULL, '');
INSERT INTO `sys_menu` VALUES (4704, '帖子审核', 2110, 3, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:post:audit', '', '', '2025-10-29 14:46:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (4705, '帖子置顶', 2110, 4, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:post:top', '', '', '2025-10-29 14:53:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (4706, '帖子精华', 2110, 5, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'antifraud:forum:post:essence', '', '', '2025-10-29 14:53:26', '', NULL, '');

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`  (
  `notice_id` int(4) NOT NULL AUTO_INCREMENT,
  `notice_title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `notice_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `notice_content` longblob NULL,
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `create_time` datetime NULL DEFAULT NULL,
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `update_time` datetime NULL DEFAULT NULL,
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '通知公告表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice` VALUES (1, '温馨提醒：2018-07-01 若依新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin', '2025-10-28 13:43:50', '', NULL, '管理员');
INSERT INTO `sys_notice` VALUES (2, '维护通知：2018-07-01 若依系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2025-10-28 13:43:51', '', NULL, '管理员');

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `oper_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `business_type` int(2) NULL DEFAULT 0,
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `operator_type` int(1) NULL DEFAULT 0,
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `oper_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `oper_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `oper_param` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `json_result` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `status` int(1) NULL DEFAULT 0,
  `error_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `oper_time` datetime NULL DEFAULT NULL,
  `cost_time` bigint(20) NULL DEFAULT 0,
  PRIMARY KEY (`oper_id`) USING BTREE,
  INDEX `idx_sys_oper_log_bt`(`business_type` ASC) USING BTREE,
  INDEX `idx_sys_oper_log_s`(`status` ASC) USING BTREE,
  INDEX `idx_sys_oper_log_ot`(`oper_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 120 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '操作日志记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (100, '线索信息', 1, 'com.ruoyi.web.controller.antifraud.AntiFraudClueController.add()', 'POST', 1, 'admin', '研发部门', '/antifraud/clue', '127.0.0.1', '内网IP', '{\"categoryId\":1,\"clueNo\":\"CLUE202510280001\",\"contactInfo\":\"15512345678\",\"createTime\":\"2025-10-28 15:06:45\",\"description\":\"测试\",\"id\":1,\"isAnonymous\":\"0\",\"location\":\"测试\",\"occurTime\":\"2025-10-28 15:06:38\",\"params\":{},\"priorityLevel\":\"2\",\"processStatus\":\"0\",\"remark\":\"测试测试\",\"submitTime\":\"2025-10-28 15:06:45\",\"title\":\"测试\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-28 15:06:46', 72);
INSERT INTO `sys_oper_log` VALUES (101, '用户管理', 1, 'com.ruoyi.web.controller.system.SysUserController.add()', 'POST', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptId\":200,\"nickName\":\"test\",\"params\":{},\"postIds\":[],\"roleIds\":[4],\"status\":\"0\",\"userId\":100,\"userName\":\"test\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-28 16:31:23', 192);
INSERT INTO `sys_oper_log` VALUES (102, '用户管理', 1, 'com.ruoyi.web.controller.system.SysUserController.add()', 'POST', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"nickName\":\"testadmin\",\"params\":{},\"postIds\":[],\"roleIds\":[3],\"status\":\"0\",\"userId\":101,\"userName\":\"testadmin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-28 16:31:39', 123);
INSERT INTO `sys_oper_log` VALUES (103, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"avatar\":\"\",\"createBy\":\"admin\",\"createTime\":\"2025-10-28 16:31:39\",\"delFlag\":\"0\",\"deptId\":200,\"email\":\"\",\"loginDate\":\"2025-10-28 16:32:00\",\"loginIp\":\"127.0.0.1\",\"nickName\":\"testadmin\",\"params\":{},\"phonenumber\":\"\",\"postIds\":[],\"roleIds\":[3],\"roles\":[{\"admin\":false,\"dataScope\":\"2\",\"deptCheckStrictly\":false,\"flag\":false,\"menuCheckStrictly\":false,\"params\":{},\"roleId\":3,\"roleKey\":\"community_admin\",\"roleName\":\"社区管理员\",\"roleSort\":3,\"status\":\"0\"}],\"sex\":\"0\",\"status\":\"0\",\"updateBy\":\"admin\",\"userId\":101,\"userName\":\"testadmin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-28 16:33:23', 43);
INSERT INTO `sys_oper_log` VALUES (104, '线索上报', 1, 'com.ruoyi.web.controller.portal.PortalClueController.submit()', 'POST', 1, 'test', '阳光社区', '/portal/clue/submit', '127.0.0.1', '内网IP', '{\"categoryId\":2,\"clueNo\":\"CLUE202510290001\",\"contactInfo\":\"15512345678\",\"createTime\":\"2025-10-29 13:08:30\",\"description\":\"这是线索上报测试这是线索上报测试这是线索上报测试这是线索上报测试这是线索上报测试\",\"evidenceFiles\":\"\",\"id\":2,\"isAnonymous\":\"0\",\"location\":\"测试地址\",\"occurTime\":\"2025-10-29 13:08:14\",\"params\":{},\"priorityLevel\":\"2\",\"processStatus\":\"0\",\"submitTime\":\"2025-10-29 13:08:30\",\"submitUserId\":100,\"submitUserName\":\"test\",\"title\":\"这是线索上报测试\"}', '{\"msg\":\"线索上报成功，感谢您的贡献！我们会尽快处理\",\"code\":200}', 0, NULL, '2025-10-29 13:08:30', 51);
INSERT INTO `sys_oper_log` VALUES (105, '反诈知识', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudKnowledgeController.edit()', 'PUT', 1, 'admin', '研发部门', '/antifraud/knowledge', '127.0.0.1', '内网IP', '{\"author\":\"李警官\",\"categoryId\":11,\"categoryName\":\"冒充公检法\",\"collectCount\":0,\"content\":\"<h2>诈骗特征</h2><p>不法分子冒充公检法工作人员,声称受害人涉嫌犯罪...</p><h2>识别方法</h2><p>1. 公检法不会电话办案<br/>2. 不会要求转账到安全账户<br/>3. 及时报警核实</p>\",\"contentType\":\"1\",\"coverImage\":\"/profile/upload/2025/10/29/流萤_20251029205616A001.jpg\",\"createBy\":\"admin\",\"createTime\":\"2025-10-28 16:21:03\",\"id\":4,\"isRecommend\":\"0\",\"isTop\":\"1\",\"likeCount\":0,\"params\":{},\"publishStatus\":\"2\",\"publishTime\":\"2025-10-28 16:21:03\",\"shareCount\":0,\"source\":\"反诈中心\",\"tags\":\"冒充公检法,识别,防范\",\"title\":\"如何识别冒充公检法诈骗\",\"updateBy\":\"admin\",\"updateTime\":\"2025-10-29 20:56:19\",\"viewCount\":0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-29 20:56:19', 128);
INSERT INTO `sys_oper_log` VALUES (106, '反诈知识', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudKnowledgeController.edit()', 'PUT', 1, 'admin', '研发部门', '/antifraud/knowledge', '127.0.0.1', '内网IP', '{\"author\":\"李警官\",\"categoryId\":11,\"categoryName\":\"冒充公检法\",\"collectCount\":0,\"content\":\"<h2>诈骗特征</h2><p>不法分子冒充公检法工作人员,声称受害人涉嫌犯罪...</p><h2>识别方法</h2><p>1. 公检法不会电话办案<br/>2. 不会要求转账到安全账户<br/>3. 及时报警核实</p>\",\"contentType\":\"1\",\"coverImage\":\"http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/14b99ca793884db9a19c311019846700.jpg\",\"createBy\":\"admin\",\"createTime\":\"2025-10-28 16:21:03\",\"id\":4,\"isRecommend\":\"0\",\"isTop\":\"1\",\"likeCount\":0,\"params\":{},\"publishStatus\":\"2\",\"publishTime\":\"2025-10-28 16:21:03\",\"shareCount\":0,\"source\":\"反诈中心\",\"tags\":\"冒充公检法,识别,防范\",\"title\":\"如何识别冒充公检法诈骗\",\"updateBy\":\"admin\",\"updateTime\":\"2025-10-30 00:14:42\",\"viewCount\":1}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 00:14:42', 132);
INSERT INTO `sys_oper_log` VALUES (107, '反诈知识', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudKnowledgeController.edit()', 'PUT', 1, 'admin', '研发部门', '/antifraud/knowledge', '127.0.0.1', '内网IP', '{\"author\":\"王警官\",\"categoryId\":3,\"categoryName\":\"金融诈骗\",\"collectCount\":0,\"content\":\"<h2>真实案例</h2><p>2024年1月,张女士被所谓的\\\"投资专家\\\"诱导投资虚拟货币...</p><h2>防范建议</h2><p>1. 不要轻信高收益承诺<br/>2. 核实平台资质<br/>3. 谨慎投资</p>\",\"contentType\":\"4\",\"coverImage\":\"http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/5bd1c046f8834d2588994d83ca318a58.jpg\",\"createBy\":\"admin\",\"createTime\":\"2025-10-28 16:21:03\",\"id\":3,\"isRecommend\":\"1\",\"isTop\":\"1\",\"likeCount\":0,\"params\":{},\"publishStatus\":\"2\",\"publishTime\":\"2025-10-28 16:21:03\",\"shareCount\":0,\"source\":\"反诈大队\",\"tags\":\"投资理财,案例,警示\",\"title\":\"投资理财诈骗案例警示\",\"updateBy\":\"admin\",\"updateTime\":\"2025-10-30 00:15:02\",\"viewCount\":0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 00:15:02', 99);
INSERT INTO `sys_oper_log` VALUES (108, '反诈知识', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudKnowledgeController.edit()', 'PUT', 1, 'admin', '研发部门', '/antifraud/knowledge', '127.0.0.1', '内网IP', '{\"auditBy\":\"admin\",\"auditRemark\":\"内容优质,审核通过\",\"auditTime\":\"2025-10-28 16:21:17\",\"author\":\"制作组\",\"categoryId\":2,\"categoryName\":\"网络诈骗\",\"collectCount\":0,\"content\":\"\",\"contentType\":\"3\",\"coverImage\":\"http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/ff755905818146718aa53e00caf4335e.png\",\"createBy\":\"admin\",\"createTime\":\"2025-10-28 16:21:03\",\"id\":5,\"isRecommend\":\"1\",\"isTop\":\"0\",\"likeCount\":0,\"params\":{},\"publishStatus\":\"2\",\"publishTime\":\"2025-10-28 16:21:17\",\"shareCount\":0,\"source\":\"反诈中心\",\"tags\":\"视频,宣传,防范\",\"title\":\"防范电信诈骗宣传视频\",\"updateBy\":\"admin\",\"updateTime\":\"2025-10-30 00:15:19\",\"viewCount\":0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 00:15:19', 27);
INSERT INTO `sys_oper_log` VALUES (109, '反诈知识', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudKnowledgeController.edit()', 'PUT', 1, 'admin', '研发部门', '/antifraud/knowledge', '127.0.0.1', '内网IP', '{\"author\":\"设计部\",\"categoryId\":3,\"categoryName\":\"金融诈骗\",\"collectCount\":0,\"content\":\"\",\"contentType\":\"2\",\"coverImage\":\"http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/50fa86139f87432192f0d9d352ecc12f.jpg\",\"createBy\":\"admin\",\"createTime\":\"2025-10-28 16:21:03\",\"id\":6,\"isRecommend\":\"0\",\"isTop\":\"0\",\"likeCount\":0,\"params\":{},\"publishStatus\":\"3\",\"publishTime\":\"2025-10-28 16:21:03\",\"shareCount\":0,\"source\":\"反诈中心\",\"tags\":\"图片,金融诈骗,图解\",\"title\":\"常见金融诈骗手法图解\",\"updateBy\":\"admin\",\"updateTime\":\"2025-10-30 00:15:30\",\"viewCount\":0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 00:15:30', 12);
INSERT INTO `sys_oper_log` VALUES (110, '反诈知识', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudKnowledgeController.edit()', 'PUT', 1, 'admin', '研发部门', '/antifraud/knowledge', '127.0.0.1', '内网IP', '{\"author\":\"反诈中心\",\"categoryId\":2,\"categoryName\":\"网络诈骗\",\"collectCount\":0,\"content\":\"<h2>什么是网络购物诈骗</h2><p>网络购物诈骗是指不法分子利用虚假网络购物平台或冒充正规电商进行诈骗的行为...</p><h2>常见手法</h2><p>1. 低价诱惑<br/>2. 虚假客服<br/>3. 钓鱼网站</p>\",\"contentType\":\"1\",\"coverImage\":\"http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/1dfd813967a04370b890ab710c0e163f.jpg\",\"createBy\":\"admin\",\"createTime\":\"2025-10-28 16:21:03\",\"id\":2,\"isRecommend\":\"1\",\"isTop\":\"0\",\"likeCount\":0,\"params\":{},\"publishStatus\":\"2\",\"publishTime\":\"2025-10-28 16:21:03\",\"shareCount\":0,\"source\":\"公安部\",\"tags\":\"网络购物,防范,反诈\",\"title\":\"网络购物诈骗防范指南\",\"updateBy\":\"admin\",\"updateTime\":\"2025-10-30 00:15:41\",\"viewCount\":1}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 00:15:41', 55);
INSERT INTO `sys_oper_log` VALUES (111, '反诈知识', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudKnowledgeController.edit()', 'PUT', 1, 'admin', '研发部门', '/antifraud/knowledge', '127.0.0.1', '内网IP', '{\"author\":\"test\",\"categoryId\":2,\"categoryName\":\"网络诈骗\",\"collectCount\":0,\"content\":\"<p>这是测试文章的测试内容，主要是测试文章是否能正常发布</p>\",\"contentType\":\"1\",\"coverImage\":\"http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/89cef70cf8304313bf3fdca130ef2798.png\",\"createBy\":\"admin\",\"createTime\":\"2025-10-28 13:41:35\",\"id\":1,\"isRecommend\":\"0\",\"isTop\":\"0\",\"likeCount\":0,\"params\":{},\"publishStatus\":\"0\",\"remark\":\"test\",\"shareCount\":0,\"source\":\"test\",\"tags\":\"test\",\"title\":\"测试文档\",\"updateBy\":\"admin\",\"updateTime\":\"2025-10-30 00:15:53\",\"viewCount\":0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 00:15:53', 15);
INSERT INTO `sys_oper_log` VALUES (112, '线索上报', 1, 'com.ruoyi.web.controller.portal.PortalClueController.submit()', 'POST', 1, 'test', '阳光社区', '/portal/clue/submit', '127.0.0.1', '内网IP', '{\"categoryId\":2,\"clueNo\":\"CLUE202510300001\",\"contactInfo\":\"15512345678\",\"createTime\":\"2025-10-30 00:18:04\",\"description\":\"可疑短信测试线索上报11223344，这是线索测试\",\"evidenceFiles\":\"http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/30/1462e69b21e54b9e81e7f163c7fc3125.docx\",\"id\":3,\"isAnonymous\":\"0\",\"location\":\"\",\"params\":{},\"priorityLevel\":\"3\",\"processStatus\":\"0\",\"submitTime\":\"2025-10-30 00:18:04\",\"submitUserId\":100,\"submitUserName\":\"test\",\"title\":\"可疑短信测试线索上报11223344\"}', '{\"msg\":\"线索上报成功，感谢您的贡献！我们会尽快处理\",\"code\":200}', 0, NULL, '2025-10-30 00:18:05', 89);
INSERT INTO `sys_oper_log` VALUES (113, '分配线索', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudClueController.assign()', 'PUT', 1, 'admin', '研发部门', '/antifraud/clue/assign/3/101', '127.0.0.1', '内网IP', '3 101 {\"processContent\":\"\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'process_content\' doesn\'t have a default value\r\n### The error may exist in file [E:\\code\\ruoyi\\RuoYi\\ruoyi-antifraud\\target\\classes\\mapper\\antifraud\\AntiFraudClueProcessMapper.xml]\r\n### The error may involve com.ruoyi.antifraud.mapper.AntiFraudClueProcessMapper.insertAntiFraudClueProcess-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into anti_fraud_clue_process          ( clue_id,             process_type,                                       process_by,             process_time )           values ( ?,             ?,                                       ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'process_content\' doesn\'t have a default value\n; Field \'process_content\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'process_content\' doesn\'t have a default value', '2025-10-30 00:30:16', 118);
INSERT INTO `sys_oper_log` VALUES (114, '分配线索', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudClueController.assign()', 'PUT', 1, 'admin', '研发部门', '/antifraud/clue/assign/3/1', '127.0.0.1', '内网IP', '3 1 {\"processContent\":\"\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'process_content\' doesn\'t have a default value\r\n### The error may exist in file [E:\\code\\ruoyi\\RuoYi\\ruoyi-antifraud\\target\\classes\\mapper\\antifraud\\AntiFraudClueProcessMapper.xml]\r\n### The error may involve com.ruoyi.antifraud.mapper.AntiFraudClueProcessMapper.insertAntiFraudClueProcess-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into anti_fraud_clue_process          ( clue_id,             process_type,                          process_result,                                                                              process_by,             process_user_id,             process_time )           values ( ?,             ?,                          ?,                                                                              ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'process_content\' doesn\'t have a default value\n; Field \'process_content\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'process_content\' doesn\'t have a default value', '2025-10-30 08:48:48', 147);
INSERT INTO `sys_oper_log` VALUES (115, '处理线索', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudClueController.process()', 'PUT', 1, 'admin', '研发部门', '/antifraud/clue/process/3', '127.0.0.1', '内网IP', '3 {\"processResult\":\"测试处理结果测试处理结果测试处理结果\",\"processContent\":\"测试处理结果测试处理结果测试处理结果\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 08:58:49', 67);
INSERT INTO `sys_oper_log` VALUES (116, '分配线索', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudClueController.assign()', 'PUT', 1, 'admin', '研发部门', '/antifraud/clue/assign/1/101', '127.0.0.1', '内网IP', '1 101 {\"processContent\":\"\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'process_content\' doesn\'t have a default value\r\n### The error may exist in file [E:\\code\\ruoyi\\RuoYi\\ruoyi-antifraud\\target\\classes\\mapper\\antifraud\\AntiFraudClueProcessMapper.xml]\r\n### The error may involve com.ruoyi.antifraud.mapper.AntiFraudClueProcessMapper.insertAntiFraudClueProcess-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into anti_fraud_clue_process          ( clue_id,             process_type,                          process_result,                                                                              process_by,             process_user_id,             process_time )           values ( ?,             ?,                          ?,                                                                              ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'process_content\' doesn\'t have a default value\n; Field \'process_content\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'process_content\' doesn\'t have a default value', '2025-10-30 08:59:11', 85);
INSERT INTO `sys_oper_log` VALUES (117, '审核线索处理', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudClueController.auditProcess()', 'PUT', 1, 'admin', '研发部门', '/antifraud/clue/audit/1', '127.0.0.1', '内网IP', '1 {\"auditStatus\":\"2\",\"auditRemark\":\"审核不通过\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 09:12:36', 59);
INSERT INTO `sys_oper_log` VALUES (118, '处理线索', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudClueController.process()', 'PUT', 1, 'admin', '研发部门', '/antifraud/clue/process/3', '127.0.0.1', '内网IP', '3 {\"processResult\":\"第二次测试结果处理第二次测试结果处理第二次测试结果处理\",\"processContent\":\"第二次测试结果处理第二次测试结果处理第二次测试结果处理\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 09:13:25', 88);
INSERT INTO `sys_oper_log` VALUES (119, '审核线索处理', 2, 'com.ruoyi.web.controller.antifraud.AntiFraudClueController.auditProcess()', 'PUT', 1, 'admin', '研发部门', '/antifraud/clue/audit/2', '127.0.0.1', '内网IP', '2 {\"auditStatus\":\"1\",\"auditRemark\":\"测试审核同意\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-10-30 09:18:05', 114);

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`  (
  `post_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `post_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `post_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `post_sort` int(4) NOT NULL,
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `create_time` datetime NULL DEFAULT NULL,
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `update_time` datetime NULL DEFAULT NULL,
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '岗位信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2025-10-28 13:43:22', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2025-10-28 13:43:22', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2025-10-28 13:43:23', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2025-10-28 13:43:24', '', NULL, '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色权限字符串',
  `role_sort` int(4) NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '部门树选择项是否关联显示',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 103 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2025-10-28 10:09:47', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (3, '社区管理员', 'community_admin', 3, '2', 1, 1, '0', '0', 'admin', '2025-10-28 10:09:49', '', NULL, '社区管理员，拥有社区内容审核、管理权限，但无系统配置权限');
INSERT INTO `sys_role` VALUES (4, '普通用户', 'normal_user', 3, '1', 1, 1, '0', '0', 'admin', '2025-10-28 15:41:44', '', NULL, '社区普通用户，只能访问前台功能');
INSERT INTO `sys_role` VALUES (100, '知识管理员', 'knowledge_admin', 4, '1', 1, 1, '0', '0', 'admin', '2025-10-30 00:45:13', '', NULL, '负责反诈知识管理，包括知识分类、知识内容、知识审核等');
INSERT INTO `sys_role` VALUES (101, '线索管理员', 'clue_admin', 5, '1', 1, 1, '0', '0', 'admin', '2025-10-30 00:45:13', '', NULL, '负责线索管理，包括线索分类、线索处理、线索审核等');
INSERT INTO `sys_role` VALUES (102, '社区互动管理员', 'forum_admin', 6, '1', 1, 1, '0', '0', 'admin', '2025-10-30 00:45:13', '', NULL, '负责社区互动管理，包括论坛板块、帖子管理、公告管理等');

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `dept_id` bigint(20) NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色和部门关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `menu_id` bigint(20) NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (1, 2018);
INSERT INTO `sys_role_menu` VALUES (1, 2019);
INSERT INTO `sys_role_menu` VALUES (1, 2020);
INSERT INTO `sys_role_menu` VALUES (1, 2021);
INSERT INTO `sys_role_menu` VALUES (1, 2022);
INSERT INTO `sys_role_menu` VALUES (1, 2023);
INSERT INTO `sys_role_menu` VALUES (1, 2024);
INSERT INTO `sys_role_menu` VALUES (1, 2025);
INSERT INTO `sys_role_menu` VALUES (1, 2026);
INSERT INTO `sys_role_menu` VALUES (1, 2027);
INSERT INTO `sys_role_menu` VALUES (1, 2100);
INSERT INTO `sys_role_menu` VALUES (1, 2101);
INSERT INTO `sys_role_menu` VALUES (1, 2102);
INSERT INTO `sys_role_menu` VALUES (1, 2103);
INSERT INTO `sys_role_menu` VALUES (1, 2104);
INSERT INTO `sys_role_menu` VALUES (1, 2105);
INSERT INTO `sys_role_menu` VALUES (1, 2106);
INSERT INTO `sys_role_menu` VALUES (1, 2107);
INSERT INTO `sys_role_menu` VALUES (1, 2110);
INSERT INTO `sys_role_menu` VALUES (1, 2120);
INSERT INTO `sys_role_menu` VALUES (1, 2121);
INSERT INTO `sys_role_menu` VALUES (1, 2122);
INSERT INTO `sys_role_menu` VALUES (1, 2123);
INSERT INTO `sys_role_menu` VALUES (1, 2124);
INSERT INTO `sys_role_menu` VALUES (1, 2125);
INSERT INTO `sys_role_menu` VALUES (1, 3000);
INSERT INTO `sys_role_menu` VALUES (1, 3001);
INSERT INTO `sys_role_menu` VALUES (1, 3002);
INSERT INTO `sys_role_menu` VALUES (1, 3003);
INSERT INTO `sys_role_menu` VALUES (1, 3004);
INSERT INTO `sys_role_menu` VALUES (1, 3005);
INSERT INTO `sys_role_menu` VALUES (1, 3006);
INSERT INTO `sys_role_menu` VALUES (1, 3007);
INSERT INTO `sys_role_menu` VALUES (1, 3008);
INSERT INTO `sys_role_menu` VALUES (1, 3009);
INSERT INTO `sys_role_menu` VALUES (1, 3010);
INSERT INTO `sys_role_menu` VALUES (1, 3011);
INSERT INTO `sys_role_menu` VALUES (1, 3012);
INSERT INTO `sys_role_menu` VALUES (1, 3013);
INSERT INTO `sys_role_menu` VALUES (1, 3014);
INSERT INTO `sys_role_menu` VALUES (1, 3016);
INSERT INTO `sys_role_menu` VALUES (1, 4100);
INSERT INTO `sys_role_menu` VALUES (1, 4101);
INSERT INTO `sys_role_menu` VALUES (1, 4102);
INSERT INTO `sys_role_menu` VALUES (1, 4200);
INSERT INTO `sys_role_menu` VALUES (1, 4201);
INSERT INTO `sys_role_menu` VALUES (1, 4202);
INSERT INTO `sys_role_menu` VALUES (2, 2110);
INSERT INTO `sys_role_menu` VALUES (3, 100);
INSERT INTO `sys_role_menu` VALUES (3, 1000);
INSERT INTO `sys_role_menu` VALUES (3, 2000);
INSERT INTO `sys_role_menu` VALUES (3, 2001);
INSERT INTO `sys_role_menu` VALUES (3, 2002);
INSERT INTO `sys_role_menu` VALUES (3, 2003);
INSERT INTO `sys_role_menu` VALUES (3, 2004);
INSERT INTO `sys_role_menu` VALUES (3, 2005);
INSERT INTO `sys_role_menu` VALUES (3, 2006);
INSERT INTO `sys_role_menu` VALUES (3, 2007);
INSERT INTO `sys_role_menu` VALUES (3, 2008);
INSERT INTO `sys_role_menu` VALUES (3, 2009);
INSERT INTO `sys_role_menu` VALUES (3, 2010);
INSERT INTO `sys_role_menu` VALUES (3, 2011);
INSERT INTO `sys_role_menu` VALUES (3, 2012);
INSERT INTO `sys_role_menu` VALUES (3, 2013);
INSERT INTO `sys_role_menu` VALUES (3, 2014);
INSERT INTO `sys_role_menu` VALUES (3, 2015);
INSERT INTO `sys_role_menu` VALUES (3, 2016);
INSERT INTO `sys_role_menu` VALUES (3, 2017);
INSERT INTO `sys_role_menu` VALUES (3, 2018);
INSERT INTO `sys_role_menu` VALUES (3, 2019);
INSERT INTO `sys_role_menu` VALUES (3, 2020);
INSERT INTO `sys_role_menu` VALUES (3, 2021);
INSERT INTO `sys_role_menu` VALUES (3, 2022);
INSERT INTO `sys_role_menu` VALUES (3, 2023);
INSERT INTO `sys_role_menu` VALUES (3, 2024);
INSERT INTO `sys_role_menu` VALUES (3, 2025);
INSERT INTO `sys_role_menu` VALUES (3, 2026);
INSERT INTO `sys_role_menu` VALUES (3, 2027);
INSERT INTO `sys_role_menu` VALUES (3, 2100);
INSERT INTO `sys_role_menu` VALUES (3, 2101);
INSERT INTO `sys_role_menu` VALUES (3, 2102);
INSERT INTO `sys_role_menu` VALUES (3, 2103);
INSERT INTO `sys_role_menu` VALUES (3, 2104);
INSERT INTO `sys_role_menu` VALUES (3, 2105);
INSERT INTO `sys_role_menu` VALUES (3, 2106);
INSERT INTO `sys_role_menu` VALUES (3, 2107);
INSERT INTO `sys_role_menu` VALUES (3, 2110);
INSERT INTO `sys_role_menu` VALUES (3, 2120);
INSERT INTO `sys_role_menu` VALUES (3, 2121);
INSERT INTO `sys_role_menu` VALUES (3, 2122);
INSERT INTO `sys_role_menu` VALUES (3, 2123);
INSERT INTO `sys_role_menu` VALUES (3, 2124);
INSERT INTO `sys_role_menu` VALUES (3, 2125);
INSERT INTO `sys_role_menu` VALUES (3, 3000);
INSERT INTO `sys_role_menu` VALUES (3, 3001);
INSERT INTO `sys_role_menu` VALUES (3, 3002);
INSERT INTO `sys_role_menu` VALUES (3, 3003);
INSERT INTO `sys_role_menu` VALUES (3, 3004);
INSERT INTO `sys_role_menu` VALUES (3, 3005);
INSERT INTO `sys_role_menu` VALUES (3, 3006);
INSERT INTO `sys_role_menu` VALUES (3, 3007);
INSERT INTO `sys_role_menu` VALUES (3, 3008);
INSERT INTO `sys_role_menu` VALUES (3, 3009);
INSERT INTO `sys_role_menu` VALUES (3, 3010);
INSERT INTO `sys_role_menu` VALUES (3, 3011);
INSERT INTO `sys_role_menu` VALUES (3, 3012);
INSERT INTO `sys_role_menu` VALUES (3, 3013);
INSERT INTO `sys_role_menu` VALUES (3, 3014);
INSERT INTO `sys_role_menu` VALUES (3, 3016);
INSERT INTO `sys_role_menu` VALUES (3, 4000);
INSERT INTO `sys_role_menu` VALUES (3, 4100);
INSERT INTO `sys_role_menu` VALUES (3, 4101);
INSERT INTO `sys_role_menu` VALUES (3, 4102);
INSERT INTO `sys_role_menu` VALUES (3, 4200);
INSERT INTO `sys_role_menu` VALUES (3, 4201);
INSERT INTO `sys_role_menu` VALUES (3, 4202);
INSERT INTO `sys_role_menu` VALUES (3, 4702);
INSERT INTO `sys_role_menu` VALUES (3, 4703);
INSERT INTO `sys_role_menu` VALUES (3, 4704);
INSERT INTO `sys_role_menu` VALUES (3, 4705);
INSERT INTO `sys_role_menu` VALUES (3, 4706);
INSERT INTO `sys_role_menu` VALUES (4, 4100);
INSERT INTO `sys_role_menu` VALUES (4, 4101);
INSERT INTO `sys_role_menu` VALUES (4, 4102);
INSERT INTO `sys_role_menu` VALUES (4, 4200);
INSERT INTO `sys_role_menu` VALUES (4, 4201);
INSERT INTO `sys_role_menu` VALUES (4, 4202);
INSERT INTO `sys_role_menu` VALUES (4, 4300);
INSERT INTO `sys_role_menu` VALUES (4, 4301);
INSERT INTO `sys_role_menu` VALUES (4, 4400);
INSERT INTO `sys_role_menu` VALUES (100, 2000);
INSERT INTO `sys_role_menu` VALUES (100, 2001);
INSERT INTO `sys_role_menu` VALUES (100, 2002);
INSERT INTO `sys_role_menu` VALUES (100, 2003);
INSERT INTO `sys_role_menu` VALUES (100, 2004);
INSERT INTO `sys_role_menu` VALUES (100, 2005);
INSERT INTO `sys_role_menu` VALUES (100, 2006);
INSERT INTO `sys_role_menu` VALUES (100, 2007);
INSERT INTO `sys_role_menu` VALUES (100, 2008);
INSERT INTO `sys_role_menu` VALUES (100, 2009);
INSERT INTO `sys_role_menu` VALUES (100, 2010);
INSERT INTO `sys_role_menu` VALUES (100, 2011);
INSERT INTO `sys_role_menu` VALUES (100, 2012);
INSERT INTO `sys_role_menu` VALUES (100, 2013);
INSERT INTO `sys_role_menu` VALUES (100, 2014);
INSERT INTO `sys_role_menu` VALUES (100, 2015);
INSERT INTO `sys_role_menu` VALUES (100, 2016);
INSERT INTO `sys_role_menu` VALUES (100, 2017);
INSERT INTO `sys_role_menu` VALUES (100, 2018);
INSERT INTO `sys_role_menu` VALUES (100, 2019);
INSERT INTO `sys_role_menu` VALUES (100, 2020);
INSERT INTO `sys_role_menu` VALUES (100, 2021);
INSERT INTO `sys_role_menu` VALUES (100, 2022);
INSERT INTO `sys_role_menu` VALUES (100, 2023);
INSERT INTO `sys_role_menu` VALUES (100, 2024);
INSERT INTO `sys_role_menu` VALUES (100, 2025);
INSERT INTO `sys_role_menu` VALUES (100, 2026);
INSERT INTO `sys_role_menu` VALUES (100, 2027);
INSERT INTO `sys_role_menu` VALUES (101, 3000);
INSERT INTO `sys_role_menu` VALUES (101, 3001);
INSERT INTO `sys_role_menu` VALUES (101, 3002);
INSERT INTO `sys_role_menu` VALUES (101, 3003);
INSERT INTO `sys_role_menu` VALUES (101, 3004);
INSERT INTO `sys_role_menu` VALUES (101, 3005);
INSERT INTO `sys_role_menu` VALUES (101, 3006);
INSERT INTO `sys_role_menu` VALUES (101, 3007);
INSERT INTO `sys_role_menu` VALUES (101, 3008);
INSERT INTO `sys_role_menu` VALUES (101, 3009);
INSERT INTO `sys_role_menu` VALUES (101, 3010);
INSERT INTO `sys_role_menu` VALUES (101, 3011);
INSERT INTO `sys_role_menu` VALUES (101, 3012);
INSERT INTO `sys_role_menu` VALUES (101, 3013);
INSERT INTO `sys_role_menu` VALUES (101, 3014);
INSERT INTO `sys_role_menu` VALUES (101, 3016);
INSERT INTO `sys_role_menu` VALUES (101, 4000);
INSERT INTO `sys_role_menu` VALUES (101, 4100);
INSERT INTO `sys_role_menu` VALUES (101, 4102);
INSERT INTO `sys_role_menu` VALUES (101, 4200);
INSERT INTO `sys_role_menu` VALUES (101, 4201);
INSERT INTO `sys_role_menu` VALUES (102, 2100);
INSERT INTO `sys_role_menu` VALUES (102, 2101);
INSERT INTO `sys_role_menu` VALUES (102, 2102);
INSERT INTO `sys_role_menu` VALUES (102, 2103);
INSERT INTO `sys_role_menu` VALUES (102, 2104);
INSERT INTO `sys_role_menu` VALUES (102, 2105);
INSERT INTO `sys_role_menu` VALUES (102, 2106);
INSERT INTO `sys_role_menu` VALUES (102, 2107);
INSERT INTO `sys_role_menu` VALUES (102, 2110);
INSERT INTO `sys_role_menu` VALUES (102, 2120);
INSERT INTO `sys_role_menu` VALUES (102, 2121);
INSERT INTO `sys_role_menu` VALUES (102, 2122);
INSERT INTO `sys_role_menu` VALUES (102, 2123);
INSERT INTO `sys_role_menu` VALUES (102, 2124);
INSERT INTO `sys_role_menu` VALUES (102, 2125);
INSERT INTO `sys_role_menu` VALUES (102, 4702);
INSERT INTO `sys_role_menu` VALUES (102, 4703);
INSERT INTO `sys_role_menu` VALUES (102, 4704);
INSERT INTO `sys_role_menu` VALUES (102, 4705);
INSERT INTO `sys_role_menu` VALUES (102, 4706);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `dept_id` bigint(20) NULL DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '00' COMMENT '用户类型（00系统用户）',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '手机号码',
  `sex` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '头像地址',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '密码',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '账号状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `pwd_update_date` datetime NULL DEFAULT NULL COMMENT '密码最后更新时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 102 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 103, 'admin', '若依', '00', 'ry@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2025-10-30 08:48:05', '2025-10-28 10:09:46', 'admin', '2025-10-28 10:09:46', '', '2025-10-30 08:48:04', '管理员');
INSERT INTO `sys_user` VALUES (100, 200, 'test', 'test', '00', '', '', '0', '', '$2a$10$LFaygNMeVe2bGQVV.ja1HOQBcvNK5Of5Bt2AFGVced3gIMOY5JGr2', '0', '0', '127.0.0.1', '2025-10-30 08:47:13', NULL, 'admin', '2025-10-28 16:31:23', '', '2025-10-30 08:47:12', NULL);
INSERT INTO `sys_user` VALUES (101, 200, 'testadmin', 'testadmin', '00', '', '', '0', '', '$2a$10$uBAOxpg0.X39q5FhYa2aeeWgjczMGWEdvz/O6JgtmQRe7uBYuXpsi', '0', '0', '127.0.0.1', '2025-10-30 01:07:59', NULL, 'admin', '2025-10-28 16:31:39', 'admin', '2025-10-30 01:07:58', NULL);

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `user_id` bigint(20) NOT NULL,
  `post_id` bigint(20) NOT NULL,
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO `sys_user_post` VALUES (1, 1);
INSERT INTO `sys_user_post` VALUES (2, 2);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户和角色关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (100, 4);
INSERT INTO `sys_user_role` VALUES (101, 3);

SET FOREIGN_KEY_CHECKS = 1;
