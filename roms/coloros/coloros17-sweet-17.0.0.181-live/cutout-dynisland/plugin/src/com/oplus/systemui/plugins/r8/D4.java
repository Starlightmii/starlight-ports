package com.oplus.systemui.plugins.r8;

import android.view.View;
import com.oplus.systemui.plugins.shared.template.component.media.view.DirectionAwareSeekBar;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D4 implements Y3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ D4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.Y3
    public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
        switch (this.a) {
            case 0:
                ((E4) this.b).s(abstractC0029a4);
                break;
            case 1:
                com.coui.appcompat.seekbar.core.a this$0 = (com.coui.appcompat.seekbar.core.a) this.b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (!this$0.getState().I) {
                    this$0.U = false;
                }
                this$0.setMInternalProgress(this$0.getState().a);
                Ja ja = this$0.N;
                if (ja != null) {
                    float f3 = this$0.getState().o;
                    C0086c5 c0086c5 = ja.a;
                    if (c0086c5 != null) {
                        c0086c5.d = f3 * 1000;
                        c0086c5.e = true;
                    }
                }
                break;
            case 2:
                com.coui.appcompat.seekbar.core.b this$1 = (com.coui.appcompat.seekbar.core.b) this.b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                if (!z && this$1.H) {
                    this$1.H = false;
                    this$1.post(this$1.I);
                    break;
                }
                break;
            case 3:
                Sc this$2 = (Sc) this.b;
                Intrinsics.checkNotNullParameter(this$2, "this$0");
                if (!z) {
                    this$2.p = this$2.t;
                    this$2.e.invalidate();
                }
                break;
            case 4:
                Le this$3 = (Le) this.b;
                Intrinsics.checkNotNullParameter(this$3, "this$0");
                if (!z) {
                    DirectionAwareSeekBar directionAwareSeekBar = (DirectionAwareSeekBar) this$3.a.c;
                    directionAwareSeekBar.setProgress(directionAwareSeekBar.getMin());
                    this$3.d = false;
                    DirectionAwareSeekBar directionAwareSeekBar2 = (DirectionAwareSeekBar) this$3.a.c;
                    directionAwareSeekBar2.P();
                    directionAwareSeekBar2.invalidate();
                }
                break;
            case 5:
                if (!z && 0.0f == f) {
                    com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i iVar = (com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i) this.b;
                    iVar.q(1.0f);
                    iVar.r(false);
                    break;
                }
                break;
            case 6:
                if (!z) {
                    com.oplus.systemui.plugins.common.util.o.s((View) ((com.heytap.log.appender.a) this.b).c).c = -1.0f;
                }
                break;
            default:
                ((Function1) this.b).invoke(Boolean.valueOf(z));
                break;
        }
    }
}
