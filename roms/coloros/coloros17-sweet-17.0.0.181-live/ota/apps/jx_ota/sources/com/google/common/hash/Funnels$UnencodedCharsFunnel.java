package com.google.common.hash;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Funnels$UnencodedCharsFunnel implements Funnel<CharSequence> {
    public static final Funnels$UnencodedCharsFunnel INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Funnels$UnencodedCharsFunnel[] f6584a;

    static {
        Funnels$UnencodedCharsFunnel funnels$UnencodedCharsFunnel = new Funnels$UnencodedCharsFunnel("INSTANCE", 0);
        INSTANCE = funnels$UnencodedCharsFunnel;
        f6584a = new Funnels$UnencodedCharsFunnel[]{funnels$UnencodedCharsFunnel};
    }

    public static Funnels$UnencodedCharsFunnel valueOf(String str) {
        return (Funnels$UnencodedCharsFunnel) Enum.valueOf(Funnels$UnencodedCharsFunnel.class, str);
    }

    public static Funnels$UnencodedCharsFunnel[] values() {
        return (Funnels$UnencodedCharsFunnel[]) f6584a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.unencodedCharsFunnel()";
    }

    @Override // com.google.common.hash.Funnel
    public void funnel(CharSequence charSequence, a0 a0Var) {
        u4.d dVar = (u4.d) a0Var;
        dVar.getClass();
        int length = charSequence.length();
        for (int i9 = 0; i9 < length; i9++) {
            dVar.W(charSequence.charAt(i9));
        }
    }
}
