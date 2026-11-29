package com.coui.appcompat.view;

import a0.c;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.responsiveui.R$color;
import java.util.Arrays;
import okio.a;

/* JADX INFO: loaded from: classes.dex */
public class COUIResponsiveGridMaskView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f4078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4079c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MarginType f4080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f4081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f4082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f4083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f4084i;
    public ResponsiveUIModel j;

    public COUIResponsiveGridMaskView(Context context) {
        super(context);
        this.f4077a = 0;
        this.f4079c = 0;
        this.d = 0;
        this.f4080e = MarginType.MARGIN_SMALL;
        this.f4081f = new Rect();
        this.f4082g = new Rect();
        this.f4083h = new Paint();
        this.f4084i = new Paint();
        a(context);
    }

    public final void a(Context context) {
        this.j = new ResponsiveUIModel(context, 0, 0);
        b();
        this.f4083h.setColor(context.getColor(R$color.responsive_ui_column_hint_margin));
        this.f4084i.setColor(context.getColor(R$color.responsive_ui_column_hint_column));
    }

    public final void b() {
        this.j.chooseMargin(this.f4080e);
        this.f4077a = this.j.columnCount();
        this.f4078b = this.j.columnWidth();
        this.f4079c = this.j.gutter();
        this.d = this.j.margin();
        int i7 = 0;
        for (int i10 : this.f4078b) {
            Log.d("COUIResponsiveGridMaskView", "requestLatestGridParams: " + i10);
            i7 += i10;
        }
        StringBuilder sb = new StringBuilder("requestLatestGridParams: \ngetMeasureWidth() = ");
        sb.append(getMeasuredWidth());
        sb.append("\nmMargin = ");
        sb.append(this.d);
        sb.append("\nmGutter = ");
        sb.append(this.f4079c);
        sb.append("\nmColumnWidth = ");
        sb.append(Arrays.toString(this.f4078b));
        sb.append("\nmColumnCount = ");
        a.t(sb, this.f4077a, "\nsum(columnWidth) = ", i7, "\ntotal = (mMargin * 2) + (mColumnWidth * mColumnCount) + (mGutter * (mColumnCount - 1)) = ");
        sb.append(((this.f4077a - 1) * this.f4079c) + (this.d * 2) + i7);
        Log.d("COUIResponsiveGridMaskView", sb.toString());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int layoutDirection = getLayoutDirection();
        Paint paint = this.f4084i;
        Rect rect = this.f4082g;
        Paint paint2 = this.f4083h;
        Rect rect2 = this.f4081f;
        if (layoutDirection == 1) {
            int measuredWidth = getMeasuredWidth();
            Log.d("COUIResponsiveGridMaskView", "onDraw: total" + getMeasuredWidth());
            rect2.set(measuredWidth, 0, measuredWidth - ((int) (((float) this.d) + 0.0f)), getHeight());
            canvas.drawRect(rect2, paint2);
            Log.d("COUIResponsiveGridMaskView", "onDraw: right margin:0.0 - " + (this.d + 0.0f));
            float f2 = ((float) this.d) + 0.0f;
            int i7 = 0;
            while (i7 < this.f4077a) {
                rect.set(measuredWidth - ((int) f2), 0, measuredWidth - ((int) (this.f4078b[i7] + f2)), getHeight());
                canvas.drawRect(rect, paint);
                Log.d("COUIResponsiveGridMaskView", "onDraw: column:" + f2 + " - " + (this.f4078b[i7] + f2));
                if (i7 != this.f4077a - 1) {
                    Log.d("COUIResponsiveGridMaskView", "onDraw: gap:" + (this.f4078b[i7] + f2) + " - " + (this.f4078b[i7] + f2 + this.f4079c));
                }
                f2 += this.f4078b[i7] + (i7 == this.f4077a - 1 ? 0 : this.f4079c);
                i7++;
            }
            rect2.set(measuredWidth - ((int) f2), 0, measuredWidth - ((int) (this.d + f2)), getHeight());
            canvas.drawRect(rect2, paint2);
            Log.d("COUIResponsiveGridMaskView", "onDraw: left margin:" + f2 + " - " + (this.d + f2));
            return;
        }
        Log.d("COUIResponsiveGridMaskView", "onDraw: total width: " + getMeasuredWidth());
        rect2.set(0, 0, (int) (((float) this.d) + 0.0f), getHeight());
        canvas.drawRect(rect2, paint2);
        StringBuilder sb = new StringBuilder("onDraw: left margin: 0.0 - ");
        sb.append(this.d + 0.0f);
        sb.append(" width: ");
        c.y(sb, this.d, "COUIResponsiveGridMaskView");
        float f10 = this.d + 0.0f;
        int i10 = 0;
        while (i10 < this.f4077a) {
            rect.set((int) f10, 0, (int) (this.f4078b[i10] + f10), getHeight());
            canvas.drawRect(rect, paint);
            StringBuilder sb2 = new StringBuilder("onDraw: column ");
            sb2.append(i10);
            sb2.append(" :");
            sb2.append(f10);
            sb2.append(" - ");
            sb2.append(this.f4078b[i10] + f10);
            sb2.append(" width: ");
            c.y(sb2, this.f4078b[i10], "COUIResponsiveGridMaskView");
            if (i10 != this.f4077a - 1) {
                StringBuilder sbS = c.s("onDraw: gap ", i10, " :");
                sbS.append(this.f4078b[i10] + f10);
                sbS.append(" - ");
                sbS.append(this.f4078b[i10] + f10 + this.f4079c);
                sbS.append(" width: ");
                c.y(sbS, this.f4079c, "COUIResponsiveGridMaskView");
            }
            f10 += this.f4078b[i10] + (i10 == this.f4077a - 1 ? 0 : this.f4079c);
            i10++;
        }
        rect2.set((int) f10, 0, (int) (this.d + f10), getHeight());
        canvas.drawRect(rect2, paint2);
        StringBuilder sb3 = new StringBuilder("onDraw: right margin:");
        sb3.append(f10);
        sb3.append(" - ");
        sb3.append(this.d + f10);
        sb3.append(" width:");
        c.y(sb3, this.d, "COUIResponsiveGridMaskView");
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        this.j.rebuild(getMeasuredWidth(), getMeasuredHeight());
        b();
    }

    public void setMarginType(MarginType marginType) {
        this.f4080e = marginType;
    }

    public COUIResponsiveGridMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4077a = 0;
        this.f4079c = 0;
        this.d = 0;
        this.f4080e = MarginType.MARGIN_SMALL;
        this.f4081f = new Rect();
        this.f4082g = new Rect();
        this.f4083h = new Paint();
        this.f4084i = new Paint();
        a(context);
    }

    public COUIResponsiveGridMaskView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f4077a = 0;
        this.f4079c = 0;
        this.d = 0;
        this.f4080e = MarginType.MARGIN_SMALL;
        this.f4081f = new Rect();
        this.f4082g = new Rect();
        this.f4083h = new Paint();
        this.f4084i = new Paint();
        a(context);
    }
}
