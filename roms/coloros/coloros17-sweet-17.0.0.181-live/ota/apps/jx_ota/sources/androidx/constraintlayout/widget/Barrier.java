package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n.a f1217j;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f1217j = new n.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f1217j.f11667j0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f1217j.f11668k0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
        }
        this.d = this.f1217j;
        l();
    }

    public int getMargin() {
        return this.f1217j.f11668k0;
    }

    public int getType() {
        return this.f1215h;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void h(j jVar, n.l lVar, p pVar, SparseArray sparseArray) {
        super.h(jVar, lVar, pVar, sparseArray);
        if (lVar instanceof n.a) {
            n.a aVar = (n.a) lVar;
            boolean z10 = ((n.g) lVar.K).f11724k0;
            k kVar = jVar.d;
            m(aVar, kVar.f1259b0, z10);
            aVar.f11667j0 = kVar.f1272j0;
            aVar.f11668k0 = kVar.f1260c0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void i(n.f fVar, boolean z10) {
        m(fVar, this.f1215h, z10);
    }

    public final void m(n.f fVar, int i9, boolean z10) {
        this.f1216i = i9;
        if (z10) {
            int i10 = this.f1215h;
            if (i10 == 5) {
                this.f1216i = 1;
            } else if (i10 == 6) {
                this.f1216i = 0;
            }
        } else {
            int i11 = this.f1215h;
            if (i11 == 5) {
                this.f1216i = 0;
            } else if (i11 == 6) {
                this.f1216i = 1;
            }
        }
        if (fVar instanceof n.a) {
            ((n.a) fVar).f11666i0 = this.f1216i;
        }
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f1217j.f11667j0 = z10;
    }

    public void setDpMargin(int i9) {
        this.f1217j.f11668k0 = (int) ((i9 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i9) {
        this.f1217j.f11668k0 = i9;
    }

    public void setType(int i9) {
        this.f1215h = i9;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        super.setVisibility(8);
    }
}
