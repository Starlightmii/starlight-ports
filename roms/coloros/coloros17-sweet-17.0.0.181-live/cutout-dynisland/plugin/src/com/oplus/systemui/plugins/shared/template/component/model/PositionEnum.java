package com.oplus.systemui.plugins.shared.template.component.model;

import com.oplus.systemui.plugins.r8.T9;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.oplus.systemui.plugins.shared.template.component.model.PositionEnum[], still in use, count: 1, list:
  (r0v1 com.oplus.systemui.plugins.shared.template.component.model.PositionEnum[]) from 0x004f: INVOKE (r0v1 com.oplus.systemui.plugins.shared.template.component.model.PositionEnum[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 A[MD:(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 (m), WRAPPED]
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
public final class PositionEnum {
    DEFAULT(-1),
    LEFT(0),
    TOP(1),
    RIGHT(2),
    BOTTOM(3),
    MIDDLE(4),
    SPECIFIED(100);

    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e b = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(28);
    public static final /* synthetic */ T9 k;
    private final int value;

    static {
        k = kotlin.enums.a.a(new PositionEnum[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public PositionEnum(int i) {
        super(str, i);
        this.value = i;
    }

    public static PositionEnum valueOf(String str) {
        return (PositionEnum) Enum.valueOf(PositionEnum.class, str);
    }

    public static PositionEnum[] values() {
        return (PositionEnum[]) j.clone();
    }

    public final int a() {
        return this.value;
    }
}
