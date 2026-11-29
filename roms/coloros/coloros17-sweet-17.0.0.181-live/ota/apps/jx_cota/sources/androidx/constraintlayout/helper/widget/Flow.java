package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.i;
import androidx.constraintlayout.widget.o;
import p.e;
import p.h;
import p.j;
import p.m;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f934k;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        this.f934k = new h();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ConstraintLayout_Layout_android_orientation) {
                    this.f934k.Z0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_padding) {
                    h hVar = this.f934k;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hVar.f8100w0 = dimensionPixelSize;
                    hVar.f8101x0 = dimensionPixelSize;
                    hVar.f8102y0 = dimensionPixelSize;
                    hVar.f8103z0 = dimensionPixelSize;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingStart) {
                    h hVar2 = this.f934k;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hVar2.f8102y0 = dimensionPixelSize2;
                    hVar2.A0 = dimensionPixelSize2;
                    hVar2.B0 = dimensionPixelSize2;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f934k.f8103z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f934k.A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.f934k.f8100w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.f934k.B0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f934k.f8101x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f934k.X0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f934k.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f934k.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f934k.J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f934k.L0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f934k.K0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f934k.M0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f934k.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f934k.P0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f934k.R0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f934k.Q0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f934k.S0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f934k.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f934k.V0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f934k.W0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f934k.T0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f934k.U0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f934k.Y0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.d = this.f934k;
        q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void l(i iVar, j jVar, o oVar, SparseArray sparseArray) {
        super.l(iVar, jVar, oVar, sparseArray);
        if (jVar instanceof h) {
            h hVar = (h) jVar;
            int i7 = oVar.orientation;
            if (i7 != -1) {
                hVar.Z0 = i7;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void m(e eVar, boolean z10) {
        h hVar = this.f934k;
        int i7 = hVar.f8102y0;
        if (i7 > 0 || hVar.f8103z0 > 0) {
            if (z10) {
                hVar.A0 = hVar.f8103z0;
                hVar.B0 = i7;
            } else {
                hVar.A0 = i7;
                hVar.B0 = hVar.f8103z0;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i7, int i10) {
        r(this.f934k, i7, i10);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public final void r(m mVar, int i7, int i10) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            mVar.V(mode, size, mode2, size2);
            setMeasuredDimension(mVar.D0, mVar.E0);
        }
    }

    public void setFirstHorizontalBias(float f2) {
        this.f934k.P0 = f2;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i7) {
        this.f934k.J0 = i7;
        requestLayout();
    }

    public void setFirstVerticalBias(float f2) {
        this.f934k.Q0 = f2;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i7) {
        this.f934k.K0 = i7;
        requestLayout();
    }

    public void setHorizontalAlign(int i7) {
        this.f934k.V0 = i7;
        requestLayout();
    }

    public void setHorizontalBias(float f2) {
        this.f934k.N0 = f2;
        requestLayout();
    }

    public void setHorizontalGap(int i7) {
        this.f934k.T0 = i7;
        requestLayout();
    }

    public void setHorizontalStyle(int i7) {
        this.f934k.H0 = i7;
        requestLayout();
    }

    public void setLastHorizontalBias(float f2) {
        this.f934k.R0 = f2;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i7) {
        this.f934k.L0 = i7;
        requestLayout();
    }

    public void setLastVerticalBias(float f2) {
        this.f934k.S0 = f2;
        requestLayout();
    }

    public void setLastVerticalStyle(int i7) {
        this.f934k.M0 = i7;
        requestLayout();
    }

    public void setMaxElementsWrap(int i7) {
        this.f934k.Y0 = i7;
        requestLayout();
    }

    public void setOrientation(int i7) {
        this.f934k.Z0 = i7;
        requestLayout();
    }

    public void setPadding(int i7) {
        h hVar = this.f934k;
        hVar.f8100w0 = i7;
        hVar.f8101x0 = i7;
        hVar.f8102y0 = i7;
        hVar.f8103z0 = i7;
        requestLayout();
    }

    public void setPaddingBottom(int i7) {
        this.f934k.f8101x0 = i7;
        requestLayout();
    }

    public void setPaddingLeft(int i7) {
        this.f934k.A0 = i7;
        requestLayout();
    }

    public void setPaddingRight(int i7) {
        this.f934k.B0 = i7;
        requestLayout();
    }

    public void setPaddingTop(int i7) {
        this.f934k.f8100w0 = i7;
        requestLayout();
    }

    public void setVerticalAlign(int i7) {
        this.f934k.W0 = i7;
        requestLayout();
    }

    public void setVerticalBias(float f2) {
        this.f934k.O0 = f2;
        requestLayout();
    }

    public void setVerticalGap(int i7) {
        this.f934k.U0 = i7;
        requestLayout();
    }

    public void setVerticalStyle(int i7) {
        this.f934k.I0 = i7;
        requestLayout();
    }

    public void setWrapMode(int i7) {
        this.f934k.X0 = i7;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
