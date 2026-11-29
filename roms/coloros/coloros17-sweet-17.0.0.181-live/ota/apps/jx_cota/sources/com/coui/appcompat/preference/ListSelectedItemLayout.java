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
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public class ListSelectedItemLayout extends COUICheckedLinearLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f3500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3502c;
    public final l5.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l5.a f3503e;

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7);
        RectF rectF = new RectF();
        this.f3500a = rectF;
        this.f3501b = true;
        this.f3502c = false;
        new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        new x3.c();
        this.f3503e = new l5.a(getContext(), 1);
        Path layoutPath = getLayoutPath();
        if (layoutPath != null) {
            this.f3503e.f6964p = layoutPath;
        } else {
            l5.a aVar = this.f3503e;
            aVar.f6965q = rectF;
            aVar.f6961m = 0.0f;
            aVar.f6962n = 0.0f;
        }
        l5.c cVar = new l5.c(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), this.f3503e});
        this.d = cVar;
        cVar.b(this.f3501b);
        super.setBackground(this.d);
        setDefaultFocusHighlightEnabled(false);
    }

    public final void a(MotionEvent motionEvent) {
        if (isEnabled() && isClickable() && this.f3501b) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    b();
                    return;
                }
                return;
            }
            l5.c cVar = this.d;
            if (cVar == null) {
                return;
            }
            cVar.e(true);
        }
    }

    public final void b() {
        l5.c cVar = this.d;
        if (cVar == null) {
            return;
        }
        cVar.e(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f3502c) {
            if (isEnabled() && motionEvent.getActionMasked() == 9) {
                this.f3503e.c(R.attr.state_hovered, true, true, true);
            }
            if (motionEvent.getActionMasked() == 10) {
                this.f3503e.c(R.attr.state_hovered, false, false, true);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f3502c) {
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
    public void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        this.f3500a.set(0.0f, 0.0f, i7, i10);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f3502c) {
            a(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        l5.c cVar = this.d;
        if (cVar == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cVar.f(new ColorDrawable(0));
        } else {
            cVar.f(drawable);
        }
    }

    @Deprecated
    public void setBackgroundAnimationDrawable(Drawable drawable) {
    }

    public void setBackgroundAnimationEnabled(boolean z10) {
        this.f3501b = z10;
        l5.c cVar = this.d;
        if (cVar == null) {
            return;
        }
        cVar.b(z10);
    }

    public void setConfigurationChangeListener(v4.c cVar) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        if (!z10 && isEnabled()) {
            b();
        }
        super.setEnabled(z10);
    }

    public void setPositionInGroup(int i7) {
    }

    public void setPressScaleEffectEnable(boolean z10) {
        l5.c cVar = this.d;
        if (cVar == null) {
            return;
        }
        if (z10) {
            cVar.c(this);
            return;
        }
        cVar.f6977b = false;
        y4.a aVar = cVar.f6978c;
        if (aVar != null) {
            aVar.d = null;
        }
    }

    public ListSelectedItemLayout(Context context) {
        this(context, null);
    }

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }
}
