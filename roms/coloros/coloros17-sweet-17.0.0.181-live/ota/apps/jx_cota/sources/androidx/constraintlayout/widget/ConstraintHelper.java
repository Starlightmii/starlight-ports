package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f1078c;
    public p.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View[] f1081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f1082h;

    public ConstraintHelper(Context context) {
        super(context);
        this.f1076a = new int[32];
        this.f1081g = null;
        this.f1082h = new HashMap();
        this.f1078c = context;
        k(null);
    }

    public final void b(String str) {
        if (str == null || str.length() == 0 || this.f1078c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int i7 = i(strTrim);
        if (i7 != 0) {
            this.f1082h.put(Integer.valueOf(i7), strTrim);
            c(i7);
        } else {
            Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
        }
    }

    public final void c(int i7) {
        if (i7 == getId()) {
            return;
        }
        int i10 = this.f1077b + 1;
        int[] iArr = this.f1076a;
        if (i10 > iArr.length) {
            this.f1076a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1076a;
        int i11 = this.f1077b;
        iArr2[i11] = i7;
        this.f1077b = i11 + 1;
    }

    public final void d(String str) {
        if (str == null || str.length() == 0 || this.f1078c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = constraintLayout.getChildAt(i7);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof c) && strTrim.equals(((c) layoutParams).constraintTag)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    c(childAt.getId());
                }
            }
        }
    }

    public final void e() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        f((ConstraintLayout) parent);
    }

    public final void f(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i7 = 0; i7 < this.f1077b; i7++) {
            View viewById = constraintLayout.getViewById(this.f1076a[i7]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void g(ConstraintLayout constraintLayout) {
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1076a, this.f1077b);
    }

    public final int h(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.f1078c.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = constraintLayout.getChildAt(i7);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    public final int i(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iH = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iH = ((Integer) designInformation).intValue();
            }
        }
        if (iH == 0 && constraintLayout != null) {
            iH = h(constraintLayout, str);
        }
        if (iH == 0) {
            try {
                iH = R$id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (iH != 0) {
            return iH;
        }
        Context context = this.f1078c;
        return context.getResources().getIdentifier(str, "id", context.getPackageName());
    }

    public final View[] j(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f1081g;
        if (viewArr == null || viewArr.length != this.f1077b) {
            this.f1081g = new View[this.f1077b];
        }
        for (int i7 = 0; i7 < this.f1077b; i7++) {
            this.f1081g[i7] = constraintLayout.getViewById(this.f1076a[i7]);
        }
        return this.f1081g;
    }

    public void k(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f1079e = string;
                    setIds(string);
                } else if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f1080f = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void l(i iVar, p.j jVar, o oVar, SparseArray sparseArray) {
        j jVar2 = iVar.f1132e;
        int[] iArr = jVar2.f1153j0;
        int i7 = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = jVar2.f1155k0;
            if (str != null) {
                if (str.length() > 0) {
                    String[] strArrSplit = jVar2.f1155k0.split(",");
                    getContext();
                    int[] iArrCopyOf = new int[strArrSplit.length];
                    int i10 = 0;
                    for (String str2 : strArrSplit) {
                        int i11 = i(str2.trim());
                        if (i11 != 0) {
                            iArrCopyOf[i10] = i11;
                            i10++;
                        }
                    }
                    if (i10 != strArrSplit.length) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                    }
                    jVar2.f1153j0 = iArrCopyOf;
                } else {
                    jVar2.f1153j0 = null;
                }
            }
        }
        jVar.f8098v0 = 0;
        Arrays.fill(jVar.f8097u0, (Object) null);
        if (jVar2.f1153j0 == null) {
            return;
        }
        while (true) {
            int[] iArr2 = jVar2.f1153j0;
            if (i7 >= iArr2.length) {
                return;
            }
            p.e eVar = (p.e) sparseArray.get(iArr2[i7]);
            if (eVar != null) {
                jVar.S(eVar);
            }
            i7++;
        }
    }

    public void m(p.e eVar, boolean z10) {
    }

    public void n() {
    }

    public void o(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f1079e;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f1080f;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void p(p.j jVar, SparseArray sparseArray) {
        jVar.f8098v0 = 0;
        Arrays.fill(jVar.f8097u0, (Object) null);
        for (int i7 = 0; i7 < this.f1077b; i7++) {
            jVar.S((p.e) sparseArray.get(this.f1076a[i7]));
        }
    }

    public final void q() {
        if (this.d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof c) {
            ((c) layoutParams).widget = this.d;
        }
    }

    public void setIds(String str) {
        this.f1079e = str;
        if (str == null) {
            return;
        }
        int i7 = 0;
        this.f1077b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i7);
            if (iIndexOf == -1) {
                b(str.substring(i7));
                return;
            } else {
                b(str.substring(i7, iIndexOf));
                i7 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f1080f = str;
        if (str == null) {
            return;
        }
        int i7 = 0;
        this.f1077b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i7);
            if (iIndexOf == -1) {
                d(str.substring(i7));
                return;
            } else {
                d(str.substring(i7, iIndexOf));
                i7 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1079e = null;
        this.f1077b = 0;
        for (int i7 : iArr) {
            c(i7);
        }
    }

    @Override // android.view.View
    public final void setTag(int i7, Object obj) {
        super.setTag(i7, obj);
        if (obj == null && this.f1079e == null) {
            c(i7);
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1076a = new int[32];
        this.f1081g = null;
        this.f1082h = new HashMap();
        this.f1078c = context;
        k(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1076a = new int[32];
        this.f1081g = null;
        this.f1082h = new HashMap();
        this.f1078c = context;
        k(attributeSet);
    }
}
