package com.mall.coupon;

/**
 * 优惠券计算模块：满减判定与多券叠加
 */
public class CouponCalculator {

    /** 最多可叠加的券张数，超过部分忽略 */
    public static final int MAX_STACK = 3;

    /** 叠加减免占订单金额的上限比例 */
    public static final double MAX_RATIO = 0.5;

    /** 密钥从环境变量读取，不再硬编码到源码 */
    public String getSecret() {
        String key = System.getenv("COUPON_SECRET");
        if (key == null || key.isEmpty()) {
            throw new IllegalStateException("环境变量 COUPON_SECRET 未配置");
        }
        return key;
    }

    /**
     * 满 N 减 M：订单满 threshold 元减 off 元，最低 0 元
     */
    public double discount(double orderAmount, double threshold, double off) {
        if (orderAmount < threshold) {
            return orderAmount;
        }
        double after = orderAmount - off;
        return after < 0 ? 0 : after;
    }

    /**
     * 多券叠加：逐张按「满 threshold 减 off」判定，超过 MAX_STACK 的券忽略；
     * 总减免不超过订单金额的 MAX_RATIO，结果最低 0 元。
     *
     * @param orderAmount 订单金额
     * @param thresholds  每张券的门槛，下标与 offs 对应
     * @param offs        每张券的减免额
     * @return 叠加后的应付金额
     */
    public double stack(double orderAmount, double[] thresholds, double[] offs) {
        if (orderAmount <= 0 || thresholds == null || offs == null) {
            return orderAmount;
        }
        int n = Math.min(Math.min(thresholds.length, offs.length), MAX_STACK);
        double total = 0;
        for (int i = 0; i < n; i++) {
            if (orderAmount >= thresholds[i]) {
                total += offs[i];
            }
        }
        double cap = orderAmount * MAX_RATIO;
        if (total > cap) {
            total = cap;
        }
        double after = orderAmount - total;
        return after < 0 ? 0 : after;
    }
}
