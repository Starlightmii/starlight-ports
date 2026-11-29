package com.coui.appcompat.stepper;

import a8.e;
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
import com.coui.appcompat.preference.COUIStepperPreference;
import com.coui.appcompat.stepper.COUIStepperView;
import com.oplus.ota.enterprise.download.b;
import com.support.appcompat.R$attr;
import com.support.stepper.R$dimen;
import com.support.stepper.R$id;
import com.support.stepper.R$layout;
import com.support.stepper.R$style;
import com.support.stepper.R$styleable;
import java.util.Observable;
import java.util.Observer;
import s2.a;
import u2.c;
import u2.d;

/* JADX INFO: loaded from: classes.dex */
public class COUIStepperView extends ConstraintLayout implements Observer {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f4743i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f4745b;
    public final ImageView c;
    public final TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f4746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f4748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f4749h;

    public COUIStepperView(Context context) {
        this(context, null);
    }

    private int getNumForMaxWidth() {
        int i9 = 1;
        float f3 = 0.0f;
        for (int i10 = 0; i10 < 10; i10++) {
            float fMeasureText = this.d.getPaint().measureText(String.valueOf(i10));
            if (fMeasureText > f3) {
                i9 = i10;
                f3 = fMeasureText;
            }
        }
        return i9;
    }

    public final void e(ImageView imageView, b bVar) {
        float dimension = getContext().getResources().getDimension(R$dimen.stepper_button_size);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        RectF rectF = new RectF(0.0f, 0.0f, dimension, dimension);
        shapeDrawable.getPaint().setColor(e.v(R$attr.couiColorContainer8, getContext()));
        int i9 = (int) dimension;
        shapeDrawable.setBounds(0, 0, i9, i9);
        a aVar = new a(getContext(), 0);
        float f3 = dimension / 2.0f;
        aVar.f12934w = rectF;
        aVar.f12930s = f3;
        aVar.f12931t = f3;
        s2.d dVar = new s2.d(getContext());
        dVar.f12948e = rectF;
        dVar.f12950g = f3;
        dVar.f12951h = f3;
        s2.c cVar = new s2.c(new Drawable[]{shapeDrawable, aVar, dVar});
        cVar.f12946b = true;
        f2.d dVar2 = cVar.c;
        if (dVar2 == null) {
            cVar.c = new f2.d(imageView);
        } else {
            dVar2.d = imageView;
            if (imageView != null) {
                dVar2.f8797g = imageView.getContext();
            }
            cVar.c.getClass();
        }
        imageView.setBackground(cVar);
        bVar.f8020f = new c2.c(cVar, 2);
    }

    public int getCurStep() {
        return this.f4744a.f13232a;
    }

    public int getMaximum() {
        return this.f4744a.f13233b;
    }

    public int getMinimum() {
        return this.f4744a.c;
    }

