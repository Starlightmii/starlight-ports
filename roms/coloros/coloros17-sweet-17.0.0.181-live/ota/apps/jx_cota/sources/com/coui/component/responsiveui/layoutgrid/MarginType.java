package com.coui.component.responsiveui.layoutgrid;

import com.support.responsiveui.R$dimen;
import da.a;
import da.b;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.coui.component.responsiveui.layoutgrid.MarginType[], still in use, count: 1, list:
  (r0v1 com.coui.component.responsiveui.layoutgrid.MarginType[]) from 0x0028: CONSTRUCTOR (r0v1 com.coui.component.responsiveui.layoutgrid.MarginType[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: da.b.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class MarginType {
    MARGIN_SMALL(R$dimen.layout_grid_margin_compat_small, R$dimen.layout_grid_margin_medium_small, R$dimen.layout_grid_margin_expanded_small),
    MARGIN_LARGE(R$dimen.layout_grid_margin_compat_large, R$dimen.layout_grid_margin_medium_large, R$dimen.layout_grid_margin_expanded_large);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b f4148c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f4149a;

    static {
        f4148c = new b(marginTypeArr);
    }

    public MarginType(int i7, int i10, int i11) {
        super(str, i);
        this.f4149a = new int[]{i7, i10, i11};
    }

    public static a getEntries() {
        return f4148c;
    }

    public static MarginType valueOf(String str) {
        return (MarginType) Enum.valueOf(MarginType.class, str);
    }

    public static MarginType[] values() {
        return (MarginType[]) f4147b.clone();
    }

    public final int[] resId() {
        return this.f4149a;
    }
}
