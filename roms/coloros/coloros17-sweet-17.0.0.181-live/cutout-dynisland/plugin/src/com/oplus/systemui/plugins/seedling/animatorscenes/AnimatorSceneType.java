package com.oplus.systemui.plugins.seedling.animatorscenes;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import pantanal.annotaions.EntranceTypeKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v32 com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType[], still in use, count: 1, list:
  (r0v32 com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType[]) from 0x03f6: INVOKE (r0v32 com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 A[MD:(java.lang.Enum[]):com.oplus.systemui.plugins.r8.T9 (m)]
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
public final class AnimatorSceneType {
    CAPSULE_APPEAR(100, -1),
    CAPSULE_DISAPPEAR(101, -1),
    CAPSULE_TIPS_APPEAR_OR_DISAPPEAR(102, -1),
    CAPSULE_SEIZE(103, -1),
    CAPSULE_WIDTH_CHANGE(104, -1),
    /* JADX INFO: Fake field, exist only in values array */
    CAPSULE_SWITCH(105, -1),
    CAPSULE_TO_CARD(106, 20402),
    CAPSULE_TO_LARGE_INSTANT_CARD(107, 20402),
    CAPSULE_TO_SMALL_INSTANT_CARD(108, 20402),
    SINGLE_CAPSULE_TO_APP(109, 20401),
    MULTI_CAPSULE_TO_APP(EntranceTypeKt.ENTRANCE_HOST_ID_CALENDAR, 20401),
    APP_TO_CAPSULE_WITH_NONE(111, 20401),
    APP_TO_CAPSULE(112, 20401),
    CARD_APPEAR(113, 20402),
    CARD_DISAPPEAR(114, 20402),
    CARD_TO_CAPSULE(115, 20402),
    CARD_TO_CAPSULE_BY_INTERRUPT(116, 20402),
    CARD_TO_CAPSULE_WITHOUT_ANIM(117, 20402),
    CARD_TO_START_WITHOUT_ANIM(118, 20402),
    CARD_TO_APP_WITH_CAPSULE(119, 20401),
    CARD_TO_APP(EntranceTypeKt.ENTRANCE_HOST_ID_SPEECH_ASSISTANT, 20401),
    CARD_TO_LARGE_INSTANT_CARD(121, 20402),
    CARD_TO_SMALL_INSTANT_CARD(122, 20402),
    CARD_UPDATE(123, 20402),
    LARGE_INSTANT_CARD_APPEAR(124, 20402),
    LARGE_INSTANT_CARD_DISAPPEAR(125, 20402),
    LARGE_INSTANT_CARD_TO_CAPSULE(126, 20402),
    LARGE_INSTANT_CARD_TO_CARD(127, 20402),
    LARGE_INSTANT_TO_APP(128, 20401),
    LARGE_INSTANT_TO_LARGE_INSTANT(129, 20402),
    LARGE_INSTANT_TO_SMALL_INSTANT(EntranceTypeKt.ENTRANCE_HOST_ID_FULL_SEARCH, 20402),
    SMALL_INSTANT_CARD_APPEAR(131, 20402),
    SMALL_INSTANT_CARD_DISAPPEAR(132, 20402),
    SMALL_INSTANT_CARD_TO_CAPSULE(133, 20402),
    SMALL_INSTANT_CARD_TO_CARD(134, 20402),
    SMALL_INSTANT_TO_APP(135, 20401),
    SMALL_INSTANT_TO_SMALL_INSTANT(136, 20402),
    SMALL_INSTANT_TO_LARGE_INSTANT(137, 20402),
    CARD_DISAPPEAR_WITHOUT_ANIM(138, 20402),
    CARD_APPEAR_WITHOUT_ANIM(139, 20402),
    INSTANT_CARD_TO_START_WITHOUT_ANIM(EntranceTypeKt.ENTRANCE_HOST_ID_UMS_AI_FLOW, 20402),
    START_TO_INSTANT_CARD_WITHOUT_ANIM(141, 20402),
    CAPSULE_BUBBLE_SWITCH(142, -1),
    CARD_DISAPPEAR_DOO_ANIM(143, 20402),
    CARD_APPEAR_DOO_ANIM(144, 20402),
    CAPSULE_UPDATE_DATA_WITHOUT_ANIM(145, 20402),
    SMALL_INSTANT_CARD_TO_SMALL_INSTANT_CARD_WITH_BLANK(146, 20402),
    SMALL_INSTANT_CARD_TO_CAPSULE_WITH_BLANK(147, 20402),
    INSTANT_CARD_TO_CAPSULE_WITHOUT_ANIM(148, 20402),
    CAPSULE_TO_SMALL_INSTANT_CARD_WITH_BLANK(149, 20402),
    CARD_CAPSULE_DISAPPEAR_BY_INTERRUPT(EntranceTypeKt.ENTRANCE_HOST_ID_POI, 20402),
    LARGE_INSTANT_CARD_CAPSULE_DISAPPEAR_BY_INTERRUPT(151, 20402),
    SMALL_INSTANT_CARD_CAPSULE_DISAPPEAR_BY_INTERRUPT(VibrateUtils.TYPE_STEPABLE_REGULATE, 20402),
    SMALL_TO_SMALL_DISAPPEAR_BY_INTERRUPT(153, 20402),
    SMALL_DISAPPEAR_CARD_EXPAND_FADEOUT_BY_INTERRUPT(VibrateUtils.TYPE_STEPABLE_EDGE, 20402),
    LARGE_INSTANT_CARD_CARD_DISAPPEAR_BY_INTERRUPT(155, 20402),
    SMALL_DISAPPEAR_AND_LARGE_EXPAND_FADEOUT_BY_INTERRUPT(156, 20402),
    SMALL_DISAPPEAR_AND_LARGE_SHRINK_FADEOUT_BY_INTERRUPT(157, 20402),
    SMALL_DISAPPEAR_AND_CARD_SHRINK_FADEOUT_BY_INTERRUPT(158, 20402),
    LARGE_INSTANT_CARD_EXPAND_FADEOUT_BY_INTERRUPT(159, 20402),
    NONE(200, -1);

    private final int rateTypeID;
    private final int sceneId;

    static {
        kotlin.enums.a.a(animatorSceneTypeArr);
    }

    public AnimatorSceneType(int i, int i2) {
        super(str, i);
        this.sceneId = i;
        this.rateTypeID = i2;
    }

    public static AnimatorSceneType valueOf(String str) {
        return (AnimatorSceneType) Enum.valueOf(AnimatorSceneType.class, str);
    }

    public static AnimatorSceneType[] values() {
        return (AnimatorSceneType[]) j0.clone();
    }

    public final int a() {
        return this.rateTypeID;
    }

    public final int b() {
        return this.sceneId;
    }
}