    public int getUnit() {
        return this.f4747f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int numForMaxWidth = getNumForMaxWidth();
        String[] strArrSplit = String.valueOf(getMaximum()).split("");
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(numForMaxWidth);
        }
        this.d.setWidth(Math.round(this.d.getPaint().measureText(sb2.toString())));
        super.onMeasure(i9, i10);
    }

    public void setCurStep(int i9) {
        this.f4744a.a(i9);
    }

    public void setMaximum(int i9) {
        c cVar = this.f4744a;
        if (i9 < cVar.c) {
            throw new IllegalArgumentException("maximum cannot be smaller than mMini");
        }
        if (i9 > 9999) {
            throw new IllegalArgumentException("maximum cannot be bigger than '9999'");
        }
        cVar.f13233b = i9;
        if (cVar.f13232a > i9) {
            cVar.a(i9);
        }
    }

    public void setMinimum(int i9) {
        c cVar = this.f4744a;
        if (i9 > cVar.f13233b) {
            throw new IllegalArgumentException("minimum cannot be bigger than mMini");
        }
        if (i9 < -999) {
            throw new IllegalArgumentException("minimum cannot be smaller than '-999'");
        }
        cVar.c = i9;
        if (cVar.f13232a < i9) {
            cVar.a(i9);
        }
    }

    public void setOnStepChangeListener(d dVar) {
        this.f4746e = dVar;
    }

    public void setUnit(int i9) {
        this.f4747f = i9;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        int i9 = ((c) observable).f13232a;
        int iIntValue = ((Integer) obj).intValue();
        boolean z10 = false;
        this.f4745b.setEnabled(i9 < getMaximum() && isEnabled());
        ImageView imageView = this.c;
        if (i9 > getMinimum() && isEnabled()) {
            z10 = true;
        }
        imageView.setEnabled(z10);
        this.d.setText(String.valueOf(i9));
        d dVar = this.f4746e;
        if (dVar == null || i9 == iIntValue) {
            return;
        }
        COUIStepperPreference cOUIStepperPreference = (COUIStepperPreference) dVar;
        cOUIStepperPreference.y0 = i9;
        cOUIStepperPreference.A(i9);
        if (i9 != iIntValue) {
            cOUIStepperPreference.f(Integer.valueOf(i9));
        }
    }

    public COUIStepperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.stepper.R$attr.couiStepperViewStyle);
    }

    public COUIStepperView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        final int i10 = 0;
        Runnable runnable = new Runnable(this) { // from class: u2.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUIStepperView f13230b;

            {
                this.f13230b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                COUIStepperView cOUIStepperView = this.f13230b;
                switch (i10) {
                    case 0:
                        int i11 = COUIStepperView.f4743i;
                        cOUIStepperView.performHapticFeedback(308, 0);
                        c cVar = cOUIStepperView.f4744a;
                        cVar.a(cOUIStepperView.getUnit() + cVar.f13232a);
                        break;
                    default:
                        int i12 = COUIStepperView.f4743i;
                        cOUIStepperView.performHapticFeedback(308, 0);
                        c cVar2 = cOUIStepperView.f4744a;
                        cVar2.a(cVar2.f13232a - cOUIStepperView.getUnit());
                        break;
                }
            }
        };
        final int i11 = 1;
        Runnable runnable2 = new Runnable(this) { // from class: u2.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUIStepperView f13230b;

            {
                this.f13230b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                COUIStepperView cOUIStepperView = this.f13230b;
                switch (i11) {
                    case 0:
                        int i12 = COUIStepperView.f4743i;
                        cOUIStepperView.performHapticFeedback(308, 0);
                        c cVar = cOUIStepperView.f4744a;
                        cVar.a(cOUIStepperView.getUnit() + cVar.f13232a);
                        break;
                    default:
                        int i13 = COUIStepperView.f4743i;
                        cOUIStepperView.performHapticFeedback(308, 0);
                        c cVar2 = cOUIStepperView.f4744a;
                        cVar2.a(cVar2.f13232a - cOUIStepperView.getUnit());
                        break;
                }
            }
        };
        int i12 = R$style.COUIStepperViewDefStyle;
        LayoutInflater.from(getContext()).inflate(R$layout.coui_stepper_view, this);
        this.f4745b = (ImageView) findViewById(R$id.plus);
        this.c = (ImageView) findViewById(R$id.minus);
        this.d = (TextView) findViewById(R$id.indicator);
        this.f4748g = new b(this.f4745b, runnable);
        this.f4749h = new b(this.c, runnable2);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIStepperView, i9, i12);
        int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiMaximum, 9999);
        int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiMinimum, -999);
        int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiDefStep, 0);
        this.f4747f = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiUnit, 1);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIStepperView_couiStepperTextStyle, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIStepperView_couiStepperPlusImage, 0);
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIStepperView_couiStepperMinusImage, 0);
            if (resourceId != 0) {
                this.d.setTextAppearance(resourceId);
            }
            if (resourceId2 != 0) {
                this.f4745b.setImageDrawable(r.c.b(getContext(), resourceId2));
            }
            if (resourceId3 != 0) {
                this.c.setImageDrawable(r.c.b(getContext(), resourceId3));
            }
            e(this.c, this.f4749h);
            e(this.f4745b, this.f4748g);
        } catch (Resources.NotFoundException e3) {
            Log.e("COUIStepperView", e3.getMessage());
        }
        typedArrayObtainStyledAttributes.recycle();
        c cVar = new c();
        cVar.f13233b = 9999;
        cVar.c = -999;
        this.f4744a = cVar;
        cVar.addObserver(this);
        setMaximum(i13);
        setMinimum(i14);
        setCurStep(i15);
    }
}
