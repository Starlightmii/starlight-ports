package com.coui.component.responsiveui.layoutgrid;

import com.support.responsiveui.R$dimen;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 com.coui.component.responsiveui.layoutgrid.MarginType[], still in use, count: 1, list:
  (r0v2 com.coui.component.responsiveui.layoutgrid.MarginType[]) from 0x0028: INVOKE (r0v2 com.coui.component.responsiveui.layoutgrid.MarginType[]) STATIC call: kotlin.enums.b.a(java.lang.Enum[]):kotlin.enums.a A[MD:(java.lang.Enum[]):kotlin.enums.a (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/MarginType;", "", "", "resId", "()[I", "[I", "MARGIN_SMALL", "MARGIN_LARGE", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MarginType {
    MARGIN_SMALL(R$dimen.layout_grid_margin_compat_small, R$dimen.layout_grid_margin_medium_small, R$dimen.layout_grid_margin_expanded_small),
    MARGIN_LARGE(R$dimen.layout_grid_margin_compat_large, R$dimen.layout_grid_margin_medium_large, R$dimen.layout_grid_margin_expanded_large);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f4871b;
    private final int[] resId;

    static {
        f4871b = b.a(marginTypeArr);
    }

    public MarginType(int i9, int i10, int i11) {
        super(str, i);
        this.resId = new int[]{i9, i10, i11};
    }

    public static a getEntries() {
        return f4871b;
    }

    public static MarginType valueOf(String str) {
        return (MarginType) Enum.valueOf(MarginType.class, str);
    }

    public static MarginType[] values() {
        return (MarginType[]) f4870a.clone();
    }

    /* JADX INFO: renamed from: resId, reason: from getter */
    public final int[] getResId() {
        return this.resId;
    }
}
