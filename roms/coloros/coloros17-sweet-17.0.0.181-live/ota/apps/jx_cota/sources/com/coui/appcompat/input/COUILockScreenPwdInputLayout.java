package com.coui.appcompat.input;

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
import b4.s;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.input.R$color;
import com.support.input.R$dimen;
import com.support.input.R$drawable;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$styleable;
import f5.n;
import java.util.ArrayList;
import r7.b;
import r7.c;
import s4.x;
import u4.e;
import u4.g;
import v5.f;
import x1.j;
import y3.h;
import y3.i;
import y4.a;

/* JADX INFO: loaded from: classes.dex */
public class COUILockScreenPwdInputLayout extends ConstraintLayout {
    public g A;
    public float B;
    public float C;
    public final float D;
    public float E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f3343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f3344c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f3345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final COUILockScreenPwdInputView f3346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f3347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x f3348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3349i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public OplusOutlineAdapter f3350k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f3351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public RadialGradient f3352m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3353n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3354o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3355p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3356q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3357r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3358s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3359t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3360u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3361v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Bitmap f3362w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Matrix f3363x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Paint f3364y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public a f3365z;

    public COUILockScreenPwdInputLayout(Context context) {
        this(context, null);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = this.f3346f;
        ImageView imageView = this.f3347g;
        super.dispatchDraw(canvas);
        if (this.f3349i == 1 && imageView.getVisibility() == 0 && f.c(v5.a.MID_END)) {
            Path path = this.f3344c;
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
            Matrix matrix = this.f3363x;
            if (matrix == null) {
                this.f3363x = new Matrix();
            } else {
                matrix.reset();
            }
            this.f3363x.postScale(imageView.getScaleY(), imageView.getScaleY());
            this.f3363x.postTranslate(right2 - scaleY2, bottom2 - scaleY2);
            canvas.drawBitmap(this.f3362w, this.f3363x, null);
            canvas.clipPath(path);
            canvas.restoreToCount(iSave);
            int iSave2 = canvas.save();
            canvas.clipPath(path);
            if (this.f3364y == null) {
                Paint paint = new Paint(1);
                this.f3364y = paint;
                paint.setColor(this.f3361v);
                this.f3364y.setStyle(Paint.Style.STROKE);
                this.f3364y.setStrokeWidth(this.D * 2.0f);
            }
            canvas.drawPath(path, this.f3364y);
            canvas.restoreToCount(iSave2);
            if (this.E > 0.0f) {
                boolean z10 = this.f3353n;
                Path path2 = this.f3342a;
                if (z10) {
                    float right3 = (imageView.getRight() + imageView.getLeft()) / 2.0f;
                    float bottom3 = (imageView.getBottom() + imageView.getTop()) / 2.0f;
                    float f2 = this.B;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.f3352m = new RadialGradient(right3, bottom3, f2, new int[]{0, this.f3356q, this.f3357r, this.f3358s, 0}, new float[]{0.0f, 0.3f, 0.6f, 0.8f, 1.0f}, tileMode);
                    RadialGradient radialGradient = new RadialGradient(right3, bottom3, this.C, new int[]{0, this.f3359t, this.f3360u}, new float[]{0.0f, 0.7f, 1.0f}, tileMode);
                    g gVar = this.A;
                    float f10 = this.C;
                    float f11 = this.B;
                    RadialGradient radialGradient2 = this.f3352m;
                    gVar.f9660i = f10;
                    gVar.j = 0.6f * f11;
                    gVar.f9661k = f11;
                    gVar.f9656e = radialGradient;
                    gVar.f9657f = radialGradient2;
                    Path path3 = this.f3343b;
                    path3.reset();
                    path3.addRoundRect(cOUILockScreenPwdInputView.getLeft(), cOUILockScreenPwdInputView.getTop(), cOUILockScreenPwdInputView.getRight(), cOUILockScreenPwdInputView.getBottom(), cOUILockScreenPwdInputView.getHeight() / 2.0f, cOUILockScreenPwdInputView.getHeight() / 2.0f, direction);
                    path2.reset();
                    path2.addCircle(right3, bottom3, this.B, direction);
                    path2.op(path3, Path.Op.INTERSECT);
                    this.f3353n = false;
                }
                canvas.save();
                float right4 = (imageView.getRight() + imageView.getLeft()) / 2.0f;
                float bottom4 = (imageView.getBottom() + imageView.getTop()) / 2.0f;
                g gVar2 = this.A;
                float scaleX = imageView.getScaleX();
                Paint paint2 = this.f3345e;
                if (paint2 == null) {
                    gVar2.getClass();
                } else if (gVar2.f9656e != null && gVar2.f9657f != null) {
                    float f12 = gVar2.f9661k;
                    float f13 = gVar2.j;
                    float f14 = (((gVar2.f9659h / 255.0f) * (f12 - f13)) + f13) / f12;
                    Matrix matrix2 = gVar2.f9653a;
                    matrix2.reset();
                    matrix2.setScale(f14, f14, right4, bottom4);
                    gVar2.f9657f.setLocalMatrix(matrix2);
                    paint2.setShader(gVar2.f9657f);
                    paint2.setAlpha((int) gVar2.f9659h);
                    paint2.setBlendMode(BlendMode.LIGHTEN);
                    canvas.drawPath(path2, paint2);
                    matrix2.reset();
                    matrix2.setScale(scaleX, scaleX, right4, bottom4);
                    gVar2.f9656e.setLocalMatrix(matrix2);
                    paint2.setShader(gVar2.f9656e);
                    paint2.setAlpha((int) gVar2.f9658g);
                    canvas.drawCircle(right4, bottom4, gVar2.f9660i * scaleX, paint2);
                }
                canvas.restore();
            }
        }
    }

