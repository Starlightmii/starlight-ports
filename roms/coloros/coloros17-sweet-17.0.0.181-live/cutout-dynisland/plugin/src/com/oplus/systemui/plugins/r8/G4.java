package com.oplus.systemui.plugins.r8;

import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ G4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void a(C0559t5 c0559t5) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                H4 h4 = (H4) obj;
                h4.getClass();
                float f = c0559t5.b;
                float f2 = c0559t5.c;
                IconLabelView iconLabelView = (IconLabelView) h4.e;
                if (iconLabelView == null) {
                    f = 1.0f;
                    f2 = 1.0f;
                }
                if (iconLabelView != null) {
                    iconLabelView.setPivotX(iconLabelView.getWidth() / 2.0f);
                    IconLabelView iconLabelView2 = (IconLabelView) h4.e;
                    iconLabelView2.setPivotY(iconLabelView2.getHeight() / 2.0f);
                    ((IconLabelView) h4.e).setScaleX(f);
                    ((IconLabelView) h4.e).setScaleY(f2);
                }
                break;
            default:
                Xn this$0 = (Xn) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.a.setTranslationX(c0559t5.a());
                Function1 function1 = this$0.c;
                if (function1 != null) {
                    function1.invoke(Float.valueOf(c0559t5.a()));
                }
                break;
        }
    }
}
