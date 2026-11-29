package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.H4;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class V0 implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ Y0 c;

    public /* synthetic */ V0(Y0 y0, int i) {
        this.b = i;
        this.c = y0;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Y0 y0 = this.c;
                if (zBooleanValue) {
                    if (!y0.j) {
                        y0.j = true;
                        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", "enter lock immersive mode", null, 8);
                        y0.s("enter lock immersive mode screen");
                    }
                } else if (y0.j) {
                    com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", "exit lock immersive mode", null, 8);
                    if (y0.i) {
                        y0.s("exit lock immersive mode screen");
                    }
                    y0.j = false;
                }
                Y0.n(y0);
                break;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                Y0 y1 = this.c;
                y1.n.setAodModeStyle(zBooleanValue2);
                Y0.n(y1);
                break;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                Y0 y2 = this.c;
                y2.k.setSmoothCorner(iIntValue);
                y2.l.setSmoothCorner(iIntValue);
                y2.t().m(iIntValue);
                break;
            case 3:
                com.oplus.systemui.plugins.shared.template.section.model.media.g gVar = (com.oplus.systemui.plugins.shared.template.section.model.media.g) obj;
                com.oplus.systemui.plugins.common.util.o.t("Template", "MediaPlayerImmersiveSection", "[BgModelChanged] model: " + gVar);
                Y0 y3 = this.c;
                boolean z = gVar instanceof com.oplus.systemui.plugins.shared.template.section.model.media.b;
                y3.t().h = z;
                y3.o.setMeasureAllChildren(!z);
                if (gVar instanceof com.oplus.systemui.plugins.shared.template.section.model.media.a) {
                    C0914q c0914q = y3.e;
                    boolean zQ = c0914q.q();
                    boolean z2 = y3.r;
                    if (zQ) {
                        if (z2 && ((Boolean) ((kotlinx.coroutines.flow.p) c0914q.e.b).getValue()).booleanValue()) {
                            y3.v(true, false);
                        }
                    } else if (z2) {
                        y3.v(false, false);
                    }
                    y3.x.g((com.oplus.systemui.plugins.shared.template.section.model.media.a) gVar);
                    y3.o(y3.k, null);
                    y3.o(y3.l, null);
                }
                break;
            case 4:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                Y0 y4 = this.c;
                Object value = ((kotlinx.coroutines.flow.p) y4.e.g.b).getValue();
                C0914q c0914q2 = y4.e;
                boolean zQ2 = c0914q2.q();
                C0294jj c0294jj = c0914q2.e;
                Object value2 = ((kotlinx.coroutines.flow.p) c0294jj.b).getValue();
                StringBuilder sb = new StringBuilder("pkg: ");
                sb.append(value);
                sb.append(", lyricUiMode=");
                sb.append(zBooleanValue3);
                sb.append(", hasLyric=");
                sb.append(zQ2);
                sb.append(", isLargeScreen=");
                boolean z3 = y4.r;
                sb.append(z3);
                sb.append(", immersiveMode: ");
                sb.append(value2);
                com.oplus.systemui.plugins.common.util.o.t("Template", "MediaPlayerImmersiveSection", sb.toString());
                y4.t().g = zBooleanValue3;
                C0890e c0890e = y4.x;
                c0890e.getClass();
                com.oplus.systemui.plugins.common.util.o.d("Template", "ImmersiveBackgroundController", "[onLyricModeChanged] lyricVis: " + zBooleanValue3, null, 8);
                c0890e.p = zBooleanValue3;
                ViewGroup viewGroup = c0890e.h;
                if (viewGroup == null || !viewGroup.isAttachedToWindow()) {
                    InterfaceC0884b interfaceC0884b = c0890e.i;
                    H4 h4 = c0890e.g;
                    if (Intrinsics.areEqual(interfaceC0884b, h4)) {
                        h4.i(c0890e.p);
                    }
                }
                if (((Boolean) ((kotlinx.coroutines.flow.p) c0294jj.b).getValue()).booleanValue() && !z3) {
                    if (zBooleanValue3) {
                        Y0.m(y4, 1, 2);
                    } else {
                        Y0.m(y4, 2, 1);
                    }
                }
                break;
            default:
                this.c.w((com.oplus.systemui.plugins.shared.template.section.model.media.h) obj);
                break;
        }
        return Unit.a;
    }
}
