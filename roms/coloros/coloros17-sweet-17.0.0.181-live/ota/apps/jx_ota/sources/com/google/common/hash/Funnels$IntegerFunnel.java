package com.google.common.hash;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Funnels$IntegerFunnel implements Funnel<Integer> {
    public static final Funnels$IntegerFunnel INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Funnels$IntegerFunnel[] f6582a;

    static {
        Funnels$IntegerFunnel funnels$IntegerFunnel = new Funnels$IntegerFunnel("INSTANCE", 0);
        INSTANCE = funnels$IntegerFunnel;
        f6582a = new Funnels$IntegerFunnel[]{funnels$IntegerFunnel};
    }

    public static Funnels$IntegerFunnel valueOf(String str) {
        return (Funnels$IntegerFunnel) Enum.valueOf(Funnels$IntegerFunnel.class, str);
    }

    public static Funnels$IntegerFunnel[] values() {
        return (Funnels$IntegerFunnel[]) f6582a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.integerFunnel()";
    }

    @Override // com.google.common.hash.Funnel
    public void funnel(Integer num, a0 a0Var) {
        a0Var.a(num.intValue());
    }
}
