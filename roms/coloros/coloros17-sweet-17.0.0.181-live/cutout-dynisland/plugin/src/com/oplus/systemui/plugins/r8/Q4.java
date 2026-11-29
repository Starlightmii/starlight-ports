package com.oplus.systemui.plugins.r8;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import com.oplus.systemui.plugins.shared.template.component.media.view.DirectionAwareSeekBar;
import com.oplus.systemui.plugins.shared.template.component.media.view.RotatableImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q4 implements Z3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Q4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.Z3
    public final void a(float f) {
        U4 mOnSeekBarChangeListener;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                com.coui.appcompat.seekbar.core.a this$0 = (com.coui.appcompat.seekbar.core.a) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.getMPixPerProgress() > 0.0f) {
                    float seekBarLength = this$0.getSeekBarLength();
                    if (seekBarLength > 0.0f) {
                        C0241hl state = this$0.getState();
                        int i = state.a;
                        float mPixPerProgress = seekBarLength > 0.0f ? (f - (this$0.getMPixPerProgress() * state.c)) / seekBarLength : 0.0f;
                        float fM = this$0.m();
                        state.n = AbstractC0594uc.d(mPixPerProgress, fM > 0.0f ? fM : -1.0f, 2.0f);
                        state.o = AbstractC0594uc.d(mPixPerProgress, fM, 1.0f);
                        int iE = AbstractC0594uc.e((int) (f / this$0.getMPixPerProgress()), this$0.g.d, state.b);
                        state.a = iE;
                        this$0.setMInternalProgress(iE);
                        this$0.y(state.a);
                        if (i != state.a && (mOnSeekBarChangeListener = this$0.getMOnSeekBarChangeListener()) != null) {
                            ((com.oplus.systemui.plugins.shared.template.section.media.m1) mOnSeekBarChangeListener).a(this$0, state.a);
                        }
                        this$0.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                com.coui.appcompat.seekbar.core.b this$1 = (com.coui.appcompat.seekbar.core.b) obj;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                this$1.n(AbstractC0594uc.d(f / 100.0f, 0.0f, 1.0f));
                if (this$1.H) {
                    C0241hl c0241hl = this$1.g;
                    if (c0241hl.z - c0241hl.y >= this$1.getMinEnlargeHeight()) {
                        this$1.H = false;
                        this$1.post(this$1.I);
                    }
                }
                break;
            case 2:
                A6 this$2 = (A6) obj;
                Intrinsics.checkNotNullParameter(this$2, "this$0");
                Wg wg = this$2.c;
                if (wg != null) {
                    com.coui.appcompat.seekbar.a aVar = (com.coui.appcompat.seekbar.a) wg.c;
                    if (aVar.getMPixPerProgress() > 0.0f) {
                        float seekBarLength2 = aVar.getSeekBarLength();
                        float fM2 = aVar.m();
                        int i2 = aVar.g.d;
                        float mPixPerProgress2 = aVar.getMPixPerProgress() * i2;
                        if (fM2 > 0.0f && f < mPixPerProgress2) {
                            f = mPixPerProgress2;
                        }
                        aVar.getMState().a = (int) (f / aVar.getMPixPerProgress());
                        aVar.getMState().a = AbstractC0594uc.e(aVar.getMState().a, i2, aVar.getMState().b);
                        aVar.getMState().n = seekBarLength2 > 0.0f ? (f - (aVar.getMPixPerProgress() * aVar.getMState().c)) / seekBarLength2 : 0.0f;
                        aVar.getMState().n = AbstractC0594uc.d(aVar.getMState().n, fM2, 1.0f);
                        aVar.getMState().o = aVar.getMState().n;
                        aVar.y(aVar.getMState().a);
                        aVar.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                Ja this$3 = (Ja) obj;
                Intrinsics.checkNotNullParameter(this$3, "this$0");
                C0241hl c0241hl2 = this$3.b;
                if (c0241hl2 != null) {
                    c0241hl2.o = f / 1000;
                    com.coui.appcompat.seekbar.a aVar2 = this$3.c;
                    if (aVar2 != null) {
                        aVar2.invalidate();
                    }
                }
                break;
            case 4:
                Sc this$4 = (Sc) obj;
                Intrinsics.checkNotNullParameter(this$4, "this$0");
                float fD = AbstractC0594uc.d(f / 10000.0f, 0.0f, 1.0f);
                float f2 = this$4.s;
                this$4.p = AbstractC0594uc.d(com.heytap.log.a.a(this$4.t, f2, fD, f2), 0.0f, 1.0f);
                this$4.e.invalidate();
                break;
            case 5:
                Le this$5 = (Le) obj;
                Intrinsics.checkNotNullParameter(this$5, "this$0");
                int min = ((DirectionAwareSeekBar) this$5.a.c).getMin();
                DirectionAwareSeekBar directionAwareSeekBar = (DirectionAwareSeekBar) this$5.a.c;
                directionAwareSeekBar.setProgress(AbstractC0594uc.e((int) f, min, directionAwareSeekBar.getMax()));
                break;
            case 6:
                Cn this$6 = (Cn) obj;
                Intrinsics.checkNotNullParameter(this$6, "this$0");
                C0241hl c0241hl3 = this$6.a;
                float f3 = this$6.d;
                float fA = com.heytap.log.a.a(this$6.e, f3, f / 10000.0f, f3);
                c0241hl3.t = fA >= 0.0f ? fA : 0.0f;
                ((DirectionAwareSeekBar) this$6.b.c).invalidate();
                break;
            case 7:
                com.heytap.log.appender.a aVar3 = (com.heytap.log.appender.a) obj;
                com.oplus.systemui.plugins.common.util.o.s((View) aVar3.c).c = f;
                View view = (View) aVar3.c;
                if (f > 0.1f) {
                    view.setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP));
                } else {
                    view.setRenderEffect(null);
                }
                break;
            case 8:
                ((Function1) obj).invoke(Float.valueOf(f));
                break;
            default:
                int i3 = RotatableImageView.v;
                ((RotatableImageView) obj).e(f / 1000.0f);
                break;
        }
    }
}