    public final void f(boolean z10) {
        if (this.j == z10) {
            return;
        }
        this.j = z10;
        if (z10 && this.f3349i == 1) {
            this.f3347g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src_allow);
            return;
        }
        if (!z10 && this.f3349i == 1) {
            this.f3347g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src);
        } else if (z10) {
            this.f3347g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_src_allow);
            this.f3347g.setBackgroundResource(R$drawable.coui_input_lock_screen_pwd_next_bg);
        } else {
            this.f3347g.setBackgroundResource(R$drawable.coui_input_lock_screen_pwd_next_bg);
            this.f3347g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_src);
        }
    }

    public COUILockScreenPwdInputView getInputView() {
        return this.f3346f;
    }

    public int getLayoutResId() {
        return R$layout.coui_input_lock_screen_pwd_layout;
    }

    public ImageView getNextIconView() {
        return this.f3347g;
    }

    public final void h(boolean z10) {
        if (this.A == null) {
            g gVar = new g(this);
            this.A = gVar;
            gVar.f9662l = new b(this);
        }
        if (this.f3365z == null) {
            a aVar = new a(this.f3347g);
            this.f3365z = aVar;
            aVar.f10796e = new c(this);
        }
        final g gVar2 = this.A;
        if (gVar2.f9655c == null) {
            i iVar = new i();
            iVar.a(0.0f);
            iVar.b(0.3f);
            h hVar = new h(new q0.h(gVar2.f9658g));
            gVar2.f9655c = hVar;
            hVar.f10778y = iVar;
            final int i7 = 0;
            hVar.b(new y3.f() { // from class: u4.f
                @Override // y3.f
                public final void onAnimationUpdate(y3.g gVar3, float f2, float f10) {
                    switch (i7) {
                        case 0:
                            g gVar4 = gVar2;
                            gVar4.f9658g = f2;
                            r7.b bVar = gVar4.f9662l;
                            if (bVar != null) {
                                ((COUILockScreenPwdInputLayout) bVar.f8510a).E = f2;
                            }
                            gVar4.f9654b.invalidate();
                            break;
                        default:
                            g gVar5 = gVar2;
                            gVar5.f9659h = f2;
                            gVar5.f9654b.invalidate();
                            break;
                    }
                }
            });
        }
        if (gVar2.d == null) {
            i iVar2 = new i();
            iVar2.a(0.0f);
            iVar2.b(0.3f);
            h hVar2 = new h(new q0.h(gVar2.f9659h));
            gVar2.d = hVar2;
            hVar2.f10778y = iVar2;
            final int i10 = 1;
            hVar2.b(new y3.f() { // from class: u4.f
                @Override // y3.f
                public final void onAnimationUpdate(y3.g gVar3, float f2, float f10) {
                    switch (i10) {
                        case 0:
                            g gVar4 = gVar2;
                            gVar4.f9658g = f2;
                            r7.b bVar = gVar4.f9662l;
                            if (bVar != null) {
                                ((COUILockScreenPwdInputLayout) bVar.f8510a).E = f2;
                            }
                            gVar4.f9654b.invalidate();
                            break;
                        default:
                            g gVar5 = gVar2;
                            gVar5.f9659h = f2;
                            gVar5.f9654b.invalidate();
                            break;
                    }
                }
            });
        }
        gVar2.f9655c.k(z10 ? 255.0f : 0.0f);
        gVar2.d.f10778y.b(z10 ? 0.3f : 0.6f);
        gVar2.d.k(z10 ? 255.0f : 0.0f);
        this.f3365z.a(z10);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        if (i7 > 0 && i10 > 0 && this.f3349i == 1 && this.f3347g.getVisibility() == 0 && f.c(v5.a.MID_END)) {
            this.B = (i7 - (this.f3346f.getMeasuredWidth() / 2.0f)) - (this.f3347g.getMeasuredWidth() / 2.0f);
            this.C = this.f3347g.getMeasuredWidth() / 2.0f;
            this.f3353n = true;
            Path path = this.f3344c;
            path.reset();
            float measuredHeight = this.f3347g.getMeasuredHeight() / 2.0f;
            path.addCircle(measuredHeight, measuredHeight, measuredHeight, Path.Direction.CCW);
            e eVar = this.f3351l;
            if (eVar == null) {
                this.f3351l = new e(this.f3347g.getMeasuredWidth(), this.f3347g.getMeasuredHeight());
            } else {
                ArrayList arrayList = eVar.f9648a;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = eVar.f9649b;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
            }
            this.f3351l.a(32.0f, -8.0f, this.f3354o, 20.0f, path);
            this.f3351l.a(8.0f, 2.0f, this.f3355p, 12.0f, path);
            this.f3362w = this.f3351l.b();
        }
    }

    public void setCOUIEditTextChangeListener(x xVar) {
        this.f3348h = xVar;
    }

    public void setCOUIInputType(int i7) {
        this.f3346f.setInputType(i7);
    }

    public void setNextIcOnClickListener(u4.b bVar) {
    }

    public COUILockScreenPwdInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3342a = new Path();
        this.f3343b = new Path();
        this.f3344c = new Path();
        this.d = new Rect();
        this.f3345e = new Paint(1);
        this.f3349i = 0;
        this.j = false;
        this.f3353n = true;
        this.f3361v = 0;
        this.E = 0.0f;
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILockScreenPwdInputLayout, i7, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUILockScreenPwdInputLayout_couiEnableInputCount, false);
        int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputMaxCount, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputType, 2);
        this.f3349i = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiIsScenesMode, 0);
        int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputMinCount, 6);
        typedArrayObtainStyledAttributes.recycle();
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = (COUILockScreenPwdInputView) findViewById(R$id.coui_lock_screen_pwd_input_view);
        this.f3346f = cOUILockScreenPwdInputView;
        cOUILockScreenPwdInputView.J = this.f3349i;
        cOUILockScreenPwdInputView.q(cOUILockScreenPwdInputView.getContext(), attributeSet);
        cOUILockScreenPwdInputView.getResources().getDimensionPixelOffset(R$dimen.coui_input_lock_screen_pwd_setting_width);
        cOUILockScreenPwdInputView.H = cOUILockScreenPwdInputView.findViewById(R$id.lock_screen_pwd_card);
        cOUILockScreenPwdInputView.getEditText().setVerticalScrollBarEnabled(false);
        q5.a.b(cOUILockScreenPwdInputView.getEditText(), 3);
        Resources resources = cOUILockScreenPwdInputView.getContext().getResources();
        int i13 = R$color.coui_input_lock_screen_border_color;
        cOUILockScreenPwdInputView.N = resources.getColor(i13);
        int i14 = R$dimen.coui_input_lock_screen_border_width;
        cOUILockScreenPwdInputView.O = resources.getDimension(i14);
        int i15 = R$color.coui_input_lock_screen_upper_inner_shadow_color;
        cOUILockScreenPwdInputView.P = resources.getColor(i15);
        int i16 = R$color.coui_input_lock_screen_lower_inner_shadow_color;
        cOUILockScreenPwdInputView.Q = resources.getColor(i16);
        cOUILockScreenPwdInputView.setOutlineProvider(new u4.c(cOUILockScreenPwdInputView));
        cOUILockScreenPwdInputView.setClipToOutline(true);
        this.f3346f.setInputType(i11);
        this.f3346f.setEnableInputCount(z10);
        this.f3347g = (ImageView) findViewById(R$id.iv_intput_next);
        Resources resources2 = context.getResources();
        this.f3361v = resources2.getColor(i13);
        this.D = resources2.getDimension(i14);
        this.B = resources2.getDimensionPixelOffset(R$dimen.coui_input_lock_screen_light_shader_radius);
        this.f3354o = resources2.getColor(i15);
        this.f3355p = resources2.getColor(i16);
        this.f3356q = resources2.getColor(R$color.coui_input_lock_screen_outer_gradient_color_1);
        this.f3357r = resources2.getColor(R$color.coui_input_lock_screen_outer_gradient_color_2);
        this.f3358s = resources2.getColor(R$color.coui_input_lock_screen_outer_gradient_color_3);
        this.f3359t = resources2.getColor(R$color.coui_input_lock_screen_inner_gradient_color_1);
        this.f3360u = resources2.getColor(R$color.coui_input_lock_screen_inner_gradient_color_2);
        if (i10 > 0 && i12 > 0 && i10 > i12) {
            this.f3346f.setMaxCount(i10);
            this.f3346f.setMinInputCount(i12);
        } else {
            this.f3346f.setMaxCount(16);
            this.f3346f.setMinInputCount(6);
        }
        this.f3347g.setOnClickListener(new n(1, this));
        int i17 = this.f3349i;
        v5.a aVar = v5.a.MID_END;
        if (i17 == 1 && f.c(aVar)) {
            this.f3347g.setOnTouchListener(new s(3, this));
        }
        this.f3346f.setOnEditTextChangeListener(new a9.a(20, this));
        if (this.f3349i == 1) {
            ImageView imageView = this.f3347g;
            if (imageView != null) {
                imageView.setOutlineProvider(new u4.a(this));
                this.f3347g.setClipToOutline(true);
            }
            if (!f.c(aVar)) {
                ImageView imageView2 = this.f3347g;
                Context context2 = getContext();
                int i18 = R$color.coui_input_lock_screen_pwd_view_bg_color_desktop;
                imageView2.setBackgroundColor(context2.getColor(i18));
                this.f3346f.setBackgroundColor(context.getColor(i18));
            } else {
                this.f3347g.setBackgroundColor(0);
                this.f3346f.setBackgroundColor(0);
            }
            ((CheckBox) this.f3346f.findViewById(R$id.checkbox_password)).setButtonDrawable(R$drawable.coui_edittext_password_icon_desktop);
            COUIEditText editText = this.f3346f.getEditText();
            Resources resources3 = getResources();
            int i19 = R$color.coui_input_lock_screen_pwd_view_edittext_text_color_desktop;
            editText.setTextColor(resources3.getColor(i19, context.getTheme()));
            this.f3346f.getEditText().setEditTextColor(getResources().getColor(i19, context.getTheme()));
            this.f3347g.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src);
        } else {
            this.f3346f.setBackgroundColor(j.d(context, R$attr.couiColorCard));
        }
        COUILockScreenPwdInputView cOUILockScreenPwdInputView2 = this.f3346f;
        if (cOUILockScreenPwdInputView2.f3281c && cOUILockScreenPwdInputView2.getInputCount() < this.f3346f.getMinInputCount()) {
            f(false);
        } else {
            f(true);
        }
        setForceDarkAllowed(false);
    }
}
