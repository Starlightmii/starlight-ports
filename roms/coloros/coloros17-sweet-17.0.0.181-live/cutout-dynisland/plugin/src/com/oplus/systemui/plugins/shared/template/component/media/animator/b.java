package com.oplus.systemui.plugins.shared.template.component.media.animator;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.oplus.systemui.plugins.r8.I6;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {
    public final /* synthetic */ List b;
    public final /* synthetic */ e c;
    public final /* synthetic */ LinkedHashMap d;
    public final /* synthetic */ boolean e;

    public b(View view, List list, e eVar, LinkedHashMap linkedHashMap, boolean z) {
        this.b = list;
        this.c = eVar;
        this.d = linkedHashMap;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar;
        List list = this.b;
        int iH = kotlin.collections.a.H(I6.W(list));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            eVar = this.c;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            View view = (View) next;
            boolean z = view instanceof TextView;
            eVar.getClass();
            linkedHashMap.put(next, new a((z && view.getLayoutDirection() == 1) ? view.getRight() : view.getLeft()));
        }
        int iH2 = kotlin.collections.a.H(I6.W(list));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iH2 >= 16 ? iH2 : 16);
        for (Object obj : list) {
            View view2 = (View) obj;
            linkedHashMap2.put(obj, new a(((a) kotlin.collections.a.F(this.d, view2)).a - ((a) kotlin.collections.a.F(linkedHashMap, view2)).a));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(this.e ? 400L : 320L);
        valueAnimatorOfFloat.setInterpolator(e.n);
        valueAnimatorOfFloat.addUpdateListener(new c(linkedHashMap2));
        valueAnimatorOfFloat.start();
        eVar.m = valueAnimatorOfFloat;
    }
}
