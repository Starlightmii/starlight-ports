package com.oplus.systemui.plugins.r8;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0108d implements InterfaceC0622vc, InterfaceC0566tc, Qa {
    public int b;
    public final Object c;

    public /* synthetic */ C0108d(int i, Object obj) {
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public DialogC0610v0 a() {
        C0498r0 c0498r0 = (C0498r0) this.c;
        DialogC0610v0 dialogC0610v0 = new DialogC0610v0(c0498r0.a, this.b);
        View view = c0498r0.e;
        C0582u0 c0582u0 = dialogC0610v0.f;
        if (view != null) {
            c0582u0.n = view;
        } else {
            CharSequence charSequence = c0498r0.d;
            if (charSequence != null) {
                c0582u0.d = charSequence;
                TextView textView = c0582u0.l;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c0498r0.c;
            if (drawable != null) {
                c0582u0.j = drawable;
                ImageView imageView = c0582u0.k;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c0582u0.k.setImageDrawable(drawable);
                }
            }
        }
        if (c0498r0.g != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c0498r0.b.inflate(c0582u0.r, (ViewGroup) null);
            int i = c0498r0.i ? c0582u0.s : c0582u0.t;
            Object obj = c0498r0.g;
            ?? c0554t0 = obj;
            if (obj == null) {
                c0554t0 = new C0554t0(c0498r0.a, i, R.id.text1, null);
            }
            c0582u0.o = c0554t0;
            c0582u0.p = c0498r0.j;
            if (c0498r0.h != null) {
                alertController$RecycleListView.setOnItemClickListener(new C0471q0(c0498r0, c0582u0));
            }
            if (c0498r0.i) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c0582u0.e = alertController$RecycleListView;
        }
        dialogC0610v0.setCancelable(true);
        dialogC0610v0.setCanceledOnTouchOutside(true);
        dialogC0610v0.setOnCancelListener(null);
        dialogC0610v0.setOnDismissListener(null);
        DialogInterfaceOnKeyListenerC0097cg dialogInterfaceOnKeyListenerC0097cg = c0498r0.f;
        if (dialogInterfaceOnKeyListenerC0097cg != null) {
            dialogC0610v0.setOnKeyListener(dialogInterfaceOnKeyListenerC0097cg);
        }
        return dialogC0610v0;
    }

    public void b(Canvas canvas, C0241hl state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.K) {
            Intrinsics.checkNotNullParameter(state, "state");
            float f = state.G;
            float f2 = state.t;
            float f3 = f - f2;
            float f4 = f + f2;
            float f5 = state.F;
            float f6 = f5 - f2;
            float f7 = f5 + f2;
            com.coui.appcompat.seekbar.core.b bVar = state.U;
            int i = state.x;
            Paint paint = (Paint) this.c;
            if (i > 0 && bVar != null && bVar.isEnabled()) {
                paint.setStyle(Paint.Style.FILL);
                paint.setShadowLayer(state.x, 0.0f, state.w, state.m);
            }
            paint.setColor(this.b);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRoundRect(f3, f6, f4, f7, f2, f2, paint);
            if (state.x <= 0 || bVar == null || !bVar.isEnabled()) {
                return;
            }
            paint.clearShadowLayer();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void c(C0142e6 c0142e6, String str, Float f, int i) {
        AbstractC0594uc.J(this, str, f);
    }

    public void d() {
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleVisEx", "reset", null, 8);
        this.b = -1;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void f(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C0248i0 c0248i0 = (C0248i0) this.c;
        Object[] value2 = {Integer.valueOf(this.b), key, value};
        switch (c0248i0.b) {
            case 1:
                Intrinsics.checkNotNullParameter(value2, "value");
                Object obj = value2[2];
                boolean z = obj instanceof Float;
                COERenderer cOERenderer = (COERenderer) c0248i0.c;
                if (z || (obj instanceof Integer)) {
                    Object obj2 = value2[0];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) obj2).intValue();
                    Object obj3 = value2[1];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    cOERenderer.setParameter(iIntValue, (String) obj3, true, cOERenderer.getLayerIndex(), value2[2]);
                } else if (obj instanceof float[]) {
                    Object obj4 = value2[0];
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = ((Integer) obj4).intValue();
                    Object obj5 = value2[1];
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj5;
                    int layerIndex = cOERenderer.getLayerIndex();
                    Object obj6 = value2[2];
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.FloatArray");
                    float[] fArr = (float[]) obj6;
                    Intrinsics.checkNotNullParameter(fArr, "<this>");
                    int length = fArr.length;
                    Float[] fArr2 = new Float[length];
                    int length2 = fArr.length;
                    for (int i = 0; i < length2; i++) {
                        fArr2[i] = Float.valueOf(fArr[i]);
                    }
                    cOERenderer.setParameter(iIntValue2, str, true, layerIndex, Arrays.copyOf(fArr2, length));
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(value2, "value");
                Object obj7 = value2[2];
                boolean z2 = obj7 instanceof Float;
                com.oplus.vfxsdk.rsview.a aVar = (com.oplus.vfxsdk.rsview.a) c0248i0.c;
                if (z2 || (obj7 instanceof Integer)) {
                    Object obj8 = value2[1];
                    Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
                    aVar.j((String) obj8, value2[2]);
                } else if (obj7 instanceof float[]) {
                    Object obj9 = value2[1];
                    Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) obj9;
                    Object obj10 = value2[2];
                    Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.FloatArray");
                    float[] fArr3 = (float[]) obj10;
                    Intrinsics.checkNotNullParameter(fArr3, "<this>");
                    int length3 = fArr3.length;
                    Float[] fArr4 = new Float[length3];
                    int length4 = fArr3.length;
                    for (int i2 = 0; i2 < length4; i2++) {
                        fArr4[i2] = Float.valueOf(fArr3[i2]);
                    }
                    aVar.j(str2, Arrays.copyOf(fArr4, length3));
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public Object l(Ra ra, Continuation continuation) {
        Object objL = ((C0294jj) this.c).l(new com.oplus.systemui.plugins.shared.template.page.viewmodel.w(ra, this.b), continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
    }

    public C0108d(com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.l visChangeListener) {
        Intrinsics.checkNotNullParameter(visChangeListener, "visChangeListener");
        this.c = visChangeListener;
    }

    public C0108d(int i) {
        switch (i) {
            case 4:
                this.b = 0;
                this.c = new Rect();
                break;
            default:
                this.c = new Paint(1);
                AbstractC0586u4.d("IntentThumbRenderer", "IntentThumbRenderer created");
                break;
        }
    }

    public C0108d(Context context) {
        int iG = DialogC0610v0.g(context, 0);
        this.c = new C0498r0(new ContextThemeWrapper(context, DialogC0610v0.g(context, iG)));
        this.b = iG;
    }

    public C0108d(int i, C0342lb[] c0342lbArr) {
        this.b = i;
        this.c = c0342lbArr;
    }
}
