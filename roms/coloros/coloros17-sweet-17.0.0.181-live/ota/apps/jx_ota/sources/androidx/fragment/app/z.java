package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public final class z extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1792b;
    public boolean c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1793e;

    public z(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f1793e = true;
        this.f1791a = viewGroup;
        this.f1792b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j2, Transformation transformation) {
        this.f1793e = true;
        if (this.c) {
            return !this.d;
        }
        if (!super.getTransformation(j2, transformation)) {
            this.c = true;
            androidx.core.view.x.a(this.f1791a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = this.c;
        ViewGroup viewGroup = this.f1791a;
        if (z10 || !this.f1793e) {
            viewGroup.endViewTransition(this.f1792b);
            this.d = true;
        } else {
            this.f1793e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j2, Transformation transformation, float f3) {
        this.f1793e = true;
        if (this.c) {
            return !this.d;
        }
        if (!super.getTransformation(j2, transformation, f3)) {
            this.c = true;
            androidx.core.view.x.a(this.f1791a, this);
        }
        return true;
    }
}
