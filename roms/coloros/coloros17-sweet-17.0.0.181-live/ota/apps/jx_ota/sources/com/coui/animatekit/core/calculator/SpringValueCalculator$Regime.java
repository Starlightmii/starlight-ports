package com.coui.animatekit.core.calculator;

import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"com/coui/animatekit/core/calculator/SpringValueCalculator$Regime", "", "Lcom/coui/animatekit/core/calculator/SpringValueCalculator$Regime;", "OVERDAMPED", "UNDERDAMPED", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SpringValueCalculator$Regime {
    public static final SpringValueCalculator$Regime OVERDAMPED;
    public static final SpringValueCalculator$Regime UNDERDAMPED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ SpringValueCalculator$Regime[] f3082a;

    static {
        SpringValueCalculator$Regime springValueCalculator$Regime = new SpringValueCalculator$Regime("OVERDAMPED", 0);
        OVERDAMPED = springValueCalculator$Regime;
        SpringValueCalculator$Regime springValueCalculator$Regime2 = new SpringValueCalculator$Regime("UNDERDAMPED", 1);
        UNDERDAMPED = springValueCalculator$Regime2;
        f3082a = new SpringValueCalculator$Regime[]{springValueCalculator$Regime, springValueCalculator$Regime2};
    }

    public static SpringValueCalculator$Regime valueOf(String str) {
        return (SpringValueCalculator$Regime) Enum.valueOf(SpringValueCalculator$Regime.class, str);
    }

    public static SpringValueCalculator$Regime[] values() {
        return (SpringValueCalculator$Regime[]) f3082a.clone();
    }
}
