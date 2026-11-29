package t;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9205e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9206f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9207g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9208h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9209i = Float.NaN;
    public float j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9210k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9211l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9212m = 0;

    @Override // t.c
    public final void a(HashMap map) {
        throw null;
    }

    @Override // t.c
    /* JADX INFO: renamed from: b */
    public final c clone() {
        i iVar = new i();
        iVar.f9154a = this.f9154a;
        iVar.f9155b = this.f9155b;
        iVar.f9156c = this.f9156c;
        iVar.d = this.d;
        iVar.f9206f = this.f9206f;
        iVar.f9207g = this.f9207g;
        iVar.f9208h = this.f9208h;
        iVar.f9209i = this.f9209i;
        iVar.j = Float.NaN;
        iVar.f9210k = this.f9210k;
        iVar.f9211l = this.f9211l;
        return iVar;
    }

    @Override // t.c
    public final void c(HashSet hashSet) {
    }

    @Override // t.c
    public final void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.KeyPosition);
        SparseIntArray sparseIntArray = h.f9204a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            SparseIntArray sparseIntArray2 = h.f9204a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (MotionLayout.f963p0) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f9155b);
                        this.f9155b = resourceId;
                        if (resourceId == -1) {
                            this.f9156c = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f9156c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f9155b = typedArrayObtainStyledAttributes.getResourceId(index, this.f9155b);
                    }
                    break;
                case 2:
                    this.f9154a = typedArrayObtainStyledAttributes.getInt(index, this.f9154a);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f9206f = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f9206f = o.e.d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f9205e = typedArrayObtainStyledAttributes.getInteger(index, this.f9205e);
                    break;
                case 5:
                    this.f9208h = typedArrayObtainStyledAttributes.getInt(index, this.f9208h);
                    break;
                case 6:
                    this.f9210k = typedArrayObtainStyledAttributes.getFloat(index, this.f9210k);
                    break;
                case 7:
                    this.f9211l = typedArrayObtainStyledAttributes.getFloat(index, this.f9211l);
                    break;
                case 8:
                    float f2 = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                    this.f9209i = f2;
                    this.j = f2;
                    break;
                case 9:
                    this.f9212m = typedArrayObtainStyledAttributes.getInt(index, this.f9212m);
                    break;
                case 10:
                    this.f9207g = typedArrayObtainStyledAttributes.getInt(index, this.f9207g);
                    break;
                case 11:
                    this.f9209i = typedArrayObtainStyledAttributes.getFloat(index, this.f9209i);
                    break;
                case 12:
                    this.j = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                    break;
                default:
                    Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
            }
        }
        if (this.f9154a == -1) {
            Log.e("KeyPosition", "no frame position");
        }
    }

    public final void g(Object obj, String str) {
        switch (str) {
            case "transitionEasing":
                this.f9206f = obj.toString();
                break;
            case "percentWidth":
                this.f9209i = c.f((Number) obj);
                break;
            case "percentHeight":
                this.j = c.f((Number) obj);
                break;
            case "drawPath":
                Number number = (Number) obj;
                this.f9208h = number instanceof Integer ? ((Integer) number).intValue() : Integer.parseInt(number.toString());
                break;
            case "sizePercent":
                float f2 = c.f((Number) obj);
                this.f9209i = f2;
                this.j = f2;
                break;
            case "percentX":
                this.f9210k = c.f((Number) obj);
                break;
            case "percentY":
                this.f9211l = c.f((Number) obj);
                break;
        }
    }
}
