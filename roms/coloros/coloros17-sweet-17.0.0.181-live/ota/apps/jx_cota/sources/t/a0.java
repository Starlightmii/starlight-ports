package t;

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
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$id;
import androidx.constraintlayout.widget.R$styleable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import r8.m0;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MotionLayout f9113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0 f9114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f9115c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f9116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f9117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray f9118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f9119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseIntArray f9120i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MotionEvent f9122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9123m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public t f9125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final f0.c f9127q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f9128r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f9129s;

    public a0(Context context, MotionLayout motionLayout, int i7) {
        this.f9114b = null;
        this.f9115c = null;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f9116e = null;
        this.f9117f = new ArrayList();
        this.f9118g = new SparseArray();
        this.f9119h = new HashMap();
        this.f9120i = new SparseIntArray();
        this.j = 400;
        this.f9121k = 0;
        this.f9123m = false;
        this.f9124n = false;
        this.f9113a = motionLayout;
        this.f9127q = new f0.c(motionLayout);
        XmlResourceParser xml = context.getResources().getXml(i7);
        try {
            int eventType = xml.getEventType();
            z zVar = null;
            while (true) {
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        switch (xml.getName()) {
                            case "MotionScene":
                                l(context, xml);
                                break;
                            case "Transition":
                                zVar = new z(this, context, xml);
                                arrayList.add(zVar);
                                if (this.f9115c == null && !zVar.f9307b) {
                                    this.f9115c = zVar;
                                    b0 b0Var = zVar.f9315l;
                                    if (b0Var != null) {
                                        b0Var.c(this.f9126p);
                                    }
                                }
                                if (zVar.f9307b) {
                                    if (zVar.f9308c == -1) {
                                        this.f9116e = zVar;
                                    } else {
                                        this.f9117f.add(zVar);
                                    }
                                    arrayList.remove(zVar);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "OnSwipe":
                                if (zVar == null) {
                                    Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i7) + ".xml:" + xml.getLineNumber() + ")");
                                }
                                if (zVar != null) {
                                    zVar.f9315l = new b0(context, this.f9113a, xml);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "OnClick":
                                if (zVar != null) {
                                    zVar.f9316m.add(new y(context, zVar, xml));
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "StateSet":
                                this.f9114b = new m0(context, xml);
                                break;
                            case "ConstraintSet":
                                i(context, xml);
                                break;
                            case "include":
                            case "Include":
                                k(context, xml);
                                break;
                            case "KeyFrameSet":
                                g gVar = new g(context, xml);
                                if (zVar != null) {
                                    zVar.f9314k.add(gVar);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "ViewTransition":
                                d0 d0Var = new d0(context, xml);
                                f0.c cVar = this.f9127q;
                                ((ArrayList) cVar.f5639c).add(d0Var);
                                cVar.d = null;
                                int i10 = d0Var.f9170b;
                                if (i10 == 4) {
                                    ConstraintLayout.getSharedValues().a(d0Var.f9187u, new e0());
                                    break;
                                } else {
                                    if (i10 == 5) {
                                        ConstraintLayout.getSharedValues().a(d0Var.f9187u, new e0());
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                    eventType = xml.next();
                }
                SparseArray sparseArray = this.f9118g;
                int i11 = R$id.motion_base;
                sparseArray.put(i11, new androidx.constraintlayout.widget.n());
                this.f9119h.put("motion_base", Integer.valueOf(i11));
                return;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public final boolean a(int i7, MotionLayout motionLayout) {
        z zVar;
        if (this.f9125o == null) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                z zVar2 = (z) obj;
                int i11 = zVar2.f9317n;
                if (i11 != 0 && ((zVar = this.f9115c) != zVar2 || (zVar.f9321r & 2) == 0)) {
                    int i12 = zVar2.d;
                    w wVar = w.d;
                    w wVar2 = w.f9285c;
                    w wVar3 = w.f9284b;
                    if (i7 == i12 && (i11 == 4 || i11 == 2)) {
                        motionLayout.setState(wVar);
                        motionLayout.setTransition(zVar2);
                        if (zVar2.f9317n == 4) {
                            motionLayout.C();
                            motionLayout.setState(wVar3);
                            motionLayout.setState(wVar2);
                            return true;
                        }
                        motionLayout.setProgress(1.0f);
                        motionLayout.p(true);
                        motionLayout.setState(wVar3);
                        motionLayout.setState(wVar2);
                        motionLayout.setState(wVar);
                        motionLayout.w();
                        return true;
                    }
                    if (i7 == zVar2.f9308c && (i11 == 3 || i11 == 1)) {
                        motionLayout.setState(wVar);
                        motionLayout.setTransition(zVar2);
                        if (zVar2.f9317n == 3) {
                            motionLayout.n(0.0f);
                            motionLayout.setState(wVar3);
                            motionLayout.setState(wVar2);
                            return true;
                        }
                        motionLayout.setProgress(0.0f);
                        motionLayout.p(true);
                        motionLayout.setState(wVar3);
                        motionLayout.setState(wVar2);
                        motionLayout.setState(wVar);
                        motionLayout.w();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final androidx.constraintlayout.widget.n b(int i7) {
        int iD;
        SparseArray sparseArray = this.f9118g;
        m0 m0Var = this.f9114b;
        if (m0Var != null && (iD = m0Var.d(i7)) != -1) {
            i7 = iD;
        }
        if (sparseArray.get(i7) != null) {
            return (androidx.constraintlayout.widget.n) sparseArray.get(i7);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + pa.d.j(this.f9113a.getContext(), i7) + " In MotionScene");
        return (androidx.constraintlayout.widget.n) sparseArray.get(sparseArray.keyAt(0));
    }

    public final int c() {
        z zVar = this.f9115c;
        return zVar != null ? zVar.f9312h : this.j;
    }

    public final int d(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        if (identifier == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return identifier;
    }

    public final Interpolator e() {
        z zVar = this.f9115c;
        int i7 = zVar.f9309e;
        if (i7 == -2) {
            return AnimationUtils.loadInterpolator(this.f9113a.getContext(), this.f9115c.f9311g);
        }
        if (i7 == -1) {
            return new m(o.e.d(zVar.f9310f), 1);
        }
        if (i7 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i7 == 1) {
            return new AccelerateInterpolator();
        }
        if (i7 == 2) {
            return new DecelerateInterpolator();
        }
        if (i7 == 4) {
            return new BounceInterpolator();
        }
        if (i7 == 5) {
            return new OvershootInterpolator();
        }
        if (i7 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public final void f(n nVar) {
        z zVar = this.f9115c;
        int i7 = 0;
        if (zVar != null) {
            ArrayList arrayList = zVar.f9314k;
            int size = arrayList.size();
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((g) obj).a(nVar);
            }
            return;
        }
        z zVar2 = this.f9116e;
        if (zVar2 != null) {
            ArrayList arrayList2 = zVar2.f9314k;
            int size2 = arrayList2.size();
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                ((g) obj2).a(nVar);
            }
        }
    }

    public final float g() {
        b0 b0Var;
        z zVar = this.f9115c;
        if (zVar == null || (b0Var = zVar.f9315l) == null) {
            return 0.0f;
        }
        return b0Var.f9147t;
    }

    public final int h() {
        z zVar = this.f9115c;
        if (zVar == null) {
            return -1;
        }
        return zVar.d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:6:0x002d  */
    public final int i(Context context, XmlResourceParser xmlResourceParser) {
        androidx.constraintlayout.widget.n nVar = new androidx.constraintlayout.widget.n();
        nVar.f1211e = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iD = -1;
        int iD2 = -1;
        for (int i7 = 0; i7 < attributeCount; i7++) {
            String attributeName = xmlResourceParser.getAttributeName(i7);
            String attributeValue = xmlResourceParser.getAttributeValue(i7);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iD2 = d(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        nVar.f1210c = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                nVar.f1210c = 4;
                                break;
                            case "left":
                                nVar.f1210c = 2;
                                break;
                            case "none":
                                nVar.f1210c = 0;
                                break;
                            case "right":
                                nVar.f1210c = 1;
                                break;
                            case "x_right":
                                nVar.f1210c = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iD = d(context, attributeValue);
                    int iIndexOf = attributeValue.indexOf(47);
                    if (iIndexOf >= 0) {
                        attributeValue = attributeValue.substring(iIndexOf + 1);
                    }
                    this.f9119h.put(attributeValue, Integer.valueOf(iD));
                    nVar.f1208a = pa.d.j(context, iD);
                    break;
            }
        }
        if (iD != -1) {
            int i10 = this.f9113a.f996u;
            nVar.k(context, xmlResourceParser);
            if (iD2 != -1) {
                this.f9120i.put(iD, iD2);
            }
            this.f9118g.put(iD, nVar);
        }
        return iD;
    }

    public final int j(Context context, int i7) {
        XmlResourceParser xml = context.getResources().getXml(i7);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return i(context, xml);
                }
            }
            return -1;
        } catch (IOException e10) {
            e10.printStackTrace();
            return -1;
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    public final void k(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.include);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.include_constraintSet) {
                j(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.MotionScene);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.MotionScene_defaultDuration) {
                int i10 = typedArrayObtainStyledAttributes.getInt(index, this.j);
                this.j = i10;
                if (i10 < 8) {
                    this.j = 8;
                }
            } else if (index == R$styleable.MotionScene_layoutDuringTransition) {
                this.f9121k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void m(int i7, MotionLayout motionLayout) {
        SparseArray sparseArray = this.f9118g;
        androidx.constraintlayout.widget.n nVar = (androidx.constraintlayout.widget.n) sparseArray.get(i7);
        nVar.f1209b = nVar.f1208a;
        int i10 = this.f9120i.get(i7);
        HashMap map = nVar.f1212f;
        if (i10 > 0) {
            m(i10, motionLayout);
            androidx.constraintlayout.widget.n nVar2 = (androidx.constraintlayout.widget.n) sparseArray.get(i10);
            if (nVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + pa.d.j(this.f9113a.getContext(), i10));
                return;
            }
            nVar.f1209b += "/" + nVar2.f1209b;
            HashMap map2 = nVar2.f1212f;
            for (Integer num : map2.keySet()) {
                num.getClass();
                androidx.constraintlayout.widget.i iVar = (androidx.constraintlayout.widget.i) map2.get(num);
                if (!map.containsKey(num)) {
                    map.put(num, new androidx.constraintlayout.widget.i());
                }
                androidx.constraintlayout.widget.i iVar2 = (androidx.constraintlayout.widget.i) map.get(num);
                if (iVar2 != null) {
                    androidx.constraintlayout.widget.j jVar = iVar2.f1132e;
                    if (!jVar.f1139b) {
                        jVar.a(iVar.f1132e);
                    }
                    androidx.constraintlayout.widget.l lVar = iVar2.f1131c;
                    if (!lVar.f1188a) {
                        androidx.constraintlayout.widget.l lVar2 = iVar.f1131c;
                        lVar.f1188a = lVar2.f1188a;
                        lVar.f1189b = lVar2.f1189b;
                        lVar.d = lVar2.d;
                        lVar.f1191e = lVar2.f1191e;
                        lVar.f1190c = lVar2.f1190c;
                    }
                    androidx.constraintlayout.widget.m mVar = iVar2.f1133f;
                    if (!mVar.f1193a) {
                        mVar.a(iVar.f1133f);
                    }
                    androidx.constraintlayout.widget.k kVar = iVar2.d;
                    if (!kVar.f1177a) {
                        kVar.a(iVar.d);
                    }
                    for (String str : iVar.f1134g.keySet()) {
                        if (!iVar2.f1134g.containsKey(str)) {
                            iVar2.f1134g.put(str, (androidx.constraintlayout.widget.a) iVar.f1134g.get(str));
                        }
                    }
                }
            }
        } else {
            nVar.f1209b = a0.c.q(new StringBuilder(), nVar.f1209b, "  layout");
            int childCount = motionLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = motionLayout.getChildAt(i11);
                androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) childAt.getLayoutParams();
                int id = childAt.getId();
                if (nVar.f1211e && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (!map.containsKey(Integer.valueOf(id))) {
                    map.put(Integer.valueOf(id), new androidx.constraintlayout.widget.i());
                }
                androidx.constraintlayout.widget.i iVar3 = (androidx.constraintlayout.widget.i) map.get(Integer.valueOf(id));
                if (iVar3 != null) {
                    androidx.constraintlayout.widget.j jVar2 = iVar3.f1132e;
                    if (!jVar2.f1139b) {
                        iVar3.c(id, cVar);
                        if (childAt instanceof ConstraintHelper) {
                            jVar2.f1153j0 = ((ConstraintHelper) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                jVar2.f1163o0 = barrier.getAllowsGoneWidget();
                                jVar2.f1148g0 = barrier.getType();
                                jVar2.f1150h0 = barrier.getMargin();
                            }
                        }
                        jVar2.f1139b = true;
                    }
                    androidx.constraintlayout.widget.l lVar3 = iVar3.f1131c;
                    if (!lVar3.f1188a) {
                        lVar3.f1189b = childAt.getVisibility();
                        lVar3.d = childAt.getAlpha();
                        lVar3.f1188a = true;
                    }
                    androidx.constraintlayout.widget.m mVar2 = iVar3.f1133f;
                    if (!mVar2.f1193a) {
                        mVar2.f1193a = true;
                        mVar2.f1194b = childAt.getRotation();
                        mVar2.f1195c = childAt.getRotationX();
                        mVar2.d = childAt.getRotationY();
                        mVar2.f1196e = childAt.getScaleX();
                        mVar2.f1197f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (pivotX != 0.0d || pivotY != 0.0d) {
                            mVar2.f1198g = pivotX;
                            mVar2.f1199h = pivotY;
                        }
                        mVar2.j = childAt.getTranslationX();
                        mVar2.f1201k = childAt.getTranslationY();
                        mVar2.f1202l = childAt.getTranslationZ();
                        if (mVar2.f1203m) {
                            mVar2.f1204n = childAt.getElevation();
                        }
                    }
                }
            }
        }
        for (androidx.constraintlayout.widget.i iVar4 : map.values()) {
            if (iVar4.f1135h != null) {
                if (iVar4.f1130b != null) {
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        androidx.constraintlayout.widget.i iVarI = nVar.i(((Integer) it.next()).intValue());
                        String str2 = iVarI.f1132e.f1157l0;
                        if (str2 != null && iVar4.f1130b.matches(str2)) {
                            iVar4.f1135h.e(iVarI);
                            iVarI.f1134g.putAll((HashMap) iVar4.f1134g.clone());
                        }
                    }
                } else {
                    iVar4.f1135h.e(nVar.i(iVar4.f1129a));
                }
            }
        }
    }

    public final void n(MotionLayout motionLayout) {
        int i7 = 0;
        while (true) {
            SparseArray sparseArray = this.f9118g;
            if (i7 >= sparseArray.size()) {
                return;
            }
            int iKeyAt = sparseArray.keyAt(i7);
            SparseIntArray sparseIntArray = this.f9120i;
            int i10 = sparseIntArray.get(iKeyAt);
            int size = sparseIntArray.size();
            while (i10 > 0) {
                if (i10 != iKeyAt) {
                    int i11 = size - 1;
                    if (size >= 0) {
                        i10 = sparseIntArray.get(i10);
                        size = i11;
                    }
                }
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            m(iKeyAt, motionLayout);
            i7++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    /* JADX WARN: Code duplicated, block: B:31:0x004d  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public final void o(int i7, int i10) {
        int iD;
        int iD2;
        z zVar;
        ArrayList arrayList;
        int size;
        int i11;
        int i12;
        z zVar2;
        ArrayList arrayList2;
        int size2;
        z zVar3;
        z zVar4;
        z zVar5;
        int i13;
        b0 b0Var;
        m0 m0Var = this.f9114b;
        if (m0Var != null) {
            iD = m0Var.d(i7);
            if (iD == -1) {
                iD = i7;
            }
            iD2 = this.f9114b.d(i10);
            if (iD2 == -1) {
            }
            zVar = this.f9115c;
            if (zVar == null && zVar.f9308c == i10 && zVar.d == i7) {
                return;
            }
            arrayList = this.d;
            size = arrayList.size();
            i11 = 0;
            i12 = 0;
            while (true) {
                if (i12 < size) {
                    zVar2 = this.f9116e;
                    arrayList2 = this.f9117f;
                    size2 = arrayList2.size();
                    while (i11 < size2) {
                        Object obj = arrayList2.get(i11);
                        i11++;
                        zVar4 = (z) obj;
                        if (zVar4.f9308c == i10) {
                            zVar2 = zVar4;
                        }
                    }
                    zVar3 = new z(this, zVar2);
                    zVar3.d = iD;
                    zVar3.f9308c = iD2;
                    if (iD != -1) {
                        arrayList.add(zVar3);
                    }
                    this.f9115c = zVar3;
                    return;
                }
                Object obj2 = arrayList.get(i12);
                i12++;
                zVar5 = (z) obj2;
                i13 = zVar5.f9308c;
                if ((i13 != iD2 && zVar5.d == iD) || (i13 == i10 && zVar5.d == i7)) {
                    break;
                }
            }
            this.f9115c = zVar5;
            b0Var = zVar5.f9315l;
            if (b0Var != null) {
                b0Var.c(this.f9126p);
            }
        }
        iD = i7;
        iD2 = i10;
        zVar = this.f9115c;
        if (zVar == null) {
        }
        arrayList = this.d;
        size = arrayList.size();
        i11 = 0;
        i12 = 0;
        while (true) {
            if (i12 < size) {
                zVar2 = this.f9116e;
                arrayList2 = this.f9117f;
                size2 = arrayList2.size();
                while (i11 < size2) {
                    Object obj3 = arrayList2.get(i11);
                    i11++;
                    zVar4 = (z) obj3;
                    if (zVar4.f9308c == i10) {
                        zVar2 = zVar4;
                    }
                }
                zVar3 = new z(this, zVar2);
                zVar3.d = iD;
                zVar3.f9308c = iD2;
                if (iD != -1) {
                    arrayList.add(zVar3);
                }
                this.f9115c = zVar3;
                return;
            }
            Object obj4 = arrayList.get(i12);
            i12++;
            zVar5 = (z) obj4;
            i13 = zVar5.f9308c;
            if (i13 != iD2) {
            }
        }
        this.f9115c = zVar5;
        b0Var = zVar5.f9315l;
        if (b0Var != null) {
            b0Var.c(this.f9126p);
        }
    }

    public final boolean p() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            if (((z) obj).f9315l != null) {
                return true;
            }
        }
        z zVar = this.f9115c;
        return (zVar == null || zVar.f9315l == null) ? false : true;
    }
}
