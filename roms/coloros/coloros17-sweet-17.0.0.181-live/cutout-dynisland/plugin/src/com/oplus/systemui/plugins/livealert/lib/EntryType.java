package com.oplus.systemui.plugins.livealert.lib;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.oplus.systemui.plugins.livealert.lib.EntryType[], still in use, count: 1, list:
  (r0v1 com.oplus.systemui.plugins.livealert.lib.EntryType[]) from 0x0029: INVOKE (r0v1 com.oplus.systemui.plugins.livealert.lib.EntryType[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 A[MD:(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 (m)]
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
public final class EntryType {
    ENTRY_STATUS_BAR(8),
    ENTRY_NOTIFICATION(16),
    ENTRY_AOD(4);

    private final int type;

    static {
        kotlin.enums.a.a(entryTypeArr);
    }

    public EntryType(int i) {
        super(str, i);
        this.type = i;
    }

    public static EntryType valueOf(String str) {
        return (EntryType) Enum.valueOf(EntryType.class, str);
    }

    public static EntryType[] values() {
        return (EntryType[]) e.clone();
    }

    public final int a() {
        return this.type;
    }
}
