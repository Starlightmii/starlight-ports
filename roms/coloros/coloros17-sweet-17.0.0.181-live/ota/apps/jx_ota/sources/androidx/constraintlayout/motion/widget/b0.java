package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f972b;
    public final int c;

    public b0(Context context, c0 c0Var, XmlResourceParser xmlResourceParser) {
        this.f972b = -1;
        this.c = 17;
        this.f971a = c0Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.OnClick);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == R$styleable.OnClick_targetId) {
                this.f972b = typedArrayObtainStyledAttributes.getResourceId(index, this.f972b);
            } else if (index == R$styleable.OnClick_clickAction) {
                this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(MotionLayout motionLayout, int i9, c0 c0Var) {
        boolean z10;
        View viewFindViewById;
        int i10 = this.f972b;
        View view = motionLayout;
        if (i10 != -1) {
            viewFindViewById = motionLayout.findViewById(i10);
        }
        if (view == null) {
            view = viewFindViewById;
            Log.e("MotionScene", "OnClick could not find id " + i10);
            return;
        }
        int i11 = c0Var.d;
        int i12 = c0Var.c;
        if (i11 == -1) {
            view = viewFindViewById;
            view.setOnClickListener(this);
            return;
        }
        int i13 = this.c;
        int i14 = i13 & 1;
        if (i14 == 0 || i9 != i11) {
            view = viewFindViewById;
            z10 = false;
        } else {
            z10 = true;
        }
        if (((i14 != 0 && i9 == i11) | z10 | ((i13 & 256) != 0 && i9 == i11) | ((i13 & 16) != 0 && i9 == i12)) || ((i13 & 4096) != 0 && i9 == i12)) {
            view.setOnClickListener(this);
        }
    }

    public final void b(MotionLayout motionLayout) {
        int i9 = this.f972b;
        if (i9 == -1) {
            return;
        }
        View viewFindViewById = motionLayout.findViewById(i9);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(null);
            return;
        }
        Log.e("MotionScene", " (*)  could not find id " + i9);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c0 c0Var = this.f971a;
        d0 d0Var = c0Var.f980j;
        MotionLayout motionLayout = d0Var.f990a;
        if (motionLayout.f952i) {
            if (c0Var.d == -1) {
                int currentState = motionLayout.getCurrentState();
                if (currentState == -1) {
                    motionLayout.y(c0Var.c);
                    return;
                }
                c0 c0Var2 = new c0(d0Var, c0Var);
                c0Var2.d = currentState;
                c0Var2.c = c0Var.c;
                motionLayout.setTransition(c0Var2);
                motionLayout.l(1.0f);
                return;
            }
            c0 c0Var3 = d0Var.c;
            int i9 = this.c;
            int i10 = i9 & 1;
            boolean z10 = true;
            boolean z11 = false;
            boolean z12 = (i10 == 0 && (i9 & 256) == 0) ? false : true;
            int i11 = i9 & 16;
            if (i11 == 0 && (i9 & 4096) == 0) {
                z10 = false;
            }
            if (z12 && z10) {
                if (c0Var3 != c0Var) {
                    motionLayout.setTransition(c0Var);
                }
                if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                    z10 = false;
                    z11 = z12;
                }
            } else {
                z11 = z12;
            }
            if (c0Var != c0Var3) {
                int i12 = c0Var.c;
                int i13 = c0Var.d;
                if (i13 != -1) {
                    int i14 = motionLayout.f944e;
                    if (i14 != i13 && i14 != i12) {
                        return;
                    }
                } else if (motionLayout.f944e == i12) {
                    return;
                }
            }
            if (z11 && i10 != 0) {
                motionLayout.setTransition(c0Var);
                motionLayout.l(1.0f);
                return;
            }
            if (z10 && i11 != 0) {
                motionLayout.setTransition(c0Var);
                motionLayout.l(0.0f);
            } else if (z11 && (i9 & 256) != 0) {
                motionLayout.setTransition(c0Var);
                motionLayout.setProgress(1.0f);
            } else {
                if (!z10 || (i9 & 4096) == 0) {
                    return;
                }
                motionLayout.setTransition(c0Var);
                motionLayout.setProgress(0.0f);
            }
        }
    }
}
