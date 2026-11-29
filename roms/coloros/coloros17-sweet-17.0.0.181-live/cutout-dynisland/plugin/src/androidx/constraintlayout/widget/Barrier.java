package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.oplus.systemui.plugins.r8.AbstractC0533s7;
import com.oplus.systemui.plugins.r8.E7;
import com.oplus.systemui.plugins.r8.P2;
import com.oplus.systemui.plugins.r8.Yi;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends AbstractC0533s7 {
    public int h;
    public int i;
    public P2 j;

    public Barrier(Context context) {
        super(context);
        this.b = new int[32];
        this.g = new HashMap();
        this.d = context;
        e(null);
        super.setVisibility(8);
    }

    public final void e(AttributeSet attributeSet) {
        int[] iArr = Yi.b;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, iArr);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 19) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f = string;
                    setIds(string);
                }
            }
        }
        P2 p2 = new P2();
        p2.d0 = new E7[4];
        p2.e0 = 0;
        p2.f0 = 0;
        p2.g0 = true;
        p2.h0 = 0;
        this.j = p2;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, iArr);
            int indexCount2 = typedArrayObtainStyledAttributes2.getIndexCount();
            for (int i2 = 0; i2 < indexCount2; i2++) {
                int index2 = typedArrayObtainStyledAttributes2.getIndex(i2);
                if (index2 == 15) {
                    setType(typedArrayObtainStyledAttributes2.getInt(index2, 0));
                } else if (index2 == 14) {
                    this.j.g0 = typedArrayObtainStyledAttributes2.getBoolean(index2, true);
                } else if (index2 == 16) {
                    this.j.h0 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                }
            }
        }
        this.e = this.j;
        d();
    }

    public int getMargin() {
        return this.j.h0;
    }

    public int getType() {
        return this.h;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.j.g0 = z;
    }

    public void setDpMargin(int i) {
        this.j.h0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.j.h0 = i;
    }

    public void setType(int i) {
        this.h = i;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new int[32];
        this.g = new HashMap();
        this.d = context;
        e(attributeSet);
        super.setVisibility(8);
    }
}
