package b4;

import android.content.Context;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class u extends p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final boolean f2609o = Log.isLoggable("COUIViewTouchAnimator", 3);

    public u(Context context, View view) {
        super(context);
        r rVar = new r(0, this);
        s sVar = new s(0, this);
        this.j = view;
        if (view != null) {
            view.setOnTouchListener(sVar);
            view.addOnLayoutChangeListener(rVar);
        }
        a(new t(0, this));
    }

    public static void s(u uVar, o oVar) {
        View view = uVar.j;
        if (view != null) {
            view.setScaleX(oVar.f2588c);
            uVar.j.setScaleY(oVar.d);
            uVar.j.setTranslationX(oVar.a());
            uVar.j.setTranslationY(oVar.b());
        }
        if (f2609o) {
            Log.d("COUIViewTouchAnimator", "onAnimationUpdate: getScaleX=" + oVar.f2588c + " getScaleY=" + oVar.d + " getTranslateX=" + oVar.a() + " getTranslateY=" + oVar.b());
        }
    }
}
