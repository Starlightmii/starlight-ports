package r8;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.SparseArray;
import android.util.Xml;
import androidx.constraintlayout.widget.R$styleable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements l3.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile m0 f8579c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8581b;

    public m0(v1.m mVar) {
        this.f8581b = (String) mVar.f9792b;
        this.f8580a = mVar.f9791a;
    }

    public static m0 c() {
        if (f8579c == null) {
            synchronized (m0.class) {
                try {
                    if (f8579c == null) {
                        m0 m0Var = new m0();
                        m0Var.f8581b = new Handler(Looper.getMainLooper());
                        m0Var.f8580a = -1;
                        f8579c = m0Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8579c;
    }

    @Override // l3.a
    public z2.z a(z2.z zVar, x2.i iVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) zVar.get()).compress((Bitmap.CompressFormat) this.f8581b, this.f8580a, byteArrayOutputStream);
        zVar.d();
        return new g3.a0(byteArrayOutputStream.toByteArray());
    }

    public void b(Context context) {
        for (n9.a aVar : ((ArrayMap) this.f8581b).values()) {
            androidx.appcompat.widget.e0 e0Var = new androidx.appcompat.widget.e0(context);
            e0Var.f716e = "";
            e0Var.f717f = "001";
            e0Var.f718g = "chatty_event";
            e0Var.f("21000");
            e0Var.a("logTag", (String) e0Var.f717f);
            e0Var.a("eventID", (String) e0Var.f718g);
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("app_id", String.valueOf(aVar.f7349a));
            arrayMap.put("log_tag", aVar.f7350b);
            arrayMap.put("event_id", aVar.f7351c);
            arrayMap.put("times", String.valueOf(aVar.d));
            e0Var.g(arrayMap);
            l9.d.f7069a.f(context, e0Var);
        }
        this.f8580a = 0;
        ((ArrayMap) this.f8581b).clear();
        int i7 = n9.g.d;
        n9.g gVar = n9.f.f7359a;
        synchronized (gVar) {
            try {
                Handler handler = gVar.f7362c;
                if (handler != null) {
                    handler.removeMessages(1);
                } else {
                    gVar.f7361b.remove(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(int i7) {
        float f2 = -1;
        SparseArray sparseArray = (SparseArray) this.f8581b;
        int i10 = 0;
        if (-1 == i7) {
            androidx.constraintlayout.widget.s sVar = i7 == -1 ? (androidx.constraintlayout.widget.s) sparseArray.valueAt(0) : (androidx.constraintlayout.widget.s) sparseArray.get(-1);
            if (sVar != null) {
                while (true) {
                    ArrayList arrayList = sVar.f1226b;
                    if (i10 >= arrayList.size()) {
                        i10 = -1;
                        break;
                    }
                    if (((androidx.constraintlayout.widget.t) arrayList.get(i10)).a(f2, f2)) {
                        break;
                    }
                    i10++;
                }
                if (-1 != i10) {
                    return i10 == -1 ? sVar.f1227c : ((androidx.constraintlayout.widget.t) sVar.f1226b.get(i10)).f1231e;
                }
            }
        } else {
            androidx.constraintlayout.widget.s sVar2 = (androidx.constraintlayout.widget.s) sparseArray.get(i7);
            if (sVar2 != null) {
                while (true) {
                    ArrayList arrayList2 = sVar2.f1226b;
                    if (i10 >= arrayList2.size()) {
                        i10 = -1;
                        break;
                    }
                    if (((androidx.constraintlayout.widget.t) arrayList2.get(i10)).a(f2, f2)) {
                        break;
                    }
                    i10++;
                }
                return i10 == -1 ? sVar2.f1227c : ((androidx.constraintlayout.widget.t) sVar2.f1226b.get(i10)).f1231e;
            }
        }
        return -1;
    }

    public m0(int i7) {
        switch (i7) {
            case 4:
                this.f8581b = new ArrayMap();
                break;
            default:
                this.f8581b = Bitmap.CompressFormat.JPEG;
                this.f8580a = 100;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public m0(Context context, XmlResourceParser xmlResourceParser) {
        this.f8580a = -1;
        this.f8581b = new SparseArray();
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.StateSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.StateSet_defaultState) {
                this.f8580a = typedArrayObtainStyledAttributes.getResourceId(index, this.f8580a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlResourceParser.getEventType();
            androidx.constraintlayout.widget.s sVar = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType != 2) {
                    if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b10 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 2) {
                        sVar = new androidx.constraintlayout.widget.s(context, xmlResourceParser);
                        ((SparseArray) this.f8581b).put(sVar.f1225a, sVar);
                    } else if (b10 == 3) {
                        androidx.constraintlayout.widget.t tVar = new androidx.constraintlayout.widget.t(context, xmlResourceParser);
                        if (sVar != null) {
                            sVar.f1226b.add(tVar);
                        }
                    }
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public m0(int i7, f0.h[] hVarArr) {
        this.f8580a = i7;
        this.f8581b = hVarArr;
    }
}
