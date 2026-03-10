package com.rxzh.data.utils;

import com.rxzh.data.constant.DateConstant;
import org.apache.commons.compress.utils.Lists;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/12 14:52
 */
public class DateUtils {

    public static String format(LocalDateTime dateTime, String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return dateTime.format(formatter);
    }


    public static LocalDate strTranLocalData(String dateTimeStr, String pattern) {
        // 定义日期时间格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        // 解析字符串为 LocalDateTime 对象
        LocalDateTime localDateTime = LocalDateTime.parse(dateTimeStr, formatter);
        // 从 LocalDateTime 对象中提取 LocalDate
        return localDateTime.toLocalDate();
    }

    public static String now() {
        return format(LocalDateTime.now(), DateConstant.NORM_DATETIME_PATTERN);
    }

    public static String nowStrDate() {
        return format(LocalDateTime.now(), DateConstant.NORM_DATE_PATTERN);
    }

    public static String nowStrTime() {
        return format(LocalDateTime.now(), DateConstant.PURE_DATE_PATTERN);
    }

    public static String nowDay() {
        return format(LocalDateTime.now(), DateConstant.PURE_DATE_PATTERN);
    }


    public static Date convertToDate(LocalDateTime localDateTime) {
        // 将LocalDateTime转换为java.sql.Timestamp
        Timestamp timestamp = Timestamp.valueOf(localDateTime);

        // 将Timestamp转换为Date
        return new Date(timestamp.getTime());
    }


    public static LocalDateTime localDateNow() {
        LocalDateTime localDateTime = LocalDateTime.now();
        ZoneId zoneId = ZoneId.of("Asia/Shanghai");
        ZonedDateTime zonedDateTime = localDateTime.atZone(zoneId);
        return zonedDateTime.toLocalDateTime();
    }

    public static String formatTimestamp(long timestamp) {
        // 将 13 位时间戳转换为 Instant 对象
        Instant instant = Instant.ofEpochMilli(timestamp);
        // 将 Instant 对象转换为指定时区的 LocalDateTime 对象，这里使用系统默认时区
        LocalDateTime localDateTime = instant.atZone(ZoneId.systemDefault()).toLocalDateTime();
        // 定义日期时间格式化模式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // 格式化 LocalDateTime 对象为字符串
        return localDateTime.format(formatter);
    }

    /**
     * 获取当前日期前指定天数的日期，以字符串形式返回
     *
     * @param days    要减去的天数
     * @param pattern 日期格式模式，如 "yyyy-MM-dd"
     * @return 前指定天数的日期字符串
     */
    public static String getPreviousDateStr(int days, String pattern) {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 减去指定天数
        LocalDate previousDate = currentDate.minusDays(days);
        // 创建日期格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        // 格式化日期并返回字符串
        return previousDate.format(formatter);
    }

    public static LocalDateTime tranDateTime(String dateTimeStr, String pattern) {
        if (StringUtils.isBlank(dateTimeStr)) {
            return null;
        }
        // 定义日期时间格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        // 解析字符串为 LocalDateTime 对象
        return LocalDateTime.parse(dateTimeStr, formatter);
    }

    public static LocalDateTime tranDateTime(Date date) {
        // 创建 Calendar 实例并设置 Date
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 获取系统默认时区
        ZoneId zoneId = ZoneId.systemDefault();

        // 通过 Calendar 转换为 LocalDateTime
        return LocalDateTime.ofInstant(calendar.toInstant(), zoneId);
    }

    public static String tranDate(Date date) {
        LocalDateTime localDateTime = tranDateTime(date);
        return format(localDateTime, DateConstant.NORM_DATETIME_PATTERN);
    }

    public static LocalDateTime formatDate(String dateStr, String pattern) {
        // 定义日期格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        // 将字符串解析为 LocalDate 对象
        LocalDate localDate = LocalDate.parse(dateStr, formatter);
        // 将 LocalDate 对象转换为当天零点的 LocalDateTime 对象
        return localDate.atStartOfDay();
    }

    public static LocalDate tranFromLocal(String dateStr) {
        // 定义日期格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DateConstant.PURE_DATE_PATTERN);
        // 解析字符串为 LocalDate 对象
        return LocalDate.parse(dateStr, formatter);
    }

    public static String tranPatten(String time, String pt1, String pt2) {
        String inputDate = "2025-03-14";
        String outputDate = null;
        SimpleDateFormat inputFormat = new SimpleDateFormat(pt1);
        SimpleDateFormat outputFormat = new SimpleDateFormat(pt2);
        try {
            Date date = inputFormat.parse(time);
            outputDate = outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return outputDate;
    }

    public static List<String> getDatesInRange(String startDateStr, String endDateStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DateConstant.NORM_DATE_PATTERN);
        LocalDate startDate = LocalDate.parse(startDateStr, formatter);
        LocalDate endDate = LocalDate.parse(endDateStr, formatter);

        List<String> dates = new ArrayList<>();
        long numOfDaysBetween = ChronoUnit.DAYS.between(startDate, endDate);
        for (int i = 0; i <= numOfDaysBetween; i++) {
            dates.add(startDate.plusDays(i).format(formatter));
        }
        return dates;
    }

    public static List<LocalDateTime> getDatesInRangeDateTime(String startDateStr, String endDateStr) {
        List<String> datesInRanges = getDatesInRange(startDateStr, endDateStr);
        List<LocalDateTime> dateTimeList = Lists.newArrayList();
        for (String time : datesInRanges) {
            LocalDateTime localDateTime = DateUtils.tranDateTime(time + " 00:00:00", DateConstant.NORM_DATETIME_PATTERN);
            dateTimeList.add(localDateTime);
        }
        return dateTimeList;
    }

    public static int compareToTime(String time) {
        String dateStr1 = "2025-04-01";
        // 创建日期格式化对象，指定日期格式
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            // 将日期字符串解析为 Date 对象
            Date date1 = sdf.parse(dateStr1);
            Date date2 = sdf.parse(time);

            if (date1.before(date2)) {
                return 1;
            } else if (date1.after(date2)) {
                return -1;
            } else {
                return 0;
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0;
    }


    public static void main(String[] args) {
        System.out.println(DateUtils.getPreviousDateStr(7, DateConstant.NORM_DATE_PATTERN));

        System.out.println(getDatesInRangeDateTime(getPreviousDateStr(15, DateConstant.NORM_DATE_PATTERN), getPreviousDateStr(1, DateConstant.NORM_DATE_PATTERN)));


    }
}
