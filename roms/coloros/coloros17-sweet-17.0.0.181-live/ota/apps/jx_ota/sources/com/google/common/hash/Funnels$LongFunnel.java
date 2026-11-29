package com.google.common.hash;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Funnels$LongFunnel implements Funnel<Long> {
    public static final Funnels$LongFunnel INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Funnels$LongFunnel[] f6583a;

    static {
        Funnels$LongFunnel funnels$LongFunnel = new Funnels$LongFunnel("INSTANCE", 0);
        INSTANCE = funnels$LongFunnel;
        f6583a = new Funnels$LongFunnel[]{funnels$LongFunnel};
    }

    public static Funnels$LongFunnel valueOf(String str) {
        return (Funnels$LongFunnel) Enum.valueOf(Funnels$LongFunnel.class, str);
    }

    public static Funnels$LongFunnel[] values() {
        return (Funnels$LongFunnel[]) f6583a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.longFunnel()";
    }

    @Override // com.google.common.hash.Funnel
    public void funnel(Long l4, a0 a0Var) {
        a0Var.b(l4.longValue());
    }
}
