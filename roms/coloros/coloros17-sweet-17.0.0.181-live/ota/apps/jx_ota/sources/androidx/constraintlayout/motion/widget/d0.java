package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.R$id;
import androidx.constraintlayout.widget.R$styleable;
import com.heytap.msp.okipc.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MotionLayout f990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.app.i f991b;
    public c0 c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0 f992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray f994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseIntArray f996i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f997j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f998k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MotionEvent f999l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1000m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public w f1001n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1002o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1003p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1004q;

    public d0(Context context, MotionLayout motionLayout, int i9) {
        c0 c0Var = null;
        this.f991b = null;
        this.c = null;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f992e = null;
        this.f993f = new ArrayList();
        this.f994g = new SparseArray();
        this.f995h = new HashMap();
        this.f996i = new SparseIntArray();
        this.f997j = 400;
        this.f998k = 0;
        this.f1000m = false;
        this.f990a = motionLayout;
        XmlResourceParser xml = context.getResources().getXml(i9);
        try {
            int eventType = xml.getEventType();
            while (true) {
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        String name = xml.getName();
                        switch (name) {
                            case "MotionScene":
                                i(context, xml);
                                break;
                            case "Transition":
                                c0Var = new c0(this, context, xml);
                                arrayList.add(c0Var);
                                if (this.c == null && !c0Var.f974b) {
                                    this.c = c0Var;
                                    p0 p0Var = c0Var.f982l;
                                    if (p0Var != null) {
                                        p0Var.b(this.f1002o);
                                    }
                                }
                                if (!c0Var.f974b) {
                                    break;
                                } else {
                                    if (c0Var.c == -1) {
                                        this.f992e = c0Var;
                                    } else {
                                        this.f993f.add(c0Var);
                                    }
                                    arrayList.remove(c0Var);
                                    break;
                                }
                                break;
                            case "OnSwipe":
                                if (c0Var == null) {
                                    Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i9) + ".xml:" + xml.getLineNumber() + ")");
                                }
                                c0Var.f982l = new p0(context, this.f990a, xml);
                                break;
                            case "OnClick":
                                c0Var.getClass();
                                c0Var.f983m.add(new b0(context, c0Var, xml));
                                break;
                            case "StateSet":
                                this.f991b = new androidx.appcompat.app.i(context, xml);
                                break;
                            case "ConstraintSet":
                                h(context, xml);
                                break;
                            case "KeyFrameSet":
                                c0Var.f981k.add(new k(xml));
                                break;
                            default:
                                Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                                break;
                        }
                    }
                    eventType = xml.next();
                }
                SparseArray sparseArray = this.f994g;
                int i10 = R$id.motion_base;
                sparseArray.put(i10, new androidx.constraintlayout.widget.o());
                this.f995h.put("motion_base", Integer.valueOf(i10));
                return;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    public final boolean a(MotionLayout motionLayout, int i9) {
        if (this.f1001n != null) {
            return false;
        }
        for (c0 c0Var : this.d) {
            int i10 = c0Var.f984n;
            if (i10 != 0) {
                if (i9 == c0Var.d && (i10 == 4 || i10 == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(c0Var);
                    if (c0Var.f984n == 4) {
                        motionLayout.l(1.0f);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                    }
                    return true;
                }
                if (i9 == c0Var.c && (i10 == 3 || i10 == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(c0Var);
                    if (c0Var.f984n == 3) {
                        motionLayout.l(0.0f);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.m(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final androidx.constraintlayout.widget.o b(int i9) {
        int iJ;
        androidx.appcompat.app.i iVar = this.f991b;
        if (iVar != null && (iJ = iVar.j(i9)) != -1) {
            i9 = iJ;
        }
        SparseArray sparseArray = this.f994g;
        if (sparseArray.get(i9) != null) {
            return (androidx.constraintlayout.widget.o) sparseArray.get(i9);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + s4.a.r(i9, this.f990a.getContext()) + " In MotionScene");
        return (androidx.constraintlayout.widget.o) sparseArray.get(sparseArray.keyAt(0));
    }

    public final int c(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), Constants.ID, context.getPackageName());
        } else {
            identifier = -1;
        }
        if (identifier != -1) {
            return identifier;
        }
        if (str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e("MotionScene", "error in parsing id");
        return identifier;
    }

    public final Interpolator d() {
        c0 c0Var = this.c;
        int i9 = c0Var.f975e;
        if (i9 == -2) {
            return AnimationUtils.loadInterpolator(this.f990a.getContext(), this.c.f977g);
        }
        if (i9 == -1) {
            return new a0(l.e.c(c0Var.f976f));
        }
        if (i9 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i9 == 1) {
            return new AccelerateInterpolator();
        }
        if (i9 == 2) {
            return new DecelerateInterpolator();
        }
        if (i9 == 4) {
            return new AnticipateInterpolator();
        }
        if (i9 != 5) {
            return null;
        }
        return new BounceInterpolator();
    }

    public final void e(p pVar) {
        c0 c0Var = this.c;
        if (c0Var != null) {
            Iterator it = c0Var.f981k.iterator();
            while (it.hasNext()) {
                ((k) it.next()).a(pVar);
            }
        } else {
            c0 c0Var2 = this.f992e;
            if (c0Var2 != null) {
                Iterator it2 = c0Var2.f981k.iterator();
                while (it2.hasNext()) {
                    ((k) it2.next()).a(pVar);
                }
            }
        }
    }

    public final float f() {
        p0 p0Var;
        c0 c0Var = this.c;
        if (c0Var == null || (p0Var = c0Var.f982l) == null) {
            return 0.0f;
        }
        return p0Var.f1086q;
    }

    public final int g() {
        c0 c0Var = this.c;
        if (c0Var == null) {
            return -1;
        }
        return c0Var.d;
    }

    public final void h(Context context, XmlResourceParser xmlResourceParser) {
        androidx.constraintlayout.widget.o oVar = new androidx.constraintlayout.widget.o();
        oVar.f1311b = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iC = -1;
        int iC2 = -1;
        for (int i9 = 0; i9 < attributeCount; i9++) {
            String attributeName = xmlResourceParser.getAttributeName(i9);
            String attributeValue = xmlResourceParser.getAttributeValue(i9);
            attributeName.getClass();
            if (attributeName.equals("deriveConstraintsFrom")) {
                iC2 = c(context, attributeValue);
            } else if (attributeName.equals(Constants.ID)) {
                iC = c(context, attributeValue);
                int iIndexOf = attributeValue.indexOf(47);
                if (iIndexOf >= 0) {
                    attributeValue = attributeValue.substring(iIndexOf + 1);
                }
                this.f995h.put(attributeValue, Integer.valueOf(iC));
            }
        }
        if (iC != -1) {
            int i10 = this.f990a.f968z;
            oVar.j(context, xmlResourceParser);
            if (iC2 != -1) {
                this.f996i.put(iC, iC2);
            }
            this.f994g.put(iC, oVar);
        }
    }

    public final void i(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.MotionScene);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == R$styleable.MotionScene_defaultDuration) {
                this.f997j = typedArrayObtainStyledAttributes.getInt(index, this.f997j);
            } else if (index == R$styleable.MotionScene_layoutDuringTransition) {
                this.f998k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void j(int i9) {
        SparseIntArray sparseIntArray = this.f996i;
        int i10 = sparseIntArray.get(i9);
        if (i10 > 0) {
            j(sparseIntArray.get(i9));
            SparseArray sparseArray = this.f994g;
            androidx.constraintlayout.widget.o oVar = (androidx.constraintlayout.widget.o) sparseArray.get(i9);
            androidx.constraintlayout.widget.o oVar2 = (androidx.constraintlayout.widget.o) sparseArray.get(i10);
            if (oVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + s4.a.r(i10, this.f990a.getContext()));
                return;
            }
            oVar.getClass();
            HashMap map = oVar2.c;
            for (Integer num : map.keySet()) {
                num.getClass();
                androidx.constraintlayout.widget.j jVar = (androidx.constraintlayout.widget.j) map.get(num);
                HashMap map2 = oVar.c;
                if (!map2.containsKey(num)) {
                    map2.put(num, new androidx.constraintlayout.widget.j());
                }
                androidx.constraintlayout.widget.j jVar2 = (androidx.constraintlayout.widget.j) map2.get(num);
                androidx.constraintlayout.widget.k kVar = jVar2.d;
                if (!kVar.f1258b) {
                    kVar.a(jVar.d);
                }
                androidx.constraintlayout.widget.m mVar = jVar2.f1252b;
                if (!mVar.f1294a) {
                    androidx.constraintlayout.widget.m mVar2 = jVar.f1252b;
                    mVar.f1294a = mVar2.f1294a;
                    mVar.f1295b = mVar2.f1295b;
                    mVar.d = mVar2.d;
                    mVar.f1296e = mVar2.f1296e;
                    mVar.c = mVar2.c;
                }
                androidx.constraintlayout.widget.n nVar = jVar2.f1253e;
                if (!nVar.f1298a) {
                    nVar.a(jVar.f1253e);
                }
                androidx.constraintlayout.widget.l lVar = jVar2.c;
                if (!lVar.f1289a) {
                    lVar.a(jVar.c);
                }
                for (String str : jVar.f1254f.keySet()) {
                    if (!jVar2.f1254f.containsKey(str)) {
                        jVar2.f1254f.put(str, jVar.f1254f.get(str));
                    }
                }
            }
            sparseIntArray.put(i9, -1);
        }
    }

    public final void k(MotionLayout motionLayout) {
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f994g;
            if (i9 >= sparseArray.size()) {
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    androidx.constraintlayout.widget.o oVar = (androidx.constraintlayout.widget.o) sparseArray.valueAt(i10);
                    oVar.getClass();
                    int childCount = motionLayout.getChildCount();
                    for (int i11 = 0; i11 < childCount; i11++) {
                        View childAt = motionLayout.getChildAt(i11);
                        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) childAt.getLayoutParams();
                        int id2 = childAt.getId();
                        if (oVar.f1311b && id2 == -1) {
                            throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                        }
                        HashMap map = oVar.c;
                        if (!map.containsKey(Integer.valueOf(id2))) {
                            map.put(Integer.valueOf(id2), new androidx.constraintlayout.widget.j());
                        }
                        androidx.constraintlayout.widget.j jVar = (androidx.constraintlayout.widget.j) map.get(Integer.valueOf(id2));
                        if (!jVar.d.f1258b) {
                            jVar.b(id2, eVar);
                            boolean z10 = childAt instanceof ConstraintHelper;
                            androidx.constraintlayout.widget.k kVar = jVar.d;
                            if (z10) {
                                kVar.f1262e0 = ((ConstraintHelper) childAt).getReferencedIds();
                                if (childAt instanceof Barrier) {
                                    Barrier barrier = (Barrier) childAt;
                                    kVar.f1272j0 = barrier.f1217j.f11667j0;
                                    kVar.f1259b0 = barrier.getType();
                                    kVar.f1260c0 = barrier.getMargin();
                                }
                            }
                            kVar.f1258b = true;
                        }
                        androidx.constraintlayout.widget.m mVar = jVar.f1252b;
                        if (!mVar.f1294a) {
                            mVar.f1295b = childAt.getVisibility();
                            mVar.d = childAt.getAlpha();
                            mVar.f1294a = true;
                        }
                        androidx.constraintlayout.widget.n nVar = jVar.f1253e;
                        if (!nVar.f1298a) {
                            nVar.f1298a = true;
                            nVar.f1299b = childAt.getRotation();
                            nVar.c = childAt.getRotationX();
                            nVar.d = childAt.getRotationY();
                            nVar.f1300e = childAt.getScaleX();
                            nVar.f1301f = childAt.getScaleY();
                            float pivotX = childAt.getPivotX();
                            float pivotY = childAt.getPivotY();
                            if (pivotX != 0.0d || pivotY != 0.0d) {
                                nVar.f1302g = pivotX;
                                nVar.f1303h = pivotY;
                            }
                            nVar.f1304i = childAt.getTranslationX();
                            nVar.f1305j = childAt.getTranslationY();
                            nVar.f1306k = childAt.getTranslationZ();
                            if (nVar.f1307l) {
                                nVar.f1308m = childAt.getElevation();
                            }
                        }
                    }
                }
                return;
            }
            int iKeyAt = sparseArray.keyAt(i9);
            SparseIntArray sparseIntArray = this.f996i;
            int i12 = sparseIntArray.get(iKeyAt);
            int size = sparseIntArray.size();
            while (i12 > 0) {
                if (i12 != iKeyAt) {
                    int i13 = size - 1;
                    if (size >= 0) {
                        i12 = sparseIntArray.get(i12);
                        size = i13;
                    }
                }
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            j(iKeyAt);
            i9++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    public final void l(int i9, int i10) {
        int iJ;
        int iJ2;
        ArrayList arrayList;
        Iterator it;
        c0 c0Var;
        c0 c0Var2;
        c0 c0Var3;
        int i11;
        p0 p0Var;
        androidx.appcompat.app.i iVar = this.f991b;
        if (iVar != null) {
            iJ = iVar.j(i9);
            if (iJ == -1) {
                iJ = i9;
            }
            iJ2 = this.f991b.j(i10);
            if (iJ2 == -1) {
            }
            arrayList = this.d;
            it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    c0Var = this.f992e;
                    for (c0 c0Var4 : this.f993f) {
                        if (c0Var4.c == i10) {
                            c0Var = c0Var4;
                        }
                    }
                    c0Var2 = new c0(this, c0Var);
                    c0Var2.d = iJ;
                    c0Var2.c = iJ2;
                    if (iJ != -1) {
                        arrayList.add(c0Var2);
                    }
                    this.c = c0Var2;
                    return;
                }
                c0Var3 = (c0) it.next();
                i11 = c0Var3.c;
                if ((i11 != iJ2 && c0Var3.d == iJ) || (i11 == i10 && c0Var3.d == i9)) {
                    break;
                }
            }
            this.c = c0Var3;
            p0Var = c0Var3.f982l;
            if (p0Var != null) {
                p0Var.b(this.f1002o);
            }
        }
        iJ = i9;
        iJ2 = i10;
        arrayList = this.d;
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                c0Var = this.f992e;
                while (r4.hasNext()) {
                    if (c0Var4.c == i10) {
                        c0Var = c0Var4;
                    }
                }
                c0Var2 = new c0(this, c0Var);
                c0Var2.d = iJ;
                c0Var2.c = iJ2;
                if (iJ != -1) {
                    arrayList.add(c0Var2);
                }
                this.c = c0Var2;
                return;
            }
            c0Var3 = (c0) it.next();
            i11 = c0Var3.c;
            if (i11 != iJ2) {
            }
        }
        this.c = c0Var3;
        p0Var = c0Var3.f982l;
        if (p0Var != null) {
            p0Var.b(this.f1002o);
        }
    }

    public final boolean m() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            if (((c0) it.next()).f982l != null) {
                return true;
            }
        }
        c0 c0Var = this.c;
        return (c0Var == null || c0Var.f982l == null) ? false : true;
    }
}
