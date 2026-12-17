# mall-system

电商促销系统（GitFlow 协作演示）—— v1.0.1 · 含优惠券满减与多券叠加

- 主干：`main` 只保留发布点，`develop` 集成日常特性
- 分支：`feature/*` 开发、`release/*` 发布准备、`hotfix/*` 紧急修复
- 规则：直接推送到 `main` / `develop` 会被远程拒绝，改动必须走 Pull Request

模块说明：`src/main/java/com/mall/coupon/CouponCalculator.java`
提供满减判定 `discount()` 与多券叠加 `stack()`（最多 3 张、减免不超过订单 50%）。
