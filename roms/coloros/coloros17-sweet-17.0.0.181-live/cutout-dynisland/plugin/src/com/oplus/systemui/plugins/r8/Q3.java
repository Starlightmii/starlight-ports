package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.template.component.media.view.SmartShapeableImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Q3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public Q3(Context context, Context hostContext, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.b = context;
        View viewFindViewById = rootView.findViewById(R.id.img_large_album_art);
        SmartShapeableImageView smartShapeableImageView = (SmartShapeableImageView) viewFindViewById;
        smartShapeableImageView.m();
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "also(...)");
        this.c = smartShapeableImageView;
        View viewFindViewById2 = rootView.findViewById(R.id.img_large_album_art_next);
        SmartShapeableImageView smartShapeableImageView2 = (SmartShapeableImageView) viewFindViewById2;
        smartShapeableImageView2.m();
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "also(...)");
        this.d = smartShapeableImageView2;
        View viewFindViewById3 = rootView.findViewById(R.id.lyrics_recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.e = viewFindViewById3;
    }

    public void a(String str) {
        C0437om c0437om = (C0437om) ((HashMap) this.b).get(str);
        if (c0437om == null) {
            throw new IllegalArgumentException(com.heytap.log.a.C("springId ", str, " does not reference a registered spring"));
        }
        ((CopyOnWriteArraySet) this.c).add(c0437om);
        if (this.a) {
            this.a = false;
            B0 b0 = (B0) this.d;
            if (b0.d) {
                return;
            }
            b0.d = true;
            b0.e = SystemClock.uptimeMillis();
            A0 a0 = b0.c;
            Choreographer choreographer = b0.b;
            choreographer.removeFrameCallback(a0);
            choreographer.postFrameCallback(a0);
        }
    }

    public void b() {
        StringBuilder sb = new StringBuilder("[");
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append(obj.toString());
            sb.append(", ");
        }
        sb.append("], count=");
        sb.append(((AtomicInteger) this.c).get());
        Log.i("AnimationScheduler", sb.toString());
    }

    public Q3(B0 b0) {
        this.b = new HashMap();
        this.c = new CopyOnWriteArraySet();
        this.e = new CopyOnWriteArraySet();
        this.a = true;
        this.d = b0;
        b0.a = this;
    }

    public Q3(R3 r3) {
        this.e = r3;
        this.a = Log.isLoggable("AnimationScheduler", 3);
        this.b = new ArrayList();
        this.c = new AtomicInteger(0);
        this.d = new AtomicInteger(0);
    }
}
