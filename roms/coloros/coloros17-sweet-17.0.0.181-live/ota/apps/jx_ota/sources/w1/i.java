package w1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.coui.appcompat.anim.ability.r;
import com.coui.appcompat.button.COUIButton;
import com.support.appcompat.R$attr;
import com.support.dialog.R$dimen;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends ViewGroup {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.coui.appcompat.animation.b f13497w = new com.coui.appcompat.animation.b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1.i f13499b;
    public final COUIButton c;
    public final m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13505j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f13506p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13508s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f13509t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f13510u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f13511v;

    public i(Context context) {
        super(context, null, 0, 0);
        this.f13500e = false;
        this.f13506p = true;
        this.f13508s = 0;
        this.f13498a = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_button_layout_space);
        this.f13499b = new g1.i(new androidx.dynamicanimation.animation.h());
        g1.j jVar = new g1.j(0.0f);
        jVar.b(0.15f);
        jVar.a(0.0f);
        g1.i iVar = this.f13499b;
        iVar.x = jVar;
        iVar.f9044k = 0.0f;
        iVar.f9043j = 1.0f;
        iVar.h(0.001f);
        this.f13499b.b(new r(this, 2));
        COUIButton cOUIButton = new COUIButton(getContext(), null, R$attr.couiButtonColorfulWhiteStyle);
        this.c = cOUIButton;
        cOUIButton.setButtonType(COUIButton.ButtonType.SECONDARY);
        this.c.setIsDrawableMaterialEffect(true);
        final int i9 = 0;
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: w1.h

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f13496b;

            {
                this.f13496b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i9) {
                    case 0:
                        this.f13496b.c.getAlpha();
                        break;
                    default:
                        i iVar2 = this.f13496b;
                        boolean z10 = iVar2.f13506p;
                        int i10 = iVar2.f13508s;
                        if (i10 != 1) {
                            if (i10 != 2) {
                                m mVar = iVar2.d;
                                if (mVar.f13515i0 >= mVar.f13516j0) {
                                    iVar2.f13507r = iVar2.f13502g - 2;
                                    break;
                                }
                            } else {
                                m mVar2 = iVar2.d;
                                if (mVar2.f13516j0 <= mVar2.f13515i0) {
                                    iVar2.f13507r = iVar2.f13502g - 2;
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        m mVar = new m(getContext(), null, R$attr.couiButtonColorfulLargeStyle);
        mVar.f13517k0 = "";
        mVar.f13518l0 = "";
        this.d = mVar;
        mVar.setButtonType(COUIButton.ButtonType.PRIMARY);
        this.d.setIsDrawableMaterialEffect(true);
        final int i10 = 1;
        this.d.setOnClickListener(new View.OnClickListener(this) { // from class: w1.h

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f13496b;

            {
                this.f13496b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        this.f13496b.c.getAlpha();
                        break;
                    default:
                        i iVar2 = this.f13496b;
                        boolean z10 = iVar2.f13506p;
                        int i11 = iVar2.f13508s;
                        if (i11 != 1) {
                            if (i11 != 2) {
                                m mVar2 = iVar2.d;
                                if (mVar2.f13515i0 >= mVar2.f13516j0) {
                                    iVar2.f13507r = iVar2.f13502g - 2;
                                    break;
                                }
                            } else {
                                m mVar3 = iVar2.d;
                                if (mVar3.f13516j0 <= mVar3.f13515i0) {
                                    iVar2.f13507r = iVar2.f13502g - 2;
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        if (!this.f13506p) {
            this.c.setVisibility(8);
            addView(this.d);
        } else {
            this.c.setVisibility(0);
            addView(this.c);
            addView(this.d);
        }
    }

    public final void a(m mVar, boolean z10) {
        int paddingLeft;
        int i9;
        if (z10) {
            paddingLeft = getPaddingLeft();
            i9 = this.f13503h / 2;
        } else {
            int paddingLeft2 = getPaddingLeft();
            int i10 = this.f13503h;
            paddingLeft = paddingLeft2 + i10 + this.f13498a;
            i9 = i10 / 2;
        }
        int i11 = i9 + paddingLeft;
        float width = (this.f13511v * ((getWidth() / 2) - i11)) + i11;
        float f3 = mVar.getLayoutParams().width / 2.0f;
        int paddingTop = getPaddingTop();
        mVar.layout((int) (width - f3), paddingTop, (int) (width + f3), this.f13505j + paddingTop);
    }

    public final void b(float f3) {
        float fMax = f3 > 0.5f ? Math.max(0.0f, Math.min(((0.85f - f3) * 1.0f) / 0.35f, 1.0f)) : 1.0f;
        float fMax2 = Math.max(0.0f, Math.min((f3 - 0.5f) / 0.5f, 1.0f));
        int i9 = this.f13507r;
        int i10 = this.f13502g;
        if (i9 == i10 - 1 && f3 < 1.0f) {
            m mVar = this.d;
            mVar.f13515i0 = fMax2;
            mVar.f13516j0 = fMax;
        } else if (i9 == i10 - 2 && f3 > 0.0f) {
            m mVar2 = this.d;
            mVar2.f13515i0 = fMax;
            mVar2.f13516j0 = fMax2;
        }
        m mVar3 = this.d;
        if (mVar3.f13516j0 == 1.0f) {
            mVar3.f13515i0 = 0.0f;
        } else if (mVar3.f13515i0 == 1.0f) {
            mVar3.f13516j0 = 0.0f;
        } else {
            mVar3.setText("");
        }
        this.d.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        COUIButton cOUIButton = this.c;
        m mVar = this.d;
        int i13 = i11 - i9;
        int i14 = i12 - i10;
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z11 = f0.d(this) == 1;
        int paddingTop = (i14 - getPaddingTop()) - getPaddingBottom();
        this.f13503h = (((i13 - getPaddingLeft()) - getPaddingRight()) - this.f13498a) / 2;
        this.f13505j = paddingTop;
        if (!this.f13506p) {
            if (mVar.getVisibility() == 0) {
                int width = getWidth() - getPaddingRight();
                int paddingLeft = getPaddingLeft();
                int paddingTop2 = getPaddingTop();
                mVar.layout(paddingLeft, paddingTop2, width, this.f13505j + paddingTop2);
                return;
            }
            return;
        }
        if (!z11) {
            if (cOUIButton.getVisibility() == 0) {
                int paddingLeft2 = getPaddingLeft();
                int paddingTop3 = getPaddingTop();
                cOUIButton.layout(paddingLeft2, paddingTop3, this.f13503h + paddingLeft2, this.f13505j + paddingTop3);
            }
            if (mVar.getVisibility() == 0) {
                a(mVar, false);
                return;
            }
            return;
        }
        if (cOUIButton.getVisibility() == 0) {
            int width2 = getWidth() - getPaddingRight();
            int i15 = width2 - this.f13503h;
            int paddingTop4 = getPaddingTop();
            cOUIButton.layout(i15, paddingTop4, width2, this.f13505j + paddingTop4);
        }
        if (mVar.getVisibility() == 0) {
            a(mVar, true);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int size = View.MeasureSpec.getSize(i9);
        this.f13503h = (((size - getPaddingLeft()) - getPaddingRight()) - this.f13498a) / 2;
        this.f13504i = (size - getPaddingLeft()) - getPaddingRight();
        if (!this.f13500e) {
            this.f13500e = true;
            if (this.c.getVisibility() != 8) {
                this.c.getLayoutParams().width = this.f13503h;
            }
            if (this.d.getVisibility() != 8) {
                this.d.getLayoutParams().width = this.f13503h;
            }
        }
        measureChildren(i9, i10);
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + Math.max(this.c.getMeasuredHeight(), this.d.getMeasuredHeight()));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        if (i9 != i11) {
            if (this.f13511v == 0.0f && this.d.getLayoutParams().width != this.f13503h) {
                this.d.getLayoutParams().width = this.f13503h;
            }
            if (this.f13511v == 1.0f) {
                m mVar = this.d;
                if (mVar.f13516j0 != 1.0f || mVar.getLayoutParams().width == this.f13504i) {
                    return;
                }
                this.d.getLayoutParams().width = this.f13504i;
            }
        }
    }
}
