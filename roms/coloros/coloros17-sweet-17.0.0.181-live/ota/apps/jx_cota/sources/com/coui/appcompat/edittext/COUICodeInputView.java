package com.coui.appcompat.edittext;

import a8.m;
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
import s4.d;
import s4.e;
import s4.f;
import s4.g;
import s4.h;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class COUICodeInputView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f3221c;
    public final EditText d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f3222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f3223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f3224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3226i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3228l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3229m;

    public static class CodeItemView extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3232c;
        public final TextPaint d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Paint f3233e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f3234f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Paint f3235g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Path f3236h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f3237i;
        public boolean j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f3238k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final f f3239l;

        public CodeItemView(Context context) {
            super(context);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_text_size);
            this.f3230a = j.f(getContext(), R$attr.couiRoundCornerS);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_stroke_width);
            this.f3231b = dimensionPixelSize2;
            this.f3232c = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_security_circle_radius);
            int color = getContext().getColor(R$color.coui_code_input_security_circle_color);
            TextPaint textPaint = new TextPaint();
            this.d = textPaint;
            Paint paint = new Paint();
            this.f3233e = paint;
            Paint paint2 = new Paint();
            this.f3234f = paint2;
            Paint paint3 = new Paint();
            this.f3235g = paint3;
            this.f3236h = new Path();
            this.f3237i = "";
            textPaint.setTextSize(dimensionPixelSize);
            textPaint.setAntiAlias(true);
            textPaint.setColor(j.d(getContext(), R$attr.couiColorPrimaryNeutral));
            paint.setColor(j.d(getContext(), R$attr.couiColorCardBackground));
            paint2.setColor(j.d(getContext(), R$attr.couiColorPrimary));
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(dimensionPixelSize2);
            paint3.setColor(color);
            paint3.setAntiAlias(true);
            f fVar = new f();
            fVar.f8895c = 0.6f;
            fVar.f8897f = 1.0f;
            fVar.f8898g = 1.0f;
            fVar.f8899h = 1.0f;
            fVar.f8903m = this;
            this.f3239l = fVar;
        }

        public final float a(int i7) {
            Paint.FontMetricsInt fontMetricsInt = this.d.getFontMetricsInt();
            return (i7 / 2) - ((fontMetricsInt.descent + fontMetricsInt.ascent) / 2);
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            float fMeasureText;
            float fA;
            int width = getWidth();
            int height = getHeight();
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            Path path = this.f3236h;
            float f2 = this.f3230a;
            b5.b.a(path, rectF, f2);
            this.f3236h = path;
            canvas.drawPath(path, this.f3233e);
            boolean z10 = this.j;
            f fVar = this.f3239l;
            if (z10 || fVar.j) {
                int i7 = this.f3231b >> 1;
                float f10 = i7;
                RectF rectF2 = new RectF(f10, f10, width - i7, height - i7);
                float f11 = fVar.f8899h;
                Paint paint = this.f3234f;
                paint.setAlpha((int) (f11 * 255.0f));
                Path path2 = this.f3236h;
                b5.b.a(path2, rectF2, f2);
                this.f3236h = path2;
                canvas.drawPath(path2, paint);
            }
            if (!TextUtils.isEmpty(this.f3237i) || fVar.f8900i) {
                if (this.f3238k) {
                    canvas.drawCircle(width / 2, height / 2, this.f3232c, this.f3235g);
                    return;
                }
                boolean z11 = fVar.f8900i;
                TextPaint textPaint = this.d;
                if (!z11) {
                    float fMeasureText2 = (width / 2) - (textPaint.measureText(this.f3237i) / 2.0f);
                    float fA2 = a(height);
                    textPaint.setAlpha(255);
                    canvas.drawText(this.f3237i, fMeasureText2, fA2, textPaint);
                    return;
                }
                float f12 = fVar.f8897f;
                String str = this.f3237i;
                textPaint.setAlpha((int) (f12 * 255.0f));
                if (fVar.f8901k) {
                    fMeasureText = (width / 2) - (this.d.measureText(str) / 2.0f);
                    fA = a(height);
                    float f13 = fVar.f8898g;
                    canvas.scale(f13, f13, fMeasureText, fA);
                } else {
                    str = fVar.f8902l;
                    fMeasureText = (width / 2) - (this.d.measureText(str) / 2.0f);
                    fA = a(height);
                }
                canvas.drawText(str, fMeasureText, fA, textPaint);
            }
        }

        public void setEnableSecurity(boolean z10) {
            this.f3238k = z10;
        }

        public void setIsSelected(boolean z10) {
            ValueAnimator valueAnimator;
            if (z10 != this.j) {
                f fVar = this.f3239l;
                boolean z11 = fVar.j;
                if (z11 && (valueAnimator = fVar.f8894b) != null && z11) {
                    valueAnimator.cancel();
                }
                if (z10) {
                    float f2 = fVar.f8899h;
                    if (f2 <= 0.0f || f2 >= 1.0f) {
                        fVar.d = 0.0f;
                    } else {
                        fVar.d = f2;
                    }
                    fVar.f8896e = 1.0f;
                } else {
                    float f10 = fVar.f8899h;
                    if (f10 <= 0.0f || f10 >= 1.0f) {
                        fVar.d = 1.0f;
                    } else {
                        fVar.d = f10;
                    }
                    fVar.f8896e = 0.0f;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fVar.d, fVar.f8896e);
                fVar.f8894b = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(100L);
                fVar.f8894b.setStartDelay(z10 ? 33L : 0L);
                fVar.f8894b.setInterpolator(f.f8892n);
                fVar.f8894b.addUpdateListener(new d(fVar, 1));
                fVar.f8894b.addListener(new e(fVar, 1));
                fVar.f8894b.start();
                fVar.j = true;
                fVar.f8899h = fVar.d;
            }
            this.j = z10;
        }

        public void setNumber(String str) {
            if (!this.f3238k) {
                boolean zIsEmpty = TextUtils.isEmpty(this.f3237i);
                f fVar = this.f3239l;
                if (!zIsEmpty && TextUtils.isEmpty(str)) {
                    fVar.a(this.f3237i, false);
                } else if (TextUtils.isEmpty(this.f3237i) && !TextUtils.isEmpty(str)) {
                    fVar.a(str, true);
                }
            }
            this.f3237i = str;
        }
    }

    public COUICodeInputView(Context context) {
        this(context, null);
    }

    public static void a(COUICodeInputView cOUICodeInputView) {
        int size = cOUICodeInputView.f3221c.size();
        int i7 = 0;
        while (true) {
            int i10 = cOUICodeInputView.f3219a;
            if (i7 >= i10) {
                return;
            }
            String str = size > i7 ? (String) cOUICodeInputView.f3221c.get(i7) : "";
            CodeItemView codeItemView = (CodeItemView) cOUICodeInputView.f3223f.get(i7);
            codeItemView.setNumber(str);
            if (size == i10 && i7 == i10 - 1) {
                codeItemView.setIsSelected(true);
            } else {
                codeItemView.setIsSelected(size == i7);
            }
            codeItemView.invalidate();
            i7++;
        }
    }

    private void setCodeItemWidth(int i7) {
        double dMin = Math.min(getResources().getConfiguration().screenWidthDp, 360.0d) / 360.0d;
        int i10 = (int) (((double) this.f3228l) * dMin);
        int i11 = (int) (((double) this.f3229m) * dMin);
        ArrayList arrayList = this.f3223f;
        this.f3225h = Math.min(Math.max(Math.round(((i7 - (arrayList.size() * i10)) - (this.f3227k * 2)) / ((arrayList.size() * 2) - 2)), this.j), this.f3226i);
        for (int i12 = 0; i12 < this.f3222e.getChildCount(); i12++) {
            View childAt = this.f3222e.getChildAt(i12);
            if (childAt != null && (childAt instanceof CodeItemView)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = i10;
                layoutParams.height = i11;
                if (i12 == 0) {
                    layoutParams.setMarginStart(0);
                } else {
                    layoutParams.setMarginStart(this.f3225h);
                }
                if (i12 == this.f3219a - 1) {
                    layoutParams.setMarginEnd(0);
                } else {
                    layoutParams.setMarginEnd(this.f3225h);
                }
                childAt.setLayoutParams(layoutParams);
            }
        }
        LinearLayout linearLayout = this.f3222e;
        m mVar = this.f3224g;
        mVar.f159b = linearLayout;
        post(mVar);
    }

    public String getPhoneCode() {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.f3221c;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            sb.append((String) obj);
        }
        return sb.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.f3224g;
        if (mVar != null) {
            removeCallbacks(mVar);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        if (i7 != i11) {
            setCodeItemWidth(i7);
        }
    }

    public void setOnInputListener(h hVar) {
    }

    public COUICodeInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICodeInputView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3220b = false;
        this.f3221c = new ArrayList();
        this.f3223f = new ArrayList();
        this.f3224g = new m();
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICodeInputView, i7, 0);
        this.f3219a = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICodeInputView_couiCodeInputCount, 6);
        this.f3220b = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICodeInputView_couiEnableSecurityInput, false);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.coui_phone_code_layout, this);
        this.f3228l = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_width);
        this.f3225h = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_margin_horizontal);
        this.f3229m = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_height);
        this.f3226i = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_max_margin_horizontal);
        this.j = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_min_margin_horizontal);
        this.f3227k = getResources().getDimensionPixelSize(R$dimen.coui_code_input_layout_margin_start);
        this.f3222e = (LinearLayout) viewInflate.findViewById(R$id.code_container_layout);
        int i10 = 0;
        while (true) {
            int i11 = this.f3219a;
            ArrayList arrayList = this.f3223f;
            if (i10 < i11) {
                CodeItemView codeItemView = new CodeItemView(getContext());
                codeItemView.setEnableSecurity(this.f3220b);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f3228l, -1);
                layoutParams.setMarginStart(this.f3225h);
                layoutParams.setMarginEnd(this.f3225h);
                this.f3222e.addView(codeItemView, layoutParams);
                arrayList.add(codeItemView);
                i10++;
            } else {
                ((CodeItemView) arrayList.get(0)).setIsSelected(true);
                EditText editText = (EditText) viewInflate.findViewById(R$id.code_container_edittext);
                this.d = editText;
                editText.requestFocus();
                this.d.addTextChangedListener(new com.google.android.material.textfield.a(5, this));
                this.d.setOnKeyListener(new g(this));
                this.d.setOnFocusChangeListener(new a(this));
                return;
            }
        }
    }
}
