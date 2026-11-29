package com.coui.appcompat.snackbar;

import a8.m;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.snackbar.COUINotificationSnackBar;
import com.support.appcompat.R$attr;
import com.support.snackbar.R$color;
import com.support.snackbar.R$dimen;
import com.support.snackbar.R$drawable;
import com.support.snackbar.R$id;
import com.support.snackbar.R$layout;
import com.support.snackbar.R$styleable;
import i5.c;
import ra.i;
import v5.f;
import x1.j;
import x3.b;
import y3.g;
import y3.h;

/* JADX INFO: loaded from: classes.dex */
public class COUINotificationSnackBar extends COUISnackBar {
    public static final b S = new b(2);
    public ImageView E;
    public COUIButton F;
    public TextView G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public View.OnClickListener N;
    public View.OnClickListener O;
    public h P;
    public h Q;
    public boolean R;

    public COUINotificationSnackBar(Context context) {
        super(context);
    }

    private void setButtonText(String str) {
        if (this.F == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.F.setText(str);
        this.F.setVisibility(0);
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar
    public final void f(Context context, AttributeSet attributeSet) {
        this.M = getContext().getResources().getDisplayMetrics().widthPixels;
        getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_icon_width);
        getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_horizontal_icon_width);
        getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_horizontal_icon_height);
        getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_vertical_icon_width);
        getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_vertical_icon_height);
        getContext().getResources().getDrawable(R$drawable.coui_menu_ic_cancel_normal, getContext().getTheme()).setColorFilter(j.e(getContext(), R$attr.couiColorLabelTertiary, 0), PorterDuff.Mode.SRC_IN);
        View viewInflate = View.inflate(context, R$layout.coui_notification_snack_bar_item, this);
        this.f3923l = viewInflate;
        this.f3920h = (ViewGroup) viewInflate.findViewById(R$id.snack_bar);
        this.f3921i = (TextView) this.f3923l.findViewById(R$id.tv_snack_bar_content);
        this.j = (TextView) this.f3923l.findViewById(R$id.tv_snack_bar_action);
        this.f3922k = (ImageView) this.f3923l.findViewById(R$id.iv_snack_bar_icon);
        this.E = (ImageView) this.f3923l.findViewById(R$id.iv_notification_snack_bar_close);
        this.F = (COUIButton) this.f3923l.findViewById(R$id.bt_notification_snack_bar);
        this.G = (TextView) this.f3923l.findViewById(R$id.tv_snack_bar_sub_content);
        new ViewGroup.MarginLayoutParams(context, attributeSet);
        setVisibility(8);
        this.f3929r = new m(10, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISnackBar, 0, 0);
        try {
            try {
                int i7 = R$styleable.COUISnackBar_defaultSnackBarContentText;
                if (typedArrayObtainStyledAttributes.getString(i7) != null) {
                    setContentText(typedArrayObtainStyledAttributes.getString(i7));
                    setDuration(typedArrayObtainStyledAttributes.getInt(R$styleable.COUISnackBar_snackBarDisappearTime, 0));
                }
            } catch (Exception e10) {
                Log.e("COUINotificationSnackBar", "Failure setting COUINotificationSnackBar " + e10.getMessage());
            }
            typedArrayObtainStyledAttributes.recycle();
            this.R = i.j();
            i5.b bVar = new i5.b(this, context);
            ImageView imageView = this.E;
            if (imageView != null) {
                final int i10 = 0;
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: i5.a

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ COUINotificationSnackBar f6368b;

                    {
                        this.f6368b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i10) {
                            case 0:
                                COUINotificationSnackBar cOUINotificationSnackBar = this.f6368b;
                                View.OnClickListener onClickListener = cOUINotificationSnackBar.O;
                                if (onClickListener != null) {
                                    onClickListener.onClick(cOUINotificationSnackBar.E);
                                }
                                cOUINotificationSnackBar.d();
                                break;
                            default:
                                COUINotificationSnackBar cOUINotificationSnackBar2 = this.f6368b;
                                View.OnClickListener onClickListener2 = cOUINotificationSnackBar2.N;
                                if (onClickListener2 != null) {
                                    onClickListener2.onClick(cOUINotificationSnackBar2.F);
                                }
                                break;
                        }
                    }
                });
            }
            COUIButton cOUIButton = this.F;
            if (cOUIButton != null) {
                final int i11 = 1;
                cOUIButton.setOnClickListener(new View.OnClickListener(this) { // from class: i5.a

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ COUINotificationSnackBar f6368b;

                    {
                        this.f6368b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i11) {
                            case 0:
                                COUINotificationSnackBar cOUINotificationSnackBar = this.f6368b;
                                View.OnClickListener onClickListener = cOUINotificationSnackBar.O;
                                if (onClickListener != null) {
                                    onClickListener.onClick(cOUINotificationSnackBar.E);
                                }
                                cOUINotificationSnackBar.d();
                                break;
                            default:
                                COUINotificationSnackBar cOUINotificationSnackBar2 = this.f6368b;
                                View.OnClickListener onClickListener2 = cOUINotificationSnackBar2.N;
                                if (onClickListener2 != null) {
                                    onClickListener2.onClick(cOUINotificationSnackBar2.F);
                                }
                                break;
                        }
                    }
                });
            }
            this.f3920h.setOutlineProvider(bVar);
            this.f3920h.setClipToOutline(true);
            ViewGroup viewGroup = this.f3920h;
            int iF = j.f(context, R$attr.couiRoundCornerL);
            context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_four);
            f.j(viewGroup, 2, iF, getContext().getResources().getColor(R$color.coui_snack_bar_background_shadow_color), 1.0f);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public COUIButton getNotificationButton() {
        return this.F;
    }

    public ViewGroup getSnackBarLayout() {
        return this.f3920h;
    }

    public TextView getSubContentView() {
        return this.G;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int rawY = (int) motionEvent.getRawY();
        int rawX = (int) motionEvent.getRawX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.K = rawX;
            this.L = rawY;
            return false;
        }
        if (action != 2) {
            return false;
        }
        this.I = rawX;
        this.J = rawY;
        if (Math.abs(rawX - this.K) <= 0 && Math.abs(this.J - this.L) <= 0) {
            return false;
        }
        this.H = -1;
        return true;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        this.f3933v = false;
        super.onLayout(z10, i7, i10, i11, i12);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:43:0x0121  */
    /* JADX WARN: Code duplicated, block: B:45:0x0125  */
    @Override // com.coui.appcompat.snackbar.COUISnackBar, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i7;
        b bVar;
        float translationY;
        float translationX;
        int measuredWidth;
        float f2;
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int i10 = rawX - this.I;
        int i11 = rawY - this.J;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                i7 = this.H;
                bVar = S;
                if (i7 == 1) {
                    translationY = getTranslationY();
                    if (Math.abs(translationY) > getMeasuredWidth() / 8 || translationY <= 0.0f) {
                        if (this.Q == null) {
                            h hVar = new h(this, g.f10757r, 0.0f);
                            hVar.f10778y.a(0.0f);
                            hVar.f10778y.b(0.35f);
                            this.Q = hVar;
                        }
                        this.Q.p();
                    } else {
                        float measuredHeight = getMeasuredHeight() + getBottom();
                        int i12 = (int) (measuredHeight / 1.75f);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<COUINotificationSnackBar, Float>) View.TRANSLATION_Y, measuredHeight);
                        objectAnimatorOfFloat.addListener(new c(0, this));
                        objectAnimatorOfFloat.setDuration(i12);
                        objectAnimatorOfFloat.setInterpolator(bVar);
                        objectAnimatorOfFloat.start();
                    }
                } else if (Math.abs(getTranslationX()) > getMeasuredWidth() / 8) {
                    translationX = getTranslationX();
                    measuredWidth = getMeasuredWidth() + ((this.M - getMeasuredWidth()) / 2);
                    f2 = measuredWidth;
                    int iAbs = (int) ((f2 - Math.abs(translationX)) / 1.75f);
                    if (translationX < 0.0f) {
                        f2 = -measuredWidth;
                    }
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<COUINotificationSnackBar, Float>) View.TRANSLATION_X, f2);
                    objectAnimatorOfFloat2.addListener(new c(0, this));
                    objectAnimatorOfFloat2.setDuration(iAbs);
                    objectAnimatorOfFloat2.setInterpolator(bVar);
                    objectAnimatorOfFloat2.start();
                } else {
                    if (this.P == null) {
                        h hVar2 = new h(this, g.f10756q, 0.0f);
                        hVar2.f10778y.a(0.0f);
                        hVar2.f10778y.b(0.35f);
                        this.P = hVar2;
                    }
                    this.P.p();
                }
            } else if (action == 2) {
                if (this.H == -1 && (i10 != 0 || i11 != 0)) {
                    this.H = Math.abs(i10) > Math.abs(i11) ? 1 : 2;
                }
                int i13 = this.H;
                if (i13 != -1) {
                    if (i13 == 1) {
                        setTranslationX(getTranslationX() + i10);
                    } else {
                        float translationY2 = getTranslationY() + i11;
                        int measuredWidth2 = getMeasuredWidth() / 8;
                        if (translationY2 < 0.0f) {
                            translationY2 = Math.max(-measuredWidth2, translationY2);
                        }
                        setTranslationY(translationY2);
                    }
                }
            } else if (action == 3) {
                i7 = this.H;
                bVar = S;
                if (i7 == 1) {
                    translationY = getTranslationY();
                    if (Math.abs(translationY) > getMeasuredWidth() / 8) {
                        if (this.Q == null) {
                            h hVar3 = new h(this, g.f10757r, 0.0f);
                            hVar3.f10778y.a(0.0f);
                            hVar3.f10778y.b(0.35f);
                            this.Q = hVar3;
                        }
                        this.Q.p();
                    } else {
                        if (this.Q == null) {
                            h hVar4 = new h(this, g.f10757r, 0.0f);
                            hVar4.f10778y.a(0.0f);
                            hVar4.f10778y.b(0.35f);
                            this.Q = hVar4;
                        }
                        this.Q.p();
                    }
                } else if (Math.abs(getTranslationX()) > getMeasuredWidth() / 8) {
                    translationX = getTranslationX();
                    measuredWidth = getMeasuredWidth() + ((this.M - getMeasuredWidth()) / 2);
                    f2 = measuredWidth;
                    int iAbs2 = (int) ((f2 - Math.abs(translationX)) / 1.75f);
                    if (translationX < 0.0f) {
                        f2 = -measuredWidth;
                    }
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, (Property<COUINotificationSnackBar, Float>) View.TRANSLATION_X, f2);
                    objectAnimatorOfFloat3.addListener(new c(0, this));
                    objectAnimatorOfFloat3.setDuration(iAbs2);
                    objectAnimatorOfFloat3.setInterpolator(bVar);
                    objectAnimatorOfFloat3.start();
                } else {
                    if (this.P == null) {
                        h hVar5 = new h(this, g.f10756q, 0.0f);
                        hVar5.f10778y.a(0.0f);
                        hVar5.f10778y.b(0.35f);
                        this.P = hVar5;
                    }
                    this.P.p();
                }
            }
        } else {
            this.H = -1;
        }
        this.I = rawX;
        this.J = rawY;
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setButtonClickListener(View.OnClickListener onClickListener) {
        this.N = onClickListener;
    }

    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        this.O = onClickListener;
    }

    public void setSubContent(String str) {
        if (this.G == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.G.setText(str);
        this.G.setVisibility(0);
    }

    public COUINotificationSnackBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
