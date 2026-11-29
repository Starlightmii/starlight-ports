package com.oplus.vfxsdk.rsview;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.oplus.vfxsdk.rsview.COEShadowDrawable$StatusType[], still in use, count: 1, list:
  (r0v1 com.oplus.vfxsdk.rsview.COEShadowDrawable$StatusType[]) from 0x0022: INVOKE (r0v1 com.oplus.vfxsdk.rsview.COEShadowDrawable$StatusType[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 A[MD:(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 (m)]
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
public final class COEShadowDrawable$StatusType {
    STOP(0),
    RUNNING(1),
    /* JADX INFO: Fake field, exist only in values array */
    PAUSE(2);

    private final int value;

    static {
        kotlin.enums.a.a(cOEShadowDrawable$StatusTypeArr);
    }

    public COEShadowDrawable$StatusType(int i) {
        super(str, i);
        this.value = i;
    }

    public static COEShadowDrawable$StatusType valueOf(String str) {
        return (COEShadowDrawable$StatusType) Enum.valueOf(COEShadowDrawable$StatusType.class, str);
    }

    public static COEShadowDrawable$StatusType[] values() {
        return (COEShadowDrawable$StatusType[]) d.clone();
    }
}
