package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class ListSelectedItemLayout extends COUICheckedLinearLayout implements d2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f4301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4302b;
    public boolean c;
    public final s2.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s2.a f4303e;

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9);
        RectF rectF = new RectF();
        this.f4301a = rectF;
        this.f4302b = true;
        this.c = false;
        new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        new com.coui.appcompat.animation.c();
        this.f4303e = new s2.a(getContext(), 1);
        Path layoutPath = getLayoutPath();
        if (layoutPath != null) {
            this.f4303e.f12933v = layoutPath;
        } else {
            s2.a aVar = this.f4303e;
            aVar.f12934w = rectF;
            aVar.f12930s = 0.0f;
            aVar.f12931t = 0.0f;
        }
        s2.c cVar = new s2.c(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), this.f4303e});
        this.d = cVar;
        cVar.b(this.f4302b);
        super.setBackground(this.d);
        setDefaultFocusHighlightEnabled(false);
    }

    public final void a(MotionEvent motionEvent) {
        if (isEnabled() && isClickable() && this.f4302b) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    b();
                    return;
                }
                return;
            }
            s2.c cVar = this.d;
            if (cVar == null) {
                return;
            }
            cVar.d(true);
        }
    }

    public final void b() {
        s2.c cVar = this.d;
        if (cVar == null) {
            return;
        }
        cVar.d(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.c) {
            if (isEnabled() && motionEvent.getActionMasked() == 9) {
                this.f4303e.c(R.attr.state_hovered, true, true, true);
            }
            if (motionEvent.getActionMasked() == 10) {
                this.f4303e.c(R.attr.state_hovered, false, false, true);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.c) {
            a(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Path getLayoutPath() {
        return null;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        this.f4301a.set(0.0f, 0.0f, i9, i10);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.c) {
            a(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        s2.c cVar = this.d;
        if (cVar == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cVar.e(new ColorDrawable(0));
        } else {
            cVar.e(drawable);
        }
    }

    @Deprecated
    public void setBackgroundAnimationDrawable(Drawable drawable) {
    }

    public void setBackgroundAnimationEnabled(boolean z10) {
        this.f4302b = z10;
        s2.c cVar = this.d;
        if (cVar == null) {
            return;
        }
        cVar.b(z10);
    }

    public void setConfigurationChangeListener(d2.c cVar) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        if (!z10 && isEnabled()) {
            b();
        }
        super.setEnabled(z10);
    }

    public void setPositionInGroup(int i9) {
    }

    public void setPressScaleEffectEnable(boolean z10) {
        s2.c cVar = this.d;
        if (cVar == null) {
            return;
        }
        if (!z10) {
            cVar.f12946b = false;
            f2.d dVar = cVar.c;
            if (dVar != null) {
                dVar.d = null;
                return;
            }
            return;
        }
        cVar.f12946b = true;
        f2.d dVar2 = cVar.c;
        if (dVar2 == null) {
            cVar.c = new f2.d(this);
            return;
        }
        dVar2.d = this;
        dVar2.f8797g = getContext();
        cVar.c.getClass();
    }

    public ListSelectedItemLayout(Context context) {
        this(context, null);
    }

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }
}
