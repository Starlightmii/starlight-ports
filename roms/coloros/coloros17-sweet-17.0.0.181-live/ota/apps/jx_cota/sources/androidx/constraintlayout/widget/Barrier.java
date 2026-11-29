package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1074i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p.a f1075k;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f1075k.f7991x0;
    }

    public int getMargin() {
        return this.f1075k.f7992y0;
    }

    public int getType() {
        return this.f1074i;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        this.f1075k = new p.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f1075k.f7991x0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f1075k.f7992y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.d = this.f1075k;
        q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void l(i iVar, p.j jVar, o oVar, SparseArray sparseArray) {
        super.l(iVar, jVar, oVar, sparseArray);
        if (jVar instanceof p.a) {
            p.a aVar = (p.a) jVar;
            boolean z10 = ((p.f) jVar.V).f8069z0;
            j jVar2 = iVar.f1132e;
            r(aVar, jVar2.f1148g0, z10);
            aVar.f7991x0 = jVar2.f1163o0;
            aVar.f7992y0 = jVar2.f1150h0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void m(p.e eVar, boolean z10) {
        r(eVar, this.f1074i, z10);
    }

    public final void r(p.e eVar, int i7, boolean z10) {
        this.j = i7;
        if (z10) {
            int i10 = this.f1074i;
            if (i10 == 5) {
                this.j = 1;
            } else if (i10 == 6) {
                this.j = 0;
            }
        } else {
            int i11 = this.f1074i;
            if (i11 == 5) {
                this.j = 0;
            } else if (i11 == 6) {
                this.j = 1;
            }
        }
        if (eVar instanceof p.a) {
            ((p.a) eVar).f7990w0 = this.j;
        }
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f1075k.f7991x0 = z10;
    }

    public void setDpMargin(int i7) {
        this.f1075k.f7992y0 = (int) ((i7 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i7) {
        this.f1075k.f7992y0 = i7;
    }

    public void setType(int i7) {
        this.f1074i = i7;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        super.setVisibility(8);
    }
}
