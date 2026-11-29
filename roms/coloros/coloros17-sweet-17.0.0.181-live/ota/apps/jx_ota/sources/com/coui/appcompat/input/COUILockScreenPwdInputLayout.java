package com.coui.appcompat.input;

import a2.g0;
import a8.e;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import c2.b;
import c2.c;
import c2.f;
import c2.h;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.progressbar.o;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.input.R$color;
import com.support.input.R$dimen;
import com.support.input.R$drawable;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$styleable;
import f2.d;
import g1.g;
import g1.i;
import g1.j;
import java.util.ArrayList;
import v2.a;

/* JADX INFO: loaded from: classes.dex */
public class COUILockScreenPwdInputLayout extends ConstraintLayout {
    public final int A;
    public final int B;
    public Bitmap C;
    public Matrix D;
    public Paint E;
    public d F;
    public h G;
    public float H;
    public float I;
    public final float J;
    public float K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f3744b;
    public final Path c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f3745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final COUILockScreenPwdInputView f3746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f3747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g0 f3748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3749i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3750j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public OplusOutlineAdapter f3751p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f3752r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RadialGradient f3753s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3754t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3755u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3756v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3757w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3758y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3759z;

    public COUILockScreenPwdInputLayout(Context context) {
        this(context, null);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = this.f3746f;
        ImageView imageView = this.f3747g;
        super.dispatchDraw(canvas);
        if (this.f3749i == 1 && imageView.getVisibility() == 0 && b3.d.b(b3.d.f2616a)) {
            Path path = this.c;
            path.reset();
            float right = (imageView.getRight() + imageView.getLeft()) / 2.0f;
            float bottom = (imageView.getBottom() + imageView.getTop()) / 2.0f;
            float scaleY = (imageView.getScaleY() * imageView.getHeight()) / 2.0f;
            Path.Direction direction = Path.Direction.CCW;
            path.addCircle(right, bottom, scaleY, direction);
            float right2 = (imageView.getRight() + imageView.getLeft()) / 2.0f;
            float bottom2 = (imageView.getBottom() + imageView.getTop()) / 2.0f;
            float scaleY2 = (imageView.getScaleY() * imageView.getMeasuredHeight()) / 2.0f;
            int iSave = canvas.save();
            Matrix matrix = this.D;
            if (matrix == null) {
                this.D = new Matrix();
            } else {
                matrix.reset();
            }
            this.D.postScale(imageView.getScaleY(), imageView.getScaleY());
            this.D.postTranslate(right2 - scaleY2, bottom2 - scaleY2);
            canvas.drawBitmap(this.C, this.D, null);
            canvas.clipPath(path);
            canvas.restoreToCount(iSave);
            int iSave2 = canvas.save();
            canvas.clipPath(path);
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setColor(this.B);
                this.E.setStyle(Paint.Style.STROKE);
                this.E.setStrokeWidth(this.J * 2.0f);
            }
            canvas.drawPath(path, this.E);
            canvas.restoreToCount(iSave2);
            if (this.K > 0.0f) {
                boolean z10 = this.f3754t;
                Path path2 = this.f3743a;
                if (z10) {
                    float right3 = (imageView.getRight() + imageView.getLeft()) / 2.0f;
                    float bottom3 = (imageView.getBottom() + imageView.getTop()) / 2.0f;
                    float f3 = this.H;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.f3753s = new RadialGradient(right3, bottom3, f3, new int[]{0, this.f3757w, this.x, this.f3758y, 0}, new float[]{0.0f, 0.3f, 0.6f, 0.8f, 1.0f}, tileMode);
                    RadialGradient radialGradient = new RadialGradient(right3, bottom3, this.I, new int[]{0, this.f3759z, this.A}, new float[]{0.0f, 0.7f, 1.0f}, tileMode);
                    h hVar = this.G;
                    float f10 = this.I;
                    float f11 = this.H;
                    RadialGradient radialGradient2 = this.f3753s;
                    hVar.f2725i = f10;
                    hVar.f2726j = 0.6f * f11;
                    hVar.f2727k = f11;
                    hVar.f2721e = radialGradient;
                    hVar.f2722f = radialGradient2;
                    Path path3 = this.f3744b;
                    path3.reset();
                    path3.addRoundRect(cOUILockScreenPwdInputView.getLeft(), cOUILockScreenPwdInputView.getTop(), cOUILockScreenPwdInputView.getRight(), cOUILockScreenPwdInputView.getBottom(), cOUILockScreenPwdInputView.getHeight() / 2.0f, cOUILockScreenPwdInputView.getHeight() / 2.0f, direction);
                    path2.reset();
                    path2.addCircle(right3, bottom3, this.H, direction);
                    path2.op(path3, Path.Op.INTERSECT);
                    this.f3754t = false;
                }
                canvas.save();
                float right4 = (imageView.getRight() + imageView.getLeft()) / 2.0f;
                float bottom4 = (imageView.getBottom() + imageView.getTop()) / 2.0f;
                h hVar2 = this.G;
                float scaleX = imageView.getScaleX();
                Paint paint2 = this.f3745e;
                if (paint2 == null) {
                    hVar2.getClass();
                } else if (hVar2.f2721e != null && hVar2.f2722f != null) {
                    float f12 = hVar2.f2727k;
                    float f13 = hVar2.f2726j;
                    float f14 = (((hVar2.f2724h / 255.0f) * (f12 - f13)) + f13) / f12;
                    Matrix matrix2 = hVar2.f2719a;
                    matrix2.reset();
                    matrix2.setScale(f14, f14, right4, bottom4);
                    hVar2.f2722f.setLocalMatrix(matrix2);
                    paint2.setShader(hVar2.f2722f);
                    paint2.setAlpha((int) hVar2.f2724h);
                    paint2.setBlendMode(BlendMode.LIGHTEN);
                    canvas.drawPath(path2, paint2);
                    matrix2.reset();
                    matrix2.setScale(scaleX, scaleX, right4, bottom4);
                    hVar2.f2721e.setLocalMatrix(matrix2);
                    paint2.setShader(hVar2.f2721e);
                    paint2.setAlpha((int) hVar2.f2723g);
                    canvas.drawCircle(right4, bottom4, hVar2.f2725i * scaleX, paint2);
                }
                canvas.restore();
            }
        }
    }

    public final void e(boolean z10) {
        if (this.f3750j == z10) {
            return;
        }
        this.f3750j = z10;
        if (z10 && this.f3749i == 1) {
            this.f3747g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src_allow);
            return;
        }
        if (!z10 && this.f3749i == 1) {
            this.f3747g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src);
        } else if (z10) {
            this.f3747g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_src_allow);
            this.f3747g.setBackgroundResource(R$drawable.coui_input_lock_screen_pwd_next_bg);
        } else {
            this.f3747g.setBackgroundResource(R$drawable.coui_input_lock_screen_pwd_next_bg);
            this.f3747g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_src);
        }
    }

    public final void f(boolean z10) {
        if (this.G == null) {
            h hVar = new h(this);
            this.G = hVar;
            hVar.f2728l = new a0.d(this);
        }
        if (this.F == null) {
            d dVar = new d(this.f3747g);
            this.F = dVar;
            dVar.f8795e = new o(this, 2);
        }
        final h hVar2 = this.G;
        if (hVar2.c == null) {
            j jVar = new j();
            jVar.a(0.0f);
            jVar.b(0.3f);
            i iVar = new i(new androidx.dynamicanimation.animation.h(hVar2.f2723g));
            hVar2.c = iVar;
            iVar.x = jVar;
            final int i9 = 0;
            iVar.b(new g() { // from class: c2.g
                @Override // g1.g
                public final void a(g1.h hVar3, float f3, float f10) {
                    switch (i9) {
                        case 0:
                            h hVar4 = hVar2;
                            hVar4.f2723g = f3;
                            a0.d dVar2 = hVar4.f2728l;
                            if (dVar2 != null) {
                                ((COUILockScreenPwdInputLayout) dVar2.f31a).K = f3;
                            }
                            hVar4.f2720b.invalidate();
                            break;
                        default:
                            h hVar5 = hVar2;
                            hVar5.f2724h = f3;
                            hVar5.f2720b.invalidate();
                            break;
                    }
                }
            });
        }
        if (hVar2.d == null) {
            j jVar2 = new j();
            jVar2.a(0.0f);
            jVar2.b(0.3f);
            i iVar2 = new i(new androidx.dynamicanimation.animation.h(hVar2.f2724h));
            hVar2.d = iVar2;
            iVar2.x = jVar2;
            final int i10 = 1;
            iVar2.b(new g() { // from class: c2.g
                @Override // g1.g
                public final void a(g1.h hVar3, float f3, float f10) {
                    switch (i10) {
                        case 0:
                            h hVar4 = hVar2;
                            hVar4.f2723g = f3;
                            a0.d dVar2 = hVar4.f2728l;
                            if (dVar2 != null) {
                                ((COUILockScreenPwdInputLayout) dVar2.f31a).K = f3;
                            }
                            hVar4.f2720b.invalidate();
                            break;
                        default:
                            h hVar5 = hVar2;
                            hVar5.f2724h = f3;
                            hVar5.f2720b.invalidate();
                            break;
                    }
                }
            });
        }
        hVar2.c.k(z10 ? 255.0f : 0.0f);
        hVar2.d.x.b(z10 ? 0.3f : 0.6f);
        hVar2.d.k(z10 ? 255.0f : 0.0f);
        this.F.a(z10);
    }

    public COUILockScreenPwdInputView getInputView() {
        return this.f3746f;
    }

    public int getLayoutResId() {
        return R$layout.coui_input_lock_screen_pwd_layout;
    }

    public ImageView getNextIconView() {
        return this.f3747g;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        if (i9 > 0 && i10 > 0 && this.f3749i == 1 && this.f3747g.getVisibility() == 0 && b3.d.b(b3.d.f2616a)) {
            this.H = (i9 - (this.f3746f.getMeasuredWidth() / 2.0f)) - (this.f3747g.getMeasuredWidth() / 2.0f);
            this.I = this.f3747g.getMeasuredWidth() / 2.0f;
            this.f3754t = true;
            Path path = this.c;
            path.reset();
            float measuredHeight = this.f3747g.getMeasuredHeight() / 2.0f;
            path.addCircle(measuredHeight, measuredHeight, measuredHeight, Path.Direction.CCW);
            f fVar = this.f3752r;
            if (fVar == null) {
                this.f3752r = new f(this.f3747g.getMeasuredWidth(), this.f3747g.getMeasuredHeight());
            } else {
                ArrayList arrayList = fVar.c;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = (ArrayList) fVar.d;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
            }
            this.f3752r.a(32.0f, -8.0f, this.f3755u, 20.0f, path);
            this.f3752r.a(8.0f, 2.0f, this.f3756v, 12.0f, path);
            this.C = this.f3752r.c();
        }
    }

    public void setCOUIEditTextChangeListener(g0 g0Var) {
        this.f3748h = g0Var;
    }

    public void setCOUIInputType(int i9) {
        this.f3746f.setInputType(i9);
    }

    public void setNextIcOnClickListener(c2.d dVar) {
    }

    public COUILockScreenPwdInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f3743a = new Path();
        this.f3744b = new Path();
        this.c = new Path();
        this.d = new Rect();
        this.f3745e = new Paint(1);
        this.f3749i = 0;
        this.f3750j = false;
        this.f3754t = true;
        this.B = 0;
        this.K = 0.0f;
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILockScreenPwdInputLayout, i9, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUILockScreenPwdInputLayout_couiEnableInputCount, false);
        int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputMaxCount, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputType, 2);
        this.f3749i = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiIsScenesMode, 0);
        int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputMinCount, 6);
        typedArrayObtainStyledAttributes.recycle();
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = (COUILockScreenPwdInputView) findViewById(R$id.coui_lock_screen_pwd_input_view);
        this.f3746f = cOUILockScreenPwdInputView;
        cOUILockScreenPwdInputView.P = this.f3749i;
        cOUILockScreenPwdInputView.p(cOUILockScreenPwdInputView.getContext(), attributeSet);
        cOUILockScreenPwdInputView.getResources().getDimensionPixelOffset(R$dimen.coui_input_lock_screen_pwd_setting_width);
        cOUILockScreenPwdInputView.N = cOUILockScreenPwdInputView.findViewById(R$id.lock_screen_pwd_card);
        cOUILockScreenPwdInputView.getEditText().setVerticalScrollBarEnabled(false);
        a.b(cOUILockScreenPwdInputView.getEditText(), 3);
        Resources resources = cOUILockScreenPwdInputView.getContext().getResources();
        int i13 = R$color.coui_input_lock_screen_border_color;
        cOUILockScreenPwdInputView.T = resources.getColor(i13);
        int i14 = R$dimen.coui_input_lock_screen_border_width;
        cOUILockScreenPwdInputView.U = resources.getDimension(i14);
        int i15 = R$color.coui_input_lock_screen_upper_inner_shadow_color;
        cOUILockScreenPwdInputView.V = resources.getColor(i15);
        int i16 = R$color.coui_input_lock_screen_lower_inner_shadow_color;
        cOUILockScreenPwdInputView.W = resources.getColor(i16);
        cOUILockScreenPwdInputView.setOutlineProvider(new c2.a(cOUILockScreenPwdInputView, 2));
        cOUILockScreenPwdInputView.setClipToOutline(true);
        this.f3746f.setInputType(i11);
        this.f3746f.setEnableInputCount(z10);
        this.f3747g = (ImageView) findViewById(R$id.iv_intput_next);
        Resources resources2 = context.getResources();
        this.B = resources2.getColor(i13);
        this.J = resources2.getDimension(i14);
        this.H = resources2.getDimensionPixelOffset(R$dimen.coui_input_lock_screen_light_shader_radius);
        this.f3755u = resources2.getColor(i15);
        this.f3756v = resources2.getColor(i16);
        this.f3757w = resources2.getColor(R$color.coui_input_lock_screen_outer_gradient_color_1);
        this.x = resources2.getColor(R$color.coui_input_lock_screen_outer_gradient_color_2);
        this.f3758y = resources2.getColor(R$color.coui_input_lock_screen_outer_gradient_color_3);
        this.f3759z = resources2.getColor(R$color.coui_input_lock_screen_inner_gradient_color_1);
        this.A = resources2.getColor(R$color.coui_input_lock_screen_inner_gradient_color_2);
        if (i10 > 0 && i12 > 0 && i10 > i12) {
            this.f3746f.setMaxCount(i10);
            this.f3746f.setMinInputCount(i12);
        } else {
            this.f3746f.setMaxCount(16);
            this.f3746f.setMinInputCount(6);
        }
        this.f3747g.setOnClickListener(new b(this, 0));
        if (this.f3749i == 1 && b3.d.b(b3.d.f2616a)) {
            this.f3747g.setOnTouchListener(new c(this, 0));
        }
        this.f3746f.setOnEditTextChangeListener(new androidx.window.area.c(this, 1));
        if (this.f3749i == 1) {
            ImageView imageView = this.f3747g;
            if (imageView != null) {
                imageView.setOutlineProvider(new c2.a(this, 1));
                this.f3747g.setClipToOutline(true);
            }
            if (!b3.d.b(b3.d.f2616a)) {
                ImageView imageView2 = this.f3747g;
                Context context2 = getContext();
                int i17 = R$color.coui_input_lock_screen_pwd_view_bg_color_desktop;
                imageView2.setBackgroundColor(context2.getColor(i17));
                this.f3746f.setBackgroundColor(context.getColor(i17));
            } else {
                this.f3747g.setBackgroundColor(0);
                this.f3746f.setBackgroundColor(0);
            }
            ((CheckBox) this.f3746f.findViewById(R$id.checkbox_password)).setButtonDrawable(R$drawable.coui_edittext_password_icon_desktop);
            COUIEditText editText = this.f3746f.getEditText();
            Resources resources3 = getResources();
            int i18 = R$color.coui_input_lock_screen_pwd_view_edittext_text_color_desktop;
            editText.setTextColor(resources3.getColor(i18, context.getTheme()));
            this.f3746f.getEditText().setEditTextColor(getResources().getColor(i18, context.getTheme()));
            this.f3747g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src);
        } else {
            this.f3746f.setBackgroundColor(e.v(R$attr.couiColorCard, context));
        }
        COUILockScreenPwdInputView cOUILockScreenPwdInputView2 = this.f3746f;
        if (cOUILockScreenPwdInputView2.c && cOUILockScreenPwdInputView2.getInputCount() < this.f3746f.getMinInputCount()) {
            e(false);
        } else {
            e(true);
        }
        setForceDarkAllowed(false);
    }
}
