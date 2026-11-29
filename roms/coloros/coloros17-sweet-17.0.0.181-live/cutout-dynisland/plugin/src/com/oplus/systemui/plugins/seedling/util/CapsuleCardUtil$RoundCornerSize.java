package com.oplus.systemui.plugins.seedling.util;

import com.oplus.systemui.plugins.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize[], still in use, count: 1, list:
  (r0v1 com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize[]) from 0x002a: INVOKE (r0v1 com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 A[MD:(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 (m)]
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
public final class CapsuleCardUtil$RoundCornerSize {
    FLUID_CLOUD(R.dimen.round_corner_radius_fluid_cloud, R.dimen.round_corner_radius_fluid_cloud_lite, R.dimen.round_corner_weight_fluid_cloud),
    /* JADX INFO: Fake field, exist only in values array */
    NOTIFICATION_CARD(R.dimen.round_corner_radius_notification_card, R.dimen.round_corner_radius_notification_card, R.dimen.round_corner_radius_notification_card);

    private final int radiusId;
    private final int radiusLiteId;
    private final int weightId;

    static {
        kotlin.enums.a.a(capsuleCardUtil$RoundCornerSizeArr);
    }

    public CapsuleCardUtil$RoundCornerSize(int i, int i2, int i3) {
        super(str, i);
        this.radiusId = i;
        this.radiusLiteId = i2;
        this.weightId = i3;
    }

    public static CapsuleCardUtil$RoundCornerSize valueOf(String str) {
        return (CapsuleCardUtil$RoundCornerSize) Enum.valueOf(CapsuleCardUtil$RoundCornerSize.class, str);
    }

    public static CapsuleCardUtil$RoundCornerSize[] values() {
        return (CapsuleCardUtil$RoundCornerSize[]) c.clone();
    }

    public final int a() {
        return this.radiusId;
    }
}
