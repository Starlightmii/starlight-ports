package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1487c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1488e;

    public b0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f1488e = true;
        this.f1485a = viewGroup;
        this.f1486b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f1488e = true;
        if (this.f1487c) {
            return !this.d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f1487c = true;
            i0.v.a(this.f1485a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = this.f1487c;
        ViewGroup viewGroup = this.f1485a;
        if (z10 || !this.f1488e) {
            viewGroup.endViewTransition(this.f1486b);
            this.d = true;
        } else {
            this.f1488e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f2) {
        this.f1488e = true;
        if (this.f1487c) {
            return !this.d;
        }
        if (!super.getTransformation(j, transformation, f2)) {
            this.f1487c = true;
            i0.v.a(this.f1485a, this);
        }
        return true;
    }
}
