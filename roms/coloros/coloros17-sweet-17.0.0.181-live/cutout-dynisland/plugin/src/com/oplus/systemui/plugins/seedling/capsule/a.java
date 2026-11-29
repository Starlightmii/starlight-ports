package com.oplus.systemui.plugins.seedling.capsule;

import android.graphics.Rect;
import android.view.View;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.shared.template.section.media.Y0;
import com.oplus.systemui.plugins.shared.template.section.media.g1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.a) {
            case 0:
                h hVar = (h) this.b;
                if (Intrinsics.areEqual(view, hVar.l())) {
                    int i9 = i3 - i;
                    int i10 = i7 - i5;
                    Rect rectM = hVar.m(hVar.x);
                    Rect rect = hVar.D;
                    if (!Intrinsics.areEqual(rectM, rect) || !hVar.G) {
                        rect.set(rectM);
                        hVar.D();
                    }
                    if (i9 != i10 && hVar.v == AnimatorSceneType.NONE) {
                        hVar.C("capsule_container_layout_change");
                        break;
                    }
                }
                break;
            case 1:
                boolean z = i8 - i6 > 0 && i7 - i5 > 0;
                boolean z2 = (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) ? false : true;
                if (z && z2) {
                    com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i iVar = (com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i) this.b;
                    com.oplus.systemui.plugins.common.util.o.d("Notification", "BaseSurfaceViewHolder", com.heytap.log.a.C("[onLayoutChange] key=", iVar.b, ", sendLayoutChangeMsg"), null, 8);
                    com.oplus.systemui.plugins.seedling.notification.surface.b bVar = (com.oplus.systemui.plugins.seedling.notification.surface.b) iVar.e.get();
                    if (bVar != null) {
                        bVar.d(iVar.i(), iVar.b);
                    }
                    break;
                }
                break;
            case 2:
                ((com.heytap.log.util.e) this.b).c();
                break;
            case 3:
                int i11 = i4 - i2;
                int i12 = i8 - i6;
                boolean z3 = (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) ? false : true;
                if (i11 != i12 && z3) {
                    Y0 y0 = (Y0) this.b;
                    y0.s = i11 < y0.G;
                    y0.k.setSmallTabletLand(y0.u());
                    y0.l.setSmallTabletLand(y0.u());
                    y0.p(((Number) ((p) y0.e.f.b).getValue()).intValue());
                    boolean zU = y0.u();
                    StringBuilder sbL = AbstractC0517rj.l(i11, "containerView layout Change: ", " ");
                    sbL.append(y0.G);
                    sbL.append(" ");
                    sbL.append(zU);
                    com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", sbL.toString(), null, 8);
                    break;
                }
                break;
            default:
                if (i5 != i || i7 != i3) {
                    s1 s1Var = (s1) this.b;
                    s1Var.getClass();
                    s1Var.T.post(new g1(s1Var, 1));
                }
                break;
        }
    }
}
