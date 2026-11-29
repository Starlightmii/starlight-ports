package com.google.common.hash;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Funnels$ByteArrayFunnel implements Funnel<byte[]> {
    public static final Funnels$ByteArrayFunnel INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Funnels$ByteArrayFunnel[] f6581a;

    static {
        Funnels$ByteArrayFunnel funnels$ByteArrayFunnel = new Funnels$ByteArrayFunnel("INSTANCE", 0);
        INSTANCE = funnels$ByteArrayFunnel;
        f6581a = new Funnels$ByteArrayFunnel[]{funnels$ByteArrayFunnel};
    }

    public static Funnels$ByteArrayFunnel valueOf(String str) {
        return (Funnels$ByteArrayFunnel) Enum.valueOf(Funnels$ByteArrayFunnel.class, str);
    }

    public static Funnels$ByteArrayFunnel[] values() {
        return (Funnels$ByteArrayFunnel[]) f6581a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.byteArrayFunnel()";
    }

    @Override // com.google.common.hash.Funnel
    public void funnel(byte[] bArr, a0 a0Var) {
        a0Var.c(bArr);
    }
}
