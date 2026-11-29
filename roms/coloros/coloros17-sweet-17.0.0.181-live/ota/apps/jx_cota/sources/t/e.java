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
import java.util.Iterator;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9188e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9189f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9190g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9191h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9192i = Float.NaN;
    public float j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9193k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9194l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9195m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9196n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f9197o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f9198p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f9199q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f9200r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f9201s = Float.NaN;

    public e() {
        this.d = new HashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // t.c
    public final void a(HashMap map) {
        for (String str : map.keySet()) {
            s.k kVar = (s.k) map.get(str);
            if (kVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    byte b10 = -1;
                    switch (str.hashCode()) {
                        case -1249320806:
                            if (str.equals("rotationX")) {
                                b10 = 0;
                            }
                            break;
                        case -1249320805:
                            if (str.equals("rotationY")) {
                                b10 = 1;
                            }
                            break;
                        case -1225497657:
                            if (str.equals("translationX")) {
                                b10 = 2;
                            }
                            break;
                        case -1225497656:
                            if (str.equals("translationY")) {
                                b10 = 3;
                            }
                            break;
                        case -1225497655:
                            if (str.equals("translationZ")) {
                                b10 = 4;
                            }
                            break;
                        case -1001078227:
                            if (str.equals("progress")) {
                                b10 = 5;
                            }
                            break;
                        case -908189618:
                            if (str.equals("scaleX")) {
                                b10 = 6;
                            }
                            break;
                        case -908189617:
                            if (str.equals("scaleY")) {
                                b10 = 7;
                            }
                            break;
                        case -760884510:
                            if (str.equals("transformPivotX")) {
                                b10 = 8;
                            }
                            break;
                        case -760884509:
                            if (str.equals("transformPivotY")) {
                                b10 = 9;
                            }
                            break;
                        case -40300674:
                            if (str.equals("rotation")) {
                                b10 = 10;
                            }
                            break;
                        case -4379043:
                            if (str.equals("elevation")) {
                                b10 = ConstantPoolEntry.CP_InterfaceMethodref;
                            }
                            break;
                        case 37232917:
                            if (str.equals("transitionPathRotate")) {
                                b10 = ConstantPoolEntry.CP_NameAndType;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                b10 = 13;
                            }
                            break;
                    }
                    switch (b10) {
                        case 0:
                            if (!Float.isNaN(this.f9192i)) {
                                kVar.b(this.f9192i, this.f9154a);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.j)) {
                                kVar.b(this.j, this.f9154a);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.f9198p)) {
                                kVar.b(this.f9198p, this.f9154a);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.f9199q)) {
                                kVar.b(this.f9199q, this.f9154a);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.f9200r)) {
                                kVar.b(this.f9200r, this.f9154a);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.f9201s)) {
                                kVar.b(this.f9201s, this.f9154a);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.f9196n)) {
                                kVar.b(this.f9196n, this.f9154a);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.f9197o)) {
                                kVar.b(this.f9197o, this.f9154a);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.f9192i)) {
                                kVar.b(this.f9193k, this.f9154a);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.j)) {
                                kVar.b(this.f9194l, this.f9154a);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.f9191h)) {
                                kVar.b(this.f9191h, this.f9154a);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.f9190g)) {
                                kVar.b(this.f9190g, this.f9154a);
                            }
                            break;
                        case 12:
                            if (!Float.isNaN(this.f9195m)) {
                                kVar.b(this.f9195m, this.f9154a);
                            }
                            break;
                        case 13:
                            if (!Float.isNaN(this.f9189f)) {
                                kVar.b(this.f9189f, this.f9154a);
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.d.get(str.substring(7));
                    if (aVar != null) {
                        ((s.h) kVar).f8731f.append(this.f9154a, aVar);
                    }
                }
            }
        }
    }

    @Override // t.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c clone() {
        e eVar = new e();
        eVar.f9154a = this.f9154a;
        eVar.f9155b = this.f9155b;
        eVar.f9156c = this.f9156c;
        eVar.d = this.d;
        eVar.f9188e = this.f9188e;
        eVar.f9189f = this.f9189f;
        eVar.f9190g = this.f9190g;
        eVar.f9191h = this.f9191h;
        eVar.f9192i = this.f9192i;
        eVar.j = this.j;
        eVar.f9193k = this.f9193k;
        eVar.f9194l = this.f9194l;
        eVar.f9195m = this.f9195m;
        eVar.f9196n = this.f9196n;
        eVar.f9197o = this.f9197o;
        eVar.f9198p = this.f9198p;
        eVar.f9199q = this.f9199q;
        eVar.f9200r = this.f9200r;
        eVar.f9201s = this.f9201s;
        return eVar;
    }

    @Override // t.c
    public final void c(HashSet hashSet) {
        if (!Float.isNaN(this.f9189f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f9190g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f9191h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f9192i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f9193k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f9194l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f9198p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f9199q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f9200r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f9195m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f9196n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f9197o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f9201s)) {
            hashSet.add("progress");
        }
        if (this.d.size() > 0) {
            Iterator it = this.d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // t.c
    public final void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.KeyAttribute);
        SparseIntArray sparseIntArray = d.f9168a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            SparseIntArray sparseIntArray2 = d.f9168a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f9189f = typedArrayObtainStyledAttributes.getFloat(index, this.f9189f);
                    break;
                case 2:
                    this.f9190g = typedArrayObtainStyledAttributes.getDimension(index, this.f9190g);
                    break;
                case 3:
                case 11:
                default:
                    Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
                case 4:
                    this.f9191h = typedArrayObtainStyledAttributes.getFloat(index, this.f9191h);
                    break;
                case 5:
                    this.f9192i = typedArrayObtainStyledAttributes.getFloat(index, this.f9192i);
                    break;
                case 6:
                    this.j = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                    break;
                case 7:
                    this.f9196n = typedArrayObtainStyledAttributes.getFloat(index, this.f9196n);
                    break;
                case 8:
                    this.f9195m = typedArrayObtainStyledAttributes.getFloat(index, this.f9195m);
                    break;
                case 9:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 10:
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
                case 12:
                    this.f9154a = typedArrayObtainStyledAttributes.getInt(index, this.f9154a);
                    break;
                case 13:
                    this.f9188e = typedArrayObtainStyledAttributes.getInteger(index, this.f9188e);
                    break;
                case 14:
                    this.f9197o = typedArrayObtainStyledAttributes.getFloat(index, this.f9197o);
                    break;
                case 15:
                    this.f9198p = typedArrayObtainStyledAttributes.getDimension(index, this.f9198p);
                    break;
                case 16:
                    this.f9199q = typedArrayObtainStyledAttributes.getDimension(index, this.f9199q);
                    break;
                case 17:
                    this.f9200r = typedArrayObtainStyledAttributes.getDimension(index, this.f9200r);
                    break;
                case 18:
                    this.f9201s = typedArrayObtainStyledAttributes.getFloat(index, this.f9201s);
                    break;
                case 19:
                    this.f9193k = typedArrayObtainStyledAttributes.getDimension(index, this.f9193k);
                    break;
                case 20:
                    this.f9194l = typedArrayObtainStyledAttributes.getDimension(index, this.f9194l);
                    break;
            }
        }
    }

    @Override // t.c
    public final void e(HashMap map) {
        if (this.f9188e == -1) {
            return;
        }
        if (!Float.isNaN(this.f9189f)) {
            map.put("alpha", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9190g)) {
            map.put("elevation", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9191h)) {
            map.put("rotation", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9192i)) {
            map.put("rotationX", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.j)) {
            map.put("rotationY", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9193k)) {
            map.put("transformPivotX", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9194l)) {
            map.put("transformPivotY", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9198p)) {
            map.put("translationX", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9199q)) {
            map.put("translationY", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9200r)) {
            map.put("translationZ", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9195m)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9196n)) {
            map.put("scaleX", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9197o)) {
            map.put("scaleY", Integer.valueOf(this.f9188e));
        }
        if (!Float.isNaN(this.f9201s)) {
            map.put("progress", Integer.valueOf(this.f9188e));
        }
        if (this.d.size() > 0) {
            Iterator it = this.d.keySet().iterator();
            while (it.hasNext()) {
                map.put(okio.a.k("CUSTOM,", (String) it.next()), Integer.valueOf(this.f9188e));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void g(Object obj, String str) {
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals("motionProgress")) {
                    b10 = 0;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    b10 = 1;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    b10 = 2;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b10 = 3;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b10 = 4;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b10 = 5;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b10 = 6;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b10 = 7;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b10 = 8;
                }
                break;
            case -760884510:
                if (str.equals("transformPivotX")) {
                    b10 = 9;
                }
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    b10 = 10;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b10 = ConstantPoolEntry.CP_InterfaceMethodref;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = ConstantPoolEntry.CP_NameAndType;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b10 = 13;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = 14;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    b10 = 15;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    b10 = 16;
                }
                break;
        }
        switch (b10) {
            case 0:
                this.f9201s = c.f((Number) obj);
                break;
            case 1:
                obj.toString();
                break;
            case 2:
                this.f9192i = c.f((Number) obj);
                break;
            case 3:
                this.j = c.f((Number) obj);
                break;
            case 4:
                this.f9198p = c.f((Number) obj);
                break;
            case 5:
                this.f9199q = c.f((Number) obj);
                break;
            case 6:
                this.f9200r = c.f((Number) obj);
                break;
            case 7:
                this.f9196n = c.f((Number) obj);
                break;
            case 8:
                this.f9197o = c.f((Number) obj);
                break;
            case 9:
                this.f9193k = c.f((Number) obj);
                break;
            case 10:
                this.f9194l = c.f((Number) obj);
                break;
            case 11:
                this.f9191h = c.f((Number) obj);
                break;
            case 12:
                this.f9190g = c.f((Number) obj);
                break;
            case 13:
                this.f9195m = c.f((Number) obj);
                break;
            case 14:
                this.f9189f = c.f((Number) obj);
                break;
            case 15:
                Number number = (Number) obj;
                this.f9188e = number instanceof Integer ? ((Integer) number).intValue() : Integer.parseInt(number.toString());
                break;
            case 16:
                if (!(obj instanceof Boolean)) {
                    Boolean.parseBoolean(obj.toString());
                    break;
                }
                break;
        }
    }
}
