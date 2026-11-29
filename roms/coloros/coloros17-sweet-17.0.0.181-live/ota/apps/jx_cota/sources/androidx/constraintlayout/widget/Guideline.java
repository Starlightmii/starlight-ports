package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1084a;

    public Guideline(Context context) {
        super(context);
        this.f1084a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z10) {
        this.f1084a = z10;
    }

    public void setGuidelineBegin(int i7) {
        c cVar = (c) getLayoutParams();
        if (this.f1084a && cVar.guideBegin == i7) {
            return;
        }
        cVar.guideBegin = i7;
        setLayoutParams(cVar);
    }

    public void setGuidelineEnd(int i7) {
        c cVar = (c) getLayoutParams();
        if (this.f1084a && cVar.guideEnd == i7) {
            return;
        }
        cVar.guideEnd = i7;
        setLayoutParams(cVar);
    }

    public void setGuidelinePercent(float f2) {
        c cVar = (c) getLayoutParams();
        if (this.f1084a && cVar.guidePercent == f2) {
            return;
        }
        cVar.guidePercent = f2;
        setLayoutParams(cVar);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1084a = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1084a = true;
        super.setVisibility(8);
    }
}
