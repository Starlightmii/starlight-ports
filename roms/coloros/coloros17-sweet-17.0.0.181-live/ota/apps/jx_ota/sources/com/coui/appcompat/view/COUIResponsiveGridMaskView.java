package com.coui.appcompat.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.c4;
import androidx.view.e;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.responsiveui.R$color;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class COUIResponsiveGridMaskView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f4812b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MarginType f4813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f4814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f4815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f4816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f4817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ResponsiveUIModel f4818j;

    public COUIResponsiveGridMaskView(Context context) {
        super(context);
        this.f4811a = 0;
        this.c = 0;
        this.d = 0;
        this.f4813e = MarginType.MARGIN_SMALL;
        this.f4814f = new Rect();
        this.f4815g = new Rect();
        this.f4816h = new Paint();
        this.f4817i = new Paint();
        a(context);
    }

    public final void a(Context context) {
        this.f4818j = new ResponsiveUIModel(context, 0, 0);
        b();
        this.f4816h.setColor(context.getColor(R$color.responsive_ui_column_hint_margin));
        this.f4817i.setColor(context.getColor(R$color.responsive_ui_column_hint_column));
    }

    public final void b() {
        this.f4818j.chooseMargin(this.f4813e);
        this.f4811a = this.f4818j.columnCount();
        this.f4812b = this.f4818j.columnWidth();
        this.c = this.f4818j.gutter();
        this.d = this.f4818j.margin();
        int i9 = 0;
        for (int i10 : this.f4812b) {
            Log.d("COUIResponsiveGridMaskView", "requestLatestGridParams: " + i10);
            i9 += i10;
        }
        StringBuilder sb2 = new StringBuilder("requestLatestGridParams: \ngetMeasureWidth() = ");
        sb2.append(getMeasuredWidth());
        sb2.append("\nmMargin = ");
        sb2.append(this.d);
        sb2.append("\nmGutter = ");
        sb2.append(this.c);
        sb2.append("\nmColumnWidth = ");
        sb2.append(Arrays.toString(this.f4812b));
        sb2.append("\nmColumnCount = ");
        e.A(sb2, this.f4811a, "\nsum(columnWidth) = ", i9, "\ntotal = (mMargin * 2) + (mColumnWidth * mColumnCount) + (mGutter * (mColumnCount - 1)) = ");
        sb2.append(((this.f4811a - 1) * this.c) + (this.d * 2) + i9);
        Log.d("COUIResponsiveGridMaskView", sb2.toString());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean zA = c4.a(this);
        Paint paint = this.f4817i;
        Rect rect = this.f4815g;
        Paint paint2 = this.f4816h;
        Rect rect2 = this.f4814f;
        if (zA) {
            int measuredWidth = getMeasuredWidth();
            Log.d("COUIResponsiveGridMaskView", "onDraw: total" + getMeasuredWidth());
            rect2.set(measuredWidth, 0, measuredWidth - ((int) (((float) this.d) + 0.0f)), getHeight());
            canvas.drawRect(rect2, paint2);
            Log.d("COUIResponsiveGridMaskView", "onDraw: right margin:0.0 - " + (this.d + 0.0f));
            float f3 = ((float) this.d) + 0.0f;
            int i9 = 0;
            while (i9 < this.f4811a) {
                rect.set(measuredWidth - ((int) f3), 0, measuredWidth - ((int) (this.f4812b[i9] + f3)), getHeight());
                canvas.drawRect(rect, paint);
                Log.d("COUIResponsiveGridMaskView", "onDraw: column:" + f3 + " - " + (this.f4812b[i9] + f3));
                if (i9 != this.f4811a - 1) {
                    Log.d("COUIResponsiveGridMaskView", "onDraw: gap:" + (this.f4812b[i9] + f3) + " - " + (this.f4812b[i9] + f3 + this.c));
                }
                f3 += this.f4812b[i9] + (i9 == this.f4811a + (-1) ? 0 : this.c);
                i9++;
            }
            rect2.set(measuredWidth - ((int) f3), 0, measuredWidth - ((int) (this.d + f3)), getHeight());
            canvas.drawRect(rect2, paint2);
            Log.d("COUIResponsiveGridMaskView", "onDraw: left margin:" + f3 + " - " + (this.d + f3));
            return;
        }
        Log.d("COUIResponsiveGridMaskView", "onDraw: total width: " + getMeasuredWidth());
        rect2.set(0, 0, (int) (((float) this.d) + 0.0f), getHeight());
        canvas.drawRect(rect2, paint2);
        Log.d("COUIResponsiveGridMaskView", "onDraw: left margin: 0.0 - " + (this.d + 0.0f) + " width: " + this.d);
        float f10 = ((float) this.d) + 0.0f;
        int i10 = 0;
        while (i10 < this.f4811a) {
            rect.set((int) f10, 0, (int) (this.f4812b[i10] + f10), getHeight());
            canvas.drawRect(rect, paint);
            Log.d("COUIResponsiveGridMaskView", "onDraw: column " + i10 + " :" + f10 + " - " + (this.f4812b[i10] + f10) + " width: " + this.f4812b[i10]);
            if (i10 != this.f4811a - 1) {
                StringBuilder sbR = e.r(i10, "onDraw: gap ", " :");
                sbR.append(this.f4812b[i10] + f10);
                sbR.append(" - ");
                sbR.append(this.f4812b[i10] + f10 + this.c);
                sbR.append(" width: ");
                sbR.append(this.c);
                Log.d("COUIResponsiveGridMaskView", sbR.toString());
            }
            f10 += this.f4812b[i10] + (i10 == this.f4811a + (-1) ? 0 : this.c);
            i10++;
        }
        rect2.set((int) f10, 0, (int) (this.d + f10), getHeight());
        canvas.drawRect(rect2, paint2);
        Log.d("COUIResponsiveGridMaskView", "onDraw: right margin:" + f10 + " - " + (this.d + f10) + " width:" + this.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        this.f4818j.rebuild(getMeasuredWidth(), getMeasuredHeight());
        b();
    }

    public void setMarginType(MarginType marginType) {
        this.f4813e = marginType;
    }

    public COUIResponsiveGridMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4811a = 0;
        this.c = 0;
        this.d = 0;
        this.f4813e = MarginType.MARGIN_SMALL;
        this.f4814f = new Rect();
        this.f4815g = new Rect();
        this.f4816h = new Paint();
        this.f4817i = new Paint();
        a(context);
    }

    public COUIResponsiveGridMaskView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f4811a = 0;
        this.c = 0;
        this.d = 0;
        this.f4813e = MarginType.MARGIN_SMALL;
        this.f4814f = new Rect();
        this.f4815g = new Rect();
        this.f4816h = new Paint();
        this.f4817i = new Paint();
        a(context);
    }
}
