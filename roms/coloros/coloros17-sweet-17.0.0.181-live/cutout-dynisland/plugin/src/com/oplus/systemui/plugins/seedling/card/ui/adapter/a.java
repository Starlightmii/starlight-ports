package com.oplus.systemui.plugins.seedling.card.ui.adapter;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.shared.template.component.media.view.DirectionAwareSeekBar;
import com.oplus.systemui.plugins.shared.template.section.media.K0;
import com.oplus.systemui.plugins.shared.template.section.media.g1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnTouchListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ View d;

    public /* synthetic */ a(int i, View view, Object obj) {
        this.b = i;
        this.c = obj;
        this.d = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View view2 = this.d;
        Object obj = this.c;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNull(motionEvent);
                ((d) obj).d.b((CardView) view2, motionEvent);
                return true;
            case 1:
                int i = InstantContainer.x;
                InstantContainer instantContainer = (InstantContainer) obj;
                if (motionEvent.getAction() == 0) {
                    instantContainer.k = true;
                }
                com.oplus.systemui.plugins.seedling.card.ui.view.touch.b bVar = instantContainer.w;
                Intrinsics.checkNotNull(motionEvent);
                bVar.b(view2, motionEvent);
                return true;
            default:
                int action = motionEvent.getAction();
                if (action == 0) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (action == 1 || action == 3) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                    s1 s1Var = (s1) obj;
                    Handler handler = s1Var.e0;
                    g1 g1Var = s1Var.A0;
                    handler.removeCallbacks(g1Var);
                    handler.postDelayed(g1Var, 1000L);
                    int progress = ((DirectionAwareSeekBar) view2).getProgress();
                    K0 k0 = s1Var.k;
                    o.d("Template", "MediaPlayerSection", "OnTouchFinish StopTrackingTouch seekbar.progress=" + progress + " vm.progress=" + ((p) k0.r.b).getValue() + " duration=" + ((p) k0.s.b).getValue(), null, 8);
                }
                return false;
        }
    }
}
