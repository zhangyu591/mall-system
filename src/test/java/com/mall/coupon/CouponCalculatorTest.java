package com.mall.coupon;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CouponCalculatorTest {
    private final CouponCalculator calc = new CouponCalculator();

    @Test
    public void belowThreshold_noDiscount() {
        assertEquals(80.0, calc.discount(80.0, 100.0, 20.0), 0.001);
    }

    @Test
    public void atThreshold_discountApplied() {
        assertEquals(80.0, calc.discount(100.0, 100.0, 20.0), 0.001);
    }

    @Test
    public void overDiscount_floorAtZero() {
        assertEquals(0.0, calc.discount(10.0, 10.0, 50.0), 0.001);
    }

    @Test
    public void stack_twoCoupons() {
        assertEquals(60.0, calc.stack(100.0, new double[]{100.0, 100.0},
                new double[]{20.0, 20.0}), 0.001);
    }

    @Test
    public void stack_capAtHalfOrder() {
        // 三张 80 元券合计 240 元，超过订单 100 元的 50%，按 50 元封顶
        assertEquals(50.0, calc.stack(100.0, new double[]{100.0, 100.0, 100.0},
                new double[]{80.0, 80.0, 80.0}), 0.001);
    }

    @Test
    public void stack_ignoreBeyondThreeCoupons() {
        // 第四张券不参与叠加，前三张合计 40 元
        assertEquals(60.0, calc.stack(100.0, new double[]{100.0, 100.0, 100.0, 100.0},
                new double[]{20.0, 20.0, 0.0, 20.0}), 0.001);
    }

    @Test
    public void stack_belowThreshold_keepAmount() {
        assertEquals(90.0, calc.stack(90.0, new double[]{100.0}, new double[]{20.0}), 0.001);
    }

    @Test
    public void stack_emptyCoupons_keepAmount() {
        // 评审意见第 2 点补充：没有任何券时按原价返回，不抛异常
        assertEquals(120.0, calc.stack(120.0, new double[0], new double[0]), 0.001);
    }
}
