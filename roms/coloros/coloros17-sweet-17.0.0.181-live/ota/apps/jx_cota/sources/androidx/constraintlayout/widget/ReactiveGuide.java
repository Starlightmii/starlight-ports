package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class ReactiveGuide extends View implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1090c;
    public boolean d;

    public ReactiveGuide(Context context) {
        super(context);
        this.f1088a = -1;
        this.f1089b = false;
        this.f1090c = 0;
        this.d = true;
        super.setVisibility(8);
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_ReactiveGuide);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_valueId) {
                    this.f1088a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1088a);
                } else if (index == R$styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_animateChange) {
                    this.f1089b = typedArrayObtainStyledAttributes.getBoolean(index, this.f1089b);
                } else if (index == R$styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToConstraintSet) {
                    this.f1090c = typedArrayObtainStyledAttributes.getResourceId(index, this.f1090c);
                } else if (index == R$styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToAllConstraintSets) {
                    this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f1088a != -1) {
            ConstraintLayout.getSharedValues().a(this.f1088a, this);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    public int getApplyToConstraintSetId() {
        return this.f1090c;
    }

    public int getAttributeId() {
        return this.f1088a;
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimateChange(boolean z10) {
        this.f1089b = z10;
    }

    public void setApplyToConstraintSetId(int i7) {
        this.f1090c = i7;
    }

    public void setAttributeId(int i7) {
        HashSet<WeakReference> hashSet;
        r sharedValues = ConstraintLayout.getSharedValues();
        int i10 = this.f1088a;
        if (i10 != -1 && (hashSet = (HashSet) sharedValues.f1224a.get(Integer.valueOf(i10))) != null) {
            ArrayList arrayList = new ArrayList();
            for (WeakReference weakReference : hashSet) {
                q qVar = (q) weakReference.get();
                if (qVar == null || qVar == this) {
                    arrayList.add(weakReference);
                }
            }
            hashSet.removeAll(arrayList);
        }
        this.f1088a = i7;
        if (i7 != -1) {
            sharedValues.a(i7, this);
        }
    }

    public void setGuidelineBegin(int i7) {
        c cVar = (c) getLayoutParams();
        cVar.guideBegin = i7;
        setLayoutParams(cVar);
    }

    public void setGuidelineEnd(int i7) {
        c cVar = (c) getLayoutParams();
        cVar.guideEnd = i7;
        setLayoutParams(cVar);
    }

    public void setGuidelinePercent(float f2) {
        c cVar = (c) getLayoutParams();
        cVar.guidePercent = f2;
        setLayoutParams(cVar);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1088a = -1;
        this.f1089b = false;
        this.f1090c = 0;
        this.d = true;
        super.setVisibility(8);
        a(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1088a = -1;
        this.f1089b = false;
        this.f1090c = 0;
        this.d = true;
        super.setVisibility(8);
        a(attributeSet);
    }
}
