package com.oplus.systemui.plugins.shared.template.component.module;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.shared.template.component.model.DividerLabelsLayout;
import com.oplus.systemui.plugins.shared.template.component.model.DividerType;
import com.oplus.systemui.plugins.shared.template.component.model.O;
import com.oplus.systemui.plugins.shared.template.component.view.ContentSwitchView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomProgressBarView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends AbstractC0863a {
    public static final int w = Color.argb(38, 255, 255, 255);
    public static final int x = Color.argb(38, 0, 0, 0);
    public final Context c;
    public final ViewGroup d;
    public final Lm e;
    public final LinearLayout f;
    public final LinearLayout g;
    public final LinearLayout h;
    public final View i;
    public final View j;
    public final FrameLayout k;
    public final ArrayList l;
    public final ArrayList m;
    public View n;
    public final CustomProgressBarView o;
    public final u p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;

    public m(Context context, ViewGroup sectionRoot, Lm isAlwaysOnDisplayMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionRoot, "sectionRoot");
        Intrinsics.checkNotNullParameter(isAlwaysOnDisplayMode, "isAlwaysOnDisplayMode");
        Intrinsics.checkNotNullParameter("dividerContainer", "name");
        this.c = context;
        this.d = sectionRoot;
        this.e = isAlwaysOnDisplayMode;
        View viewFindViewById = sectionRoot.findViewById(R.id.divider_labels_row);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.f = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = sectionRoot.findViewById(R.id.divider_labels_group_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.g = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = sectionRoot.findViewById(R.id.divider_labels_group_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.h = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = sectionRoot.findViewById(R.id.divider_left_spacer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = viewFindViewById4;
        View viewFindViewById5 = sectionRoot.findViewById(R.id.divider_right_spacer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.j = viewFindViewById5;
        View viewFindViewById6 = sectionRoot.findViewById(R.id.divider_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.k = (FrameLayout) viewFindViewById6;
        Integer numValueOf = Integer.valueOf(R.id.divider_text_0);
        Integer numValueOf2 = Integer.valueOf(R.id.divider_text_1);
        Integer numValueOf3 = Integer.valueOf(R.id.divider_text_2);
        Integer numValueOf4 = Integer.valueOf(R.id.divider_text_3);
        List listS = H6.S(numValueOf, numValueOf2, numValueOf3, numValueOf4);
        ArrayList arrayList = new ArrayList(I6.W(listS));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add((ContentSwitchView) this.d.findViewById(((Number) it.next()).intValue()));
        }
        this.l = arrayList;
        List listS2 = H6.S(numValueOf, numValueOf2, numValueOf3, numValueOf4);
        ArrayList arrayList2 = new ArrayList(I6.W(listS2));
        int i = 0;
        for (Object obj : listS2) {
            int i2 = i + 1;
            if (i < 0) {
                H6.V();
                throw null;
            }
            ContentSwitchView contentSwitchView = (ContentSwitchView) this.d.findViewById(((Number) obj).intValue());
            Context context2 = this.c;
            LinearLayout linearLayout = this.f;
            Intrinsics.checkNotNull(contentSwitchView);
            i iVar = new i(context2, linearLayout, contentSwitchView, null, "divider_text_" + i);
            iVar.l = true;
            arrayList2.add(iVar);
            i = i2;
        }
        this.m = arrayList2;
        CustomProgressBarView customProgressBarView = new CustomProgressBarView(this.c, null, 6);
        this.o = customProgressBarView;
        this.p = new u(this.c, this.k, customProgressBarView, this.e, false);
        this.q = this.c.getResources().getDimensionPixelSize(R.dimen.divider_normal_padding);
        this.r = this.c.getResources().getDimensionPixelSize(R.dimen.divider_pic_top_padding);
        this.s = this.c.getResources().getDimensionPixelSize(R.dimen.divider_pic_bottom_padding);
        this.t = this.c.getResources().getDimensionPixelSize(R.dimen.divider_progress_height);
        this.u = this.c.getResources().getDimensionPixelSize(R.dimen.divider_progress_padding);
        this.v = this.c.getResources().getDimensionPixelSize(R.dimen.divider_labels_pair_gap);
    }

    public static void o(FrameLayout.LayoutParams layoutParams, int i, int i2) {
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x029b  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:74:0x0213  */
    /* JADX WARN: Code duplicated, block: B:76:0x0222  */
    /* JADX WARN: Code duplicated, block: B:78:0x022f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v12, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void b(com.oplus.systemui.plugins.shared.template.component.model.v vVar) {
        Float f;
        int i;
        ?? lVar;
        int iF;
        float f2;
        ?? lVar2;
        com.oplus.systemui.plugins.shared.template.component.model.t data = (com.oplus.systemui.plugins.shared.template.component.model.t) vVar;
        Intrinsics.checkNotNullParameter(data, "data");
        List listO0 = L6.o0(data.n, 4);
        boolean zIsEmpty = listO0.isEmpty();
        ArrayList arrayList = this.m;
        LinearLayout linearLayout = this.f;
        if (zIsEmpty) {
            linearLayout.setVisibility(8);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((i) obj).l();
            }
        } else {
            linearLayout.setVisibility(0);
            boolean z = data.o == DividerLabelsLayout.c;
            int i3 = 0;
            for (Object obj2 : this.l) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    H6.V();
                    throw null;
                }
                ContentSwitchView contentSwitchView = (ContentSwitchView) obj2;
                ViewGroup.LayoutParams layoutParams = contentSwitchView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.setMarginEnd((i3 == 0 || i3 == 2) ? this.v : 0);
                contentSwitchView.setLayoutParams(layoutParams2);
                for (com.oplus.systemui.plugins.shared.template.component.view.r rVar : H6.S(contentSwitchView.getCurrentView(), contentSwitchView.getTargetView())) {
                    rVar.setGravity(8388627);
                    rVar.setTextAlignment(5);
                }
                i3 = i4;
            }
            LinearLayout linearLayout2 = this.g;
            ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            LinearLayout linearLayout3 = this.h;
            ViewGroup.LayoutParams layoutParams5 = linearLayout3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
            linearLayout.setGravity(8388627);
            layoutParams4.width = 0;
            layoutParams4.weight = 1.0f;
            layoutParams6.width = 0;
            layoutParams6.weight = 1.0f;
            this.i.setVisibility(0);
            this.j.setVisibility(z ? 0 : 8);
            linearLayout2.setLayoutParams(layoutParams4);
            linearLayout3.setLayoutParams(layoutParams6);
            linearLayout.requestLayout();
            int size2 = arrayList.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size2) {
                Object obj3 = arrayList.get(i6);
                i6++;
                int i7 = i5 + 1;
                if (i5 < 0) {
                    H6.V();
                    throw null;
                }
                i iVar = (i) obj3;
                if (i5 < listO0.size()) {
                    iVar.n();
                    iVar.b((com.oplus.systemui.plugins.shared.template.component.model.r) listO0.get(i5));
                } else {
                    iVar.l();
                }
                i5 = i7;
            }
        }
        View view = this.n;
        ?? r7 = this.k;
        if (view != null) {
            r7.removeView(view);
        }
        DividerType dividerType = data.a;
        int iOrdinal = dividerType.ordinal();
        Context context = this.c;
        float f3 = data.g;
        Float f4 = data.j;
        Drawable drawable = data.b;
        Integer num = data.c;
        if (iOrdinal == 0) {
            f3 = f3;
            f = f4;
            i = -2;
            View view2 = new View(context);
            view2.setBackground(new ColorDrawable(num != null ? T7.a(view2.getContext(), num.intValue()) : w));
            lVar = view2;
        } else if (iOrdinal == 1) {
            f = f4;
            i = -2;
            if (f != null) {
                f2 = com.oplus.systemui.plugins.common.util.o.f(context, f.floatValue());
                if (f2 < 1.0f) {
                    f2 = 1.0f;
                }
                lVar2 = new l(data, f2, 2.0f * f2, context);
                lVar = lVar2;
            } else {
                f3 = f3;
                lVar = new l(data, com.oplus.systemui.plugins.common.util.o.f(context, f3), com.oplus.systemui.plugins.common.util.o.f(context, data.h), com.oplus.systemui.plugins.common.util.o.f(context, data.i), this.c);
            }
        } else if (iOrdinal == 2) {
            ?? linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            linearLayout4.setGravity(16);
            int iA = num != null ? T7.a(linearLayout4.getContext(), num.intValue()) : x;
            View view3 = new View(linearLayout4.getContext());
            view3.setBackground(new ColorDrawable(iA));
            Context context2 = view3.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            f = f4;
            float f5 = data.l;
            view3.setLayoutParams(new LinearLayout.LayoutParams(0, com.oplus.systemui.plugins.common.util.o.f(context2, f5), 1.0f));
            ImageView imageView = new ImageView(linearLayout4.getContext());
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            Context context3 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int iF2 = com.oplus.systemui.plugins.common.util.o.f(context3, data.k);
            i = -2;
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams7.setMarginStart(iF2);
            layoutParams7.setMarginEnd(iF2);
            imageView.setLayoutParams(layoutParams7);
            View view4 = new View(linearLayout4.getContext());
            view4.setBackground(new ColorDrawable(iA));
            Context context4 = view4.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            view4.setLayoutParams(new LinearLayout.LayoutParams(0, com.oplus.systemui.plugins.common.util.o.f(context4, f5), 1.0f));
            linearLayout4.addView(view3);
            linearLayout4.addView(imageView);
            linearLayout4.addView(view4);
            lVar2 = linearLayout4;
            lVar = lVar2;
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4 && iOrdinal != 5) {
                throw new NoWhenBranchMatchedException();
            }
            f = f4;
            i = -2;
            if (f != null) {
                f2 = com.oplus.systemui.plugins.common.util.o.f(context, f.floatValue());
                if (f2 < 1.0f) {
                    f2 = 1.0f;
                }
                lVar2 = new l(data, f2, 2.0f * f2, context);
                lVar = lVar2;
            } else {
                f3 = f3;
                lVar = new l(data, com.oplus.systemui.plugins.common.util.o.f(context, f3), com.oplus.systemui.plugins.common.util.o.f(context, data.h), com.oplus.systemui.plugins.common.util.o.f(context, data.i), this.c);
            }
        } else {
            u uVar = this.p;
            O o = data.e;
            if (o != null) {
                uVar.n();
                uVar.b(o);
            } else {
                uVar.l();
            }
            f3 = f3;
            f = f4;
            i = -2;
            lVar = this.o;
        }
        this.n = lVar;
        if (lVar != 0) {
            int iOrdinal2 = dividerType.ordinal();
            if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                if (f != null) {
                    iF = com.oplus.systemui.plugins.common.util.o.f(context, f.floatValue());
                    if (iF < 1) {
                        iF = 1;
                    }
                } else {
                    iF = com.oplus.systemui.plugins.common.util.o.f(context, AbstractC0594uc.d(f3, 1.0f, 4.0f));
                }
            } else if (iOrdinal2 == 2) {
                iF = i;
            } else if (iOrdinal2 != 3) {
                if (iOrdinal2 != 4 && iOrdinal2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (f != null) {
                    iF = com.oplus.systemui.plugins.common.util.o.f(context, f.floatValue());
                    if (iF < 1) {
                        iF = 1;
                    }
                } else {
                    iF = com.oplus.systemui.plugins.common.util.o.f(context, AbstractC0594uc.d(f3, 1.0f, 4.0f));
                }
            } else {
                iF = this.t;
            }
            FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, iF);
            int iOrdinal3 = dividerType.ordinal();
            if (iOrdinal3 == 0 || iOrdinal3 == 1) {
                o(layoutParams8, 0, this.q);
            } else if (iOrdinal3 == 2) {
                o(layoutParams8, drawable != null ? this.r : 0, this.s);
            } else if (iOrdinal3 != 3) {
                if (iOrdinal3 != 4 && iOrdinal3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                o(layoutParams8, 0, this.q);
            } else {
                o(layoutParams8, 0, this.u);
            }
            r7.addView(lVar, layoutParams8);
        }
        View view5 = this.n;
        if (view5 != null) {
            view5.setContentDescription(data.m);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void f(boolean z) {
        this.a = z;
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((i) obj).a = z;
        }
        this.p.f(z);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void g(boolean z) {
        this.b = z;
        this.p.g(z);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final Class j() {
        return com.oplus.systemui.plugins.shared.template.component.model.t.class;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final String k() {
        return "dividerContainer";
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void l() {
        View view = this.n;
        if (view != null) {
            view.setVisibility(8);
        }
        this.f.setVisibility(8);
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((i) obj).l();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void n() {
        View view = this.n;
        int i = 0;
        if (view != null) {
            view.setVisibility(0);
        }
        if (this.f.getVisibility() == 0) {
            ArrayList arrayList = this.m;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((i) obj).n();
            }
        }
    }
}
