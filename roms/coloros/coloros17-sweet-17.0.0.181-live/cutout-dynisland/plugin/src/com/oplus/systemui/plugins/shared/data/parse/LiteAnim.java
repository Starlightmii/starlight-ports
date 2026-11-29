package com.oplus.systemui.plugins.shared.data.parse;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.oplus.systemui.plugins.shared.data.parse.LiteAnim[], still in use, count: 1, list:
  (r0v1 com.oplus.systemui.plugins.shared.data.parse.LiteAnim[]) from 0x0038: INVOKE (r0v1 com.oplus.systemui.plugins.shared.data.parse.LiteAnim[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 A[MD:(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 (m)]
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
public final class LiteAnim {
    /* JADX INFO: Fake field, exist only in values array */
    NONE(0),
    ANIM_ANDROID(1),
    ANIM_RAW(2),
    ANIM_JSON(4),
    ANIM_DRAWABLE(8);

    private final int value;

    static {
        kotlin.enums.a.a(liteAnimArr);
    }

    public LiteAnim(int i) {
        super(str, i);
        this.value = i;
    }

    public static LiteAnim valueOf(String str) {
        return (LiteAnim) Enum.valueOf(LiteAnim.class, str);
    }

    public static LiteAnim[] values() {
        return (LiteAnim[]) f.clone();
    }

    public final int a() {
        return this.value;
    }
}
