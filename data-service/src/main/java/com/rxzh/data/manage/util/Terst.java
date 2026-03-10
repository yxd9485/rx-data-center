package com.rxzh.data.manage.util;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2026/2/4 12:00
 */
public class Terst {
    /**
     * 根据输入1-26的数字，按规则拼接字母数字串
     * @param n 输入的数字，范围1-26
     * @return 拼接后的字母数字字符串
     * @throws IllegalArgumentException 输入数字超出1-26范围时抛出
     */
    public static String getAlphaNumStr(int n) {
        // 1. 校验输入合法性
        if (n < 1 || n > 26) {
            throw new IllegalArgumentException("输入数字必须在1-26之间！");
        }

        // 2. 初始化字符串构建器，高效拼接
        StringBuilder sb = new StringBuilder();

        if (n <= 3) {
            // 场景1：n≤3，先拼连续字母（1→a | 2→ab |3→abc）
            for (int i = 1; i <= n; i++) {
                char c = (char) ('a' + i - 1); // 数字转对应字母
                sb.append(c);
            }
            // 再拼连续数字（1→1 | 2→12 |3→123）
            for (int i = 1; i <= n; i++) {
                sb.append(i);
            }
        } else {
            // 场景2：n>3，先拼固定的abc123
            sb.append("abc123");
            // 从4开始逐个拼接 字母+数字（如4→d4 |5→e5...26→z26）
            for (int i = 4; i <= n; i++) {
                char c = (char) ('a' + i - 1);
                sb.append(c).append(i);
            }
        }

        // 转换为字符串返回
        return sb.toString();
    }

    // 主方法：测试不同输入的结果
    public static void main(String[] args) {
        // 测试合法输入
        test(1);  // 预期：a1
        test(3);  // 预期：abc123
        test(4);  // 预期：abc123d4
        test(5);  // 预期：abc123d4e5
        test(26); // 预期：abc123d4e5f6g7h8i9j10k11l12m13n14o15p16q17r18s19t20u21v22w23x24y25z26

        // 测试非法输入（会抛出异常，注释掉可单独测试）
        // test(0);
        // test(27);
    }

    // 辅助测试方法：打印输入和结果
    private static void test(int n) {
        try {
            String result = getAlphaNumStr(n);
            System.out.println(n + " → " + result);
        } catch (IllegalArgumentException e) {
            System.out.println(n + " → " + e.getMessage());
        }
    }
}


