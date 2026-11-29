package com.oplus.systemui.plugins.shared.template.common;

import android.view.View;
import com.oplus.systemui.plugins.r8.RunnableC0337l6;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static c a(final View view, Function0 playing, final Function0 playToPause, final Function0 pauseToPlay, final Function0 playToPauseUi, final Function0 pauseToPlayUi, Function0 uiCheck, final long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(playing, "playing");
        Intrinsics.checkNotNullParameter(playToPause, "playToPause");
        Intrinsics.checkNotNullParameter(pauseToPlay, "pauseToPlay");
        Intrinsics.checkNotNullParameter(playToPauseUi, "playToPauseUi");
        Intrinsics.checkNotNullParameter(pauseToPlayUi, "pauseToPlayUi");
        Intrinsics.checkNotNullParameter(uiCheck, "uiCheck");
        if (!view.isClickable()) {
            view.setOnClickListener(null);
            return new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(27);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = ((Boolean) playing.invoke()).booleanValue();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        final RunnableC0337l6 runnableC0337l6 = new RunnableC0337l6(booleanRef, uiCheck, booleanRef2, playing, 3);
        final com.oplus.systemui.plugins.seedling.data.schedule.c cVar = new com.oplus.systemui.plugins.seedling.data.schedule.c(booleanRef3, objectRef2, objectRef, pauseToPlay, playToPause, 1);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.systemui.plugins.shared.template.common.e
            /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                booleanRef.element = false;
                RunnableC0337l6 runnableC0337l7 = runnableC0337l6;
                View view3 = view;
                view3.removeCallbacks(runnableC0337l7);
                Ref.BooleanRef booleanRef4 = booleanRef2;
                if (booleanRef4.element) {
                    playToPauseUi.invoke();
                    booleanRef4.element = false;
                } else {
                    pauseToPlayUi.invoke();
                    booleanRef4.element = true;
                }
                boolean z = booleanRef4.element;
                Ref.BooleanRef booleanRef5 = booleanRef3;
                boolean z2 = booleanRef5.element;
                Ref.ObjectRef objectRef3 = objectRef2;
                com.oplus.systemui.plugins.seedling.data.schedule.c cVar2 = cVar;
                if (z2) {
                    objectRef3.element = Boolean.valueOf(z);
                    view3.removeCallbacks(cVar2);
                    view3.postDelayed(cVar2, 300L);
                } else {
                    Function0 function0 = pauseToPlay;
                    Function0 function1 = playToPause;
                    Ref.ObjectRef objectRef4 = objectRef;
                    if (z) {
                        function0.invoke();
                    } else {
                        function1.invoke();
                    }
                    objectRef4.element = Boolean.valueOf(z);
                    booleanRef5.element = true;
                    objectRef3.element = null;
                    view3.postDelayed(cVar2, 300L);
                }
                view3.postDelayed(runnableC0337l7, j);
            }
        });
        return new k(booleanRef, view, cVar, runnableC0337l6, booleanRef3, objectRef2, booleanRef2);
    }
}
