package p4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.button.COUIButton;
import com.support.appcompat.R$attr;
import com.support.dialog.R$dimen;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final x3.b f8161q = new x3.b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y3.h f8163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final COUIButton f8164c;
    public final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8169i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8174o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8175p;

    public g(Context context) {
        super(context, null, 0, 0);
        this.f8165e = false;
        this.f8170k = true;
        this.f8172m = 0;
        this.f8162a = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_button_layout_space);
        this.f8163b = new y3.h(new q0.h());
        y3.i iVar = new y3.i(0.0f);
        iVar.b(0.15f);
        iVar.a(0.0f);
        y3.h hVar = this.f8163b;
        hVar.f10778y = iVar;
        hVar.j = 0.0f;
        hVar.f10771i = 1.0f;
        hVar.h(0.001f);
        this.f8163b.b(new com.coui.appcompat.panel.a(2, this));
        COUIButton cOUIButton = new COUIButton(getContext(), null, R$attr.couiButtonColorfulWhiteStyle);
        this.f8164c = cOUIButton;
        final int i7 = 0;
        cOUIButton.setOnClickListener(new View.OnClickListener(this) { // from class: p4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f8160b;

            {
                this.f8160b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        this.f8160b.f8164c.getAlpha();
                        break;
                    default:
                        g gVar = this.f8160b;
                        boolean z10 = gVar.f8170k;
                        int i10 = gVar.f8172m;
                        if (i10 != 1) {
                            if (i10 != 2) {
                                n nVar = gVar.d;
                                if (nVar.W >= nVar.f8182a0) {
                                    gVar.f8171l = gVar.f8167g - 2;
                                    break;
                                }
                            } else {
                                n nVar2 = gVar.d;
                                if (nVar2.f8182a0 <= nVar2.W) {
                                    gVar.f8171l = gVar.f8167g - 2;
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        n nVar = new n(getContext(), null, R$attr.couiButtonColorfulLargeStyle);
        nVar.f8183b0 = "";
        nVar.f8184c0 = "";
        this.d = nVar;
        final int i10 = 1;
        nVar.setOnClickListener(new View.OnClickListener(this) { // from class: p4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f8160b;

            {
                this.f8160b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        this.f8160b.f8164c.getAlpha();
                        break;
                    default:
                        g gVar = this.f8160b;
                        boolean z10 = gVar.f8170k;
                        int i11 = gVar.f8172m;
                        if (i11 != 1) {
                            if (i11 != 2) {
                                n nVar2 = gVar.d;
                                if (nVar2.W >= nVar2.f8182a0) {
                                    gVar.f8171l = gVar.f8167g - 2;
                                    break;
                                }
                            } else {
                                n nVar3 = gVar.d;
                                if (nVar3.f8182a0 <= nVar3.W) {
                                    gVar.f8171l = gVar.f8167g - 2;
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        if (!this.f8170k) {
            this.f8164c.setVisibility(8);
            addView(this.d);
        } else {
            this.f8164c.setVisibility(0);
            addView(this.f8164c);
            addView(this.d);
        }
    }

    public final void a(n nVar, boolean z10) {
        int paddingLeft;
        int i7;
        if (z10) {
            paddingLeft = getPaddingLeft();
            i7 = this.f8168h / 2;
        } else {
            int paddingLeft2 = getPaddingLeft();
            int i10 = this.f8168h;
            paddingLeft = paddingLeft2 + i10 + this.f8162a;
            i7 = i10 / 2;
        }
        int i11 = i7 + paddingLeft;
        float width = (this.f8175p * ((getWidth() / 2) - i11)) + i11;
        float f2 = nVar.getLayoutParams().width / 2.0f;
        int paddingTop = getPaddingTop();
        nVar.layout((int) (width - f2), paddingTop, (int) (width + f2), this.j + paddingTop);
    }

    public final void b(float f2) {
        float fMax = f2 > 0.5f ? Math.max(0.0f, Math.min(((0.85f - f2) * 1.0f) / 0.35f, 1.0f)) : 1.0f;
        float fMax2 = Math.max(0.0f, Math.min((f2 - 0.5f) / 0.5f, 1.0f));
        int i7 = this.f8171l;
        int i10 = this.f8167g;
        if (i7 == i10 - 1 && f2 < 1.0f) {
            n nVar = this.d;
            nVar.W = fMax2;
            nVar.f8182a0 = fMax;
        } else if (i7 == i10 - 2 && f2 > 0.0f) {
            n nVar2 = this.d;
            nVar2.W = fMax;
            nVar2.f8182a0 = fMax2;
        }
        n nVar3 = this.d;
        if (nVar3.f8182a0 == 1.0f) {
            nVar3.W = 0.0f;
        } else if (nVar3.W == 1.0f) {
            nVar3.f8182a0 = 0.0f;
        } else {
            nVar3.setText("");
        }
        this.d.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        COUIButton cOUIButton = this.f8164c;
        n nVar = this.d;
        int i13 = i11 - i7;
        int i14 = i12 - i10;
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z11 = getLayoutDirection() == 1;
        int paddingTop = (i14 - getPaddingTop()) - getPaddingBottom();
        this.f8168h = (((i13 - getPaddingLeft()) - getPaddingRight()) - this.f8162a) / 2;
        this.j = paddingTop;
        if (!this.f8170k) {
            if (nVar.getVisibility() == 0) {
                int width = getWidth() - getPaddingRight();
                int paddingLeft = getPaddingLeft();
                int paddingTop2 = getPaddingTop();
                nVar.layout(paddingLeft, paddingTop2, width, this.j + paddingTop2);
                return;
            }
            return;
        }
        if (!z11) {
            if (cOUIButton.getVisibility() == 0) {
                int paddingLeft2 = getPaddingLeft();
                int paddingTop3 = getPaddingTop();
                cOUIButton.layout(paddingLeft2, paddingTop3, this.f8168h + paddingLeft2, this.j + paddingTop3);
            }
            if (nVar.getVisibility() == 0) {
                a(nVar, false);
                return;
            }
            return;
        }
        if (cOUIButton.getVisibility() == 0) {
            int width2 = getWidth() - getPaddingRight();
            int i15 = width2 - this.f8168h;
            int paddingTop4 = getPaddingTop();
            cOUIButton.layout(i15, paddingTop4, width2, this.j + paddingTop4);
        }
        if (nVar.getVisibility() == 0) {
            a(nVar, true);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        int size = View.MeasureSpec.getSize(i7);
        this.f8168h = (((size - getPaddingLeft()) - getPaddingRight()) - this.f8162a) / 2;
        this.f8169i = (size - getPaddingLeft()) - getPaddingRight();
        if (!this.f8165e) {
            this.f8165e = true;
            if (this.f8164c.getVisibility() != 8) {
                this.f8164c.getLayoutParams().width = this.f8168h;
            }
            if (this.d.getVisibility() != 8) {
                this.d.getLayoutParams().width = this.f8168h;
            }
        }
        measureChildren(i7, i10);
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + Math.max(this.f8164c.getMeasuredHeight(), this.d.getMeasuredHeight()));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        if (i7 != i11) {
            if (this.f8175p == 0.0f && this.d.getLayoutParams().width != this.f8168h) {
                this.d.getLayoutParams().width = this.f8168h;
            }
            if (this.f8175p == 1.0f) {
                n nVar = this.d;
                if (nVar.f8182a0 != 1.0f || nVar.getLayoutParams().width == this.f8169i) {
                    return;
                }
                this.d.getLayoutParams().width = this.f8169i;
            }
        }
    }
}
