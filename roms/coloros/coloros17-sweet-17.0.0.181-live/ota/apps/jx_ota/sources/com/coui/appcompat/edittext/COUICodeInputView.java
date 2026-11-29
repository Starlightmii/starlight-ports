package com.coui.appcompat.edittext;

import a2.f;
import a2.g;
import a2.h;
import a2.i;
import a2.j;
import a2.k;
import a8.e;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.support.appcompat.R$attr;
import com.support.input.R$color;
import com.support.input.R$dimen;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import u4.d;

/* JADX INFO: loaded from: classes.dex */
public class COUICodeInputView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3527b;
    public ArrayList c;
    public final EditText d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f3528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f3529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f3530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3533j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3534p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3535r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3536s;

    public static class CodeItemView extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3538b;
        public final int c;
        public final TextPaint d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Paint f3539e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f3540f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Paint f3541g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Path f3542h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f3543i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f3544j;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f3545p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final g f3546r;

        public CodeItemView(Context context) {
            super(context);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_text_size);
            this.f3537a = e.x(R$attr.couiRoundCornerS, getContext());
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_stroke_width);
            this.f3538b = dimensionPixelSize2;
            this.c = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_security_circle_radius);
            int color = getContext().getColor(R$color.coui_code_input_security_circle_color);
            TextPaint textPaint = new TextPaint();
            this.d = textPaint;
            Paint paint = new Paint();
            this.f3539e = paint;
            Paint paint2 = new Paint();
            this.f3540f = paint2;
            Paint paint3 = new Paint();
            this.f3541g = paint3;
            this.f3542h = new Path();
            this.f3543i = "";
            textPaint.setTextSize(dimensionPixelSize);
            textPaint.setAntiAlias(true);
            textPaint.setColor(e.v(R$attr.couiColorPrimaryNeutral, getContext()));
            paint.setColor(e.v(R$attr.couiColorCardBackground, getContext()));
            paint2.setColor(e.v(R$attr.couiColorPrimary, getContext()));
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(dimensionPixelSize2);
            paint3.setColor(color);
            paint3.setAntiAlias(true);
            g gVar = new g();
            gVar.c = 0.6f;
            gVar.f63f = 1.0f;
            gVar.f64g = 1.0f;
            gVar.f65h = 1.0f;
            gVar.f70m = this;
            this.f3546r = gVar;
        }

        public final float a(int i9) {
            Paint.FontMetricsInt fontMetricsInt = this.d.getFontMetricsInt();
            return (i9 / 2) - ((fontMetricsInt.descent + fontMetricsInt.ascent) / 2);
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            float fMeasureText;
            float fA;
            int width = getWidth();
            int height = getHeight();
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            Path path = this.f3542h;
            float f3 = this.f3537a;
            d.H(path, rectF, f3);
            this.f3542h = path;
            canvas.drawPath(path, this.f3539e);
            boolean z10 = this.f3544j;
            g gVar = this.f3546r;
            if (z10 || gVar.f67j) {
                int i9 = this.f3538b >> 1;
                float f10 = i9;
                RectF rectF2 = new RectF(f10, f10, width - i9, height - i9);
                float f11 = gVar.f65h;
                Paint paint = this.f3540f;
                paint.setAlpha((int) (f11 * 255.0f));
                Path path2 = this.f3542h;
                d.H(path2, rectF2, f3);
                this.f3542h = path2;
                canvas.drawPath(path2, paint);
            }
            if (!TextUtils.isEmpty(this.f3543i) || gVar.f66i) {
                if (this.f3545p) {
                    canvas.drawCircle(width / 2, height / 2, this.c, this.f3541g);
                    return;
                }
                boolean z11 = gVar.f66i;
                TextPaint textPaint = this.d;
                if (!z11) {
                    float fMeasureText2 = (width / 2) - (textPaint.measureText(this.f3543i) / 2.0f);
                    float fA2 = a(height);
                    textPaint.setAlpha(255);
                    canvas.drawText(this.f3543i, fMeasureText2, fA2, textPaint);
                    return;
                }
                float f12 = gVar.f63f;
                String str = this.f3543i;
                textPaint.setAlpha((int) (f12 * 255.0f));
                if (gVar.f68k) {
                    fMeasureText = (width / 2) - (this.d.measureText(str) / 2.0f);
                    fA = a(height);
                    float f13 = gVar.f64g;
                    canvas.scale(f13, f13, fMeasureText, fA);
                } else {
                    str = gVar.f69l;
                    fMeasureText = (width / 2) - (this.d.measureText(str) / 2.0f);
                    fA = a(height);
                }
                canvas.drawText(str, fMeasureText, fA, textPaint);
            }
        }

        public void setEnableSecurity(boolean z10) {
            this.f3545p = z10;
        }

        public void setIsSelected(boolean z10) {
            ValueAnimator valueAnimator;
            if (z10 != this.f3544j) {
                g gVar = this.f3546r;
                boolean z11 = gVar.f67j;
                if (z11 && (valueAnimator = gVar.f61b) != null && z11) {
                    valueAnimator.cancel();
                }
                if (z10) {
                    float f3 = gVar.f65h;
                    if (f3 <= 0.0f || f3 >= 1.0f) {
                        gVar.d = 0.0f;
                    } else {
                        gVar.d = f3;
                    }
                    gVar.f62e = 1.0f;
                } else {
                    float f10 = gVar.f65h;
                    if (f10 <= 0.0f || f10 >= 1.0f) {
                        gVar.d = 1.0f;
                    } else {
                        gVar.d = f10;
                    }
                    gVar.f62e = 0.0f;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(gVar.d, gVar.f62e);
                gVar.f61b = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(100L);
                gVar.f61b.setStartDelay(z10 ? 33L : 0L);
                gVar.f61b.setInterpolator(g.f59n);
                gVar.f61b.addUpdateListener(new a2.e(gVar, 1));
                gVar.f61b.addListener(new f(gVar, 1));
                gVar.f61b.start();
                gVar.f67j = true;
                gVar.f65h = gVar.d;
            }
            this.f3544j = z10;
        }

        public void setNumber(String str) {
            if (!this.f3545p) {
                boolean zIsEmpty = TextUtils.isEmpty(this.f3543i);
                g gVar = this.f3546r;
                if (!zIsEmpty && TextUtils.isEmpty(str)) {
                    gVar.a(this.f3543i, false);
                } else if (TextUtils.isEmpty(this.f3543i) && !TextUtils.isEmpty(str)) {
                    gVar.a(str, true);
                }
            }
            this.f3543i = str;
        }
    }

    public COUICodeInputView(Context context) {
        this(context, null);
    }

    public static void a(COUICodeInputView cOUICodeInputView) {
        int size = cOUICodeInputView.c.size();
        int i9 = 0;
        while (true) {
            int i10 = cOUICodeInputView.f3526a;
            if (i9 >= i10) {
                return;
            }
            String str = size > i9 ? (String) cOUICodeInputView.c.get(i9) : "";
            CodeItemView codeItemView = (CodeItemView) cOUICodeInputView.f3529f.get(i9);
            codeItemView.setNumber(str);
            if (size == i10 && i9 == i10 - 1) {
                codeItemView.setIsSelected(true);
            } else {
                codeItemView.setIsSelected(size == i9);
            }
            codeItemView.invalidate();
            i9++;
        }
    }

    private void setCodeItemWidth(int i9) {
        double dMin = Math.min(getResources().getConfiguration().screenWidthDp, 360.0d) / 360.0d;
        int i10 = (int) (((double) this.f3535r) * dMin);
        int i11 = (int) (((double) this.f3536s) * dMin);
        ArrayList arrayList = this.f3529f;
        this.f3531h = Math.min(Math.max(Math.round(((i9 - (arrayList.size() * i10)) - (this.f3534p * 2)) / ((arrayList.size() * 2) - 2)), this.f3533j), this.f3532i);
        for (int i12 = 0; i12 < this.f3528e.getChildCount(); i12++) {
            View childAt = this.f3528e.getChildAt(i12);
            if (childAt != null && (childAt instanceof CodeItemView)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = i10;
                layoutParams.height = i11;
                if (i12 == 0) {
                    layoutParams.setMarginStart(0);
                } else {
                    layoutParams.setMarginStart(this.f3531h);
                }
                if (i12 == this.f3526a - 1) {
                    layoutParams.setMarginEnd(0);
                } else {
                    layoutParams.setMarginEnd(this.f3531h);
                }
                childAt.setLayoutParams(layoutParams);
            }
        }
        LinearLayout linearLayout = this.f3528e;
        k kVar = this.f3530g;
        kVar.f76b = linearLayout;
        post(kVar);
    }

    public String getPhoneCode() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
        }
        return sb2.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.f3530g;
        if (kVar != null) {
            removeCallbacks(kVar);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        if (i9 != i11) {
            setCodeItemWidth(i9);
        }
    }

    public void setOnInputListener(j jVar) {
    }

    public COUICodeInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICodeInputView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f3527b = false;
        this.c = new ArrayList();
        this.f3529f = new ArrayList();
        this.f3530g = new k(0);
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICodeInputView, i9, 0);
        this.f3526a = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICodeInputView_couiCodeInputCount, 6);
        this.f3527b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICodeInputView_couiEnableSecurityInput, false);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.coui_phone_code_layout, this);
        this.f3535r = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_width);
        this.f3531h = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_margin_horizontal);
        this.f3536s = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_height);
        this.f3532i = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_max_margin_horizontal);
        this.f3533j = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_min_margin_horizontal);
        this.f3534p = getResources().getDimensionPixelSize(R$dimen.coui_code_input_layout_margin_start);
        this.f3528e = (LinearLayout) viewInflate.findViewById(R$id.code_container_layout);
        int i10 = 0;
        while (true) {
            int i11 = this.f3526a;
            ArrayList arrayList = this.f3529f;
            if (i10 < i11) {
                CodeItemView codeItemView = new CodeItemView(getContext());
                codeItemView.setEnableSecurity(this.f3527b);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f3535r, -1);
                layoutParams.setMarginStart(this.f3531h);
                layoutParams.setMarginEnd(this.f3531h);
                this.f3528e.addView(codeItemView, layoutParams);
                arrayList.add(codeItemView);
                i10++;
            } else {
                ((CodeItemView) arrayList.get(0)).setIsSelected(true);
                EditText editText = (EditText) viewInflate.findViewById(R$id.code_container_edittext);
                this.d = editText;
                editText.requestFocus();
                this.d.addTextChangedListener(new h(this, 0));
                this.d.setOnKeyListener(new i(this, 0));
                this.d.setOnFocusChangeListener(new a(this));
                return;
            }
        }
    }
}
