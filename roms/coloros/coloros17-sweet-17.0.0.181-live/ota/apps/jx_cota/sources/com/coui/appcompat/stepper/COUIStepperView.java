package com.coui.appcompat.stepper;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import b4.s;
import com.coui.appcompat.stepper.COUIStepperView;
import com.support.appcompat.R$attr;
import com.support.stepper.R$dimen;
import com.support.stepper.R$id;
import com.support.stepper.R$layout;
import com.support.stepper.R$style;
import com.support.stepper.R$styleable;
import java.util.Observable;
import java.util.Observer;
import l5.a;
import l5.d;
import o5.c;
import okhttp3.internal.http.StatusLine;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class COUIStepperView extends ConstraintLayout implements Observer {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f3951h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f3953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f3954c;
    public final TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f0.c f3956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f0.c f3957g;

    public COUIStepperView(Context context) {
        this(context, null);
    }

    private int getNumForMaxWidth() {
        int i7 = 1;
        float f2 = 0.0f;
        for (int i10 = 0; i10 < 10; i10++) {
            float fMeasureText = this.d.getPaint().measureText(String.valueOf(i10));
            if (fMeasureText > f2) {
                i7 = i10;
                f2 = fMeasureText;
            }
        }
        return i7;
    }

    public final void f(ImageView imageView, f0.c cVar) {
        float dimension = getContext().getResources().getDimension(R$dimen.stepper_button_size);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        RectF rectF = new RectF(0.0f, 0.0f, dimension, dimension);
        shapeDrawable.getPaint().setColor(j.d(getContext(), R$attr.couiColorPressBackground));
        int i7 = (int) dimension;
        shapeDrawable.setBounds(0, 0, i7, i7);
        a aVar = new a(getContext(), 0);
        float f2 = dimension / 2.0f;
        aVar.f6965q = rectF;
        aVar.f6961m = f2;
        aVar.f6962n = f2;
        d dVar = new d(getContext());
        dVar.f6981e = rectF;
        dVar.f6983g = f2;
        dVar.f6984h = f2;
        l5.c cVar2 = new l5.c(new Drawable[]{shapeDrawable, aVar, dVar});
        cVar2.c(imageView);
        imageView.setBackground(cVar2);
        cVar.f5641f = new s(1, cVar2);
    }

    public int getCurStep() {
        return this.f3952a.f7584a;
    }

    public int getMaximum() {
        return this.f3952a.f7585b;
    }

    public int getMinimum() {
        return this.f3952a.f7586c;
    }

    public int getUnit() {
        return this.f3955e;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int numForMaxWidth = getNumForMaxWidth();
        String[] strArrSplit = String.valueOf(getMaximum()).split("");
        StringBuilder sb = new StringBuilder();
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb.append(numForMaxWidth);
        }
        this.d.setWidth(Math.round(this.d.getPaint().measureText(sb.toString())));
        super.onMeasure(i7, i10);
    }

    public void setCurStep(int i7) {
        this.f3952a.a(i7);
    }

    public void setMaximum(int i7) {
        c cVar = this.f3952a;
        if (i7 < cVar.f7586c) {
            throw new IllegalArgumentException("maximum cannot be smaller than mMini");
        }
        if (i7 > 9999) {
            throw new IllegalArgumentException("maximum cannot be bigger than '9999'");
        }
        cVar.f7585b = i7;
        if (cVar.f7584a > i7) {
            cVar.a(i7);
        }
    }

    public void setMinimum(int i7) {
        c cVar = this.f3952a;
        if (i7 > cVar.f7585b) {
            throw new IllegalArgumentException("minimum cannot be bigger than mMini");
        }
        if (i7 < -999) {
            throw new IllegalArgumentException("minimum cannot be smaller than '-999'");
        }
        cVar.f7586c = i7;
        if (cVar.f7584a < i7) {
            cVar.a(i7);
        }
    }

    public void setOnStepChangeListener(o5.d dVar) {
    }

    public void setUnit(int i7) {
        this.f3955e = i7;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        int i7 = ((c) observable).f7584a;
        ((Integer) obj).intValue();
        boolean z10 = false;
        this.f3953b.setEnabled(i7 < getMaximum() && isEnabled());
        ImageView imageView = this.f3954c;
        if (i7 > getMinimum() && isEnabled()) {
            z10 = true;
        }
        imageView.setEnabled(z10);
        this.d.setText(String.valueOf(i7));
    }

    public COUIStepperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.stepper.R$attr.couiStepperViewStyle);
    }

    public COUIStepperView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        final int i10 = 0;
        Runnable runnable = new Runnable(this) { // from class: o5.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUIStepperView f7582b;

            {
                this.f7582b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                COUIStepperView cOUIStepperView = this.f7582b;
                switch (i10) {
                    case 0:
                        int i11 = COUIStepperView.f3951h;
                        cOUIStepperView.performHapticFeedback(StatusLine.HTTP_PERM_REDIRECT, 0);
                        c cVar = cOUIStepperView.f3952a;
                        cVar.a(cOUIStepperView.getUnit() + cVar.f7584a);
                        break;
                    default:
                        int i12 = COUIStepperView.f3951h;
                        cOUIStepperView.performHapticFeedback(StatusLine.HTTP_PERM_REDIRECT, 0);
                        c cVar2 = cOUIStepperView.f3952a;
                        cVar2.a(cVar2.f7584a - cOUIStepperView.getUnit());
                        break;
                }
            }
        };
        final int i11 = 1;
        Runnable runnable2 = new Runnable(this) { // from class: o5.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUIStepperView f7582b;

            {
                this.f7582b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                COUIStepperView cOUIStepperView = this.f7582b;
                switch (i11) {
                    case 0:
                        int i12 = COUIStepperView.f3951h;
                        cOUIStepperView.performHapticFeedback(StatusLine.HTTP_PERM_REDIRECT, 0);
                        c cVar = cOUIStepperView.f3952a;
                        cVar.a(cOUIStepperView.getUnit() + cVar.f7584a);
                        break;
                    default:
                        int i13 = COUIStepperView.f3951h;
                        cOUIStepperView.performHapticFeedback(StatusLine.HTTP_PERM_REDIRECT, 0);
                        c cVar2 = cOUIStepperView.f3952a;
                        cVar2.a(cVar2.f7584a - cOUIStepperView.getUnit());
                        break;
                }
            }
        };
        int i12 = R$style.COUIStepperViewDefStyle;
        LayoutInflater.from(getContext()).inflate(R$layout.coui_stepper_view, this);
        this.f3953b = (ImageView) findViewById(R$id.plus);
        this.f3954c = (ImageView) findViewById(R$id.minus);
        this.d = (TextView) findViewById(R$id.indicator);
        this.f3956f = new f0.c(this.f3953b, runnable);
        this.f3957g = new f0.c(this.f3954c, runnable2);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIStepperView, i7, i12);
        int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiMaximum, 9999);
        int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiMinimum, -999);
        int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiDefStep, 0);
        this.f3955e = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiUnit, 1);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIStepperView_couiStepperTextStyle, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIStepperView_couiStepperPlusImage, 0);
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIStepperView_couiStepperMinusImage, 0);
            if (resourceId != 0) {
                this.d.setTextAppearance(resourceId);
            }
            if (resourceId2 != 0) {
                this.f3953b.setImageDrawable(y.a.b(getContext(), resourceId2));
            }
            if (resourceId3 != 0) {
                this.f3954c.setImageDrawable(y.a.b(getContext(), resourceId3));
            }
            f(this.f3954c, this.f3957g);
            f(this.f3953b, this.f3956f);
        } catch (Resources.NotFoundException e10) {
            Log.e("COUIStepperView", e10.getMessage());
        }
        typedArrayObtainStyledAttributes.recycle();
        c cVar = new c();
        cVar.f7585b = 9999;
        cVar.f7586c = -999;
        this.f3952a = cVar;
        cVar.addObserver(this);
        setMaximum(i13);
        setMinimum(i14);
        setCurStep(i15);
    }
}
