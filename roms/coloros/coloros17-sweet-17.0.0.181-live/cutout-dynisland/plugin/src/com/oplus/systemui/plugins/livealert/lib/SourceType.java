package com.oplus.systemui.plugins.livealert.lib;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.oplus.systemui.plugins.livealert.lib.SourceType[], still in use, count: 1, list:
  (r0v1 com.oplus.systemui.plugins.livealert.lib.SourceType[]) from 0x0024: INVOKE (r0v1 com.oplus.systemui.plugins.livealert.lib.SourceType[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 A[MD:(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 (m)]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class SourceType {
    SOURCE_SEEDLING(0),
    SOURCE_NOTIFICATION(1),
    SOURCE_COMMON(2);

    private final int type;

    static {
        kotlin.enums.a.a(sourceTypeArr);
    }

    public SourceType(int i) {
        super(str, i);
        this.type = i;
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }

    public static SourceType[] values() {
        return (SourceType[]) e.clone();
    }

    public final int a() {
        return this.type;
    }
}
