package t;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public final class y implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f9303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9305c;

    public y(Context context, z zVar, XmlResourceParser xmlResourceParser) {
        this.f9304b = -1;
        this.f9305c = 17;
        this.f9303a = zVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.OnClick);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.OnClick_targetId) {
                this.f9304b = typedArrayObtainStyledAttributes.getResourceId(index, this.f9304b);
            } else if (index == R$styleable.OnClick_clickAction) {
                this.f9305c = typedArrayObtainStyledAttributes.getInt(index, this.f9305c);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(MotionLayout motionLayout, int i7, z zVar) {
        boolean z10;
        View viewFindViewById;
        int i10 = this.f9304b;
        View view = motionLayout;
        if (i10 != -1) {
            viewFindViewById = motionLayout.findViewById(i10);
        }
        if (view == null) {
            view = viewFindViewById;
            Log.e("MotionScene", "OnClick could not find id " + i10);
            return;
        }
        int i11 = zVar.d;
        int i12 = zVar.f9308c;
        if (i11 == -1) {
            view = viewFindViewById;
            view.setOnClickListener(this);
            return;
        }
        int i13 = this.f9305c;
        int i14 = i13 & 1;
        if (i14 == 0 || i7 != i11) {
            view = viewFindViewById;
            z10 = false;
        } else {
            z10 = true;
        }
        if (((i14 != 0 && i7 == i11) | z10 | ((i13 & CpioConstants.C_IRUSR) != 0 && i7 == i11) | ((i13 & 16) != 0 && i7 == i12)) || ((i13 & 4096) != 0 && i7 == i12)) {
            view.setOnClickListener(this);
        }
    }

    public final void b(MotionLayout motionLayout) {
        int i7 = this.f9304b;
        if (i7 == -1) {
            return;
        }
        View viewFindViewById = motionLayout.findViewById(i7);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(null);
            return;
        }
        Log.e("MotionScene", " (*)  could not find id " + i7);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        z zVar = this.f9303a;
        a0 a0Var = zVar.j;
        MotionLayout motionLayout = a0Var.f9113a;
        if (motionLayout.j) {
            if (zVar.d == -1) {
                int currentState = motionLayout.getCurrentState();
                if (currentState == -1) {
                    motionLayout.D(zVar.f9308c);
                    return;
                }
                z zVar2 = new z(a0Var, zVar);
                zVar2.d = currentState;
                zVar2.f9308c = zVar.f9308c;
                motionLayout.setTransition(zVar2);
                motionLayout.C();
                return;
            }
            z zVar3 = a0Var.f9115c;
            int i7 = this.f9305c;
            int i10 = i7 & 1;
            boolean z10 = true;
            boolean z11 = false;
            boolean z12 = (i10 == 0 && (i7 & CpioConstants.C_IRUSR) == 0) ? false : true;
            int i11 = i7 & 16;
            if (i11 == 0 && (i7 & 4096) == 0) {
                z10 = false;
            }
            if (z12 && z10) {
                if (zVar3 != zVar) {
                    motionLayout.setTransition(zVar);
                }
                if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                    z10 = false;
                    z11 = z12;
                }
            } else {
                z11 = z12;
            }
            if (zVar != zVar3) {
                int i12 = zVar.f9308c;
                int i13 = zVar.d;
                if (i13 != -1) {
                    int i14 = motionLayout.f972f;
                    if (i14 != i13 && i14 != i12) {
                        return;
                    }
                } else if (motionLayout.f972f == i12) {
                    return;
                }
            }
            if (z11 && i10 != 0) {
                motionLayout.setTransition(zVar);
                motionLayout.C();
                return;
            }
            if (z10 && i11 != 0) {
                motionLayout.setTransition(zVar);
                motionLayout.n(0.0f);
            } else if (z11 && (i7 & CpioConstants.C_IRUSR) != 0) {
                motionLayout.setTransition(zVar);
                motionLayout.setProgress(1.0f);
            } else {
                if (!z10 || (i7 & 4096) == 0) {
                    return;
                }
                motionLayout.setTransition(zVar);
                motionLayout.setProgress(0.0f);
            }
        }
    }
}
