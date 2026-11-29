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
import com.heytap.msp.okipc.Constants;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1220b;
    public final Context c;
    public n.l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View[] f1222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1223g;

    public ConstraintHelper(Context context) {
        super(context);
        this.f1219a = new int[32];
        this.f1222f = null;
        this.f1223g = new HashMap();
        this.c = context;
        g(null);
    }

    public final void a(String str) {
        if (str == null || str.length() == 0 || this.c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iE = e(strTrim);
        if (iE != 0) {
            this.f1223g.put(Integer.valueOf(iE), strTrim);
            b(iE);
        } else {
            Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
        }
    }

    public final void b(int i9) {
        if (i9 == getId()) {
            return;
        }
        int i10 = this.f1220b + 1;
        int[] iArr = this.f1219a;
        if (i10 > iArr.length) {
            this.f1219a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1219a;
        int i11 = this.f1220b;
        iArr2[i11] = i9;
        this.f1220b = i11 + 1;
    }

    public final void c() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i9 = 0; i9 < this.f1220b; i9++) {
            View viewById = constraintLayout.getViewById(this.f1219a[i9]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    public final int d(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = constraintLayout.getChildAt(i9);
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
        return 0;
    }

    public final int e(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iD = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iD = ((Integer) designInformation).intValue();
            }
        }
        if (iD == 0 && constraintLayout != null) {
            iD = d(constraintLayout, str);
        }
        if (iD == 0) {
            try {
                iD = R$id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (iD != 0) {
            return iD;
        }
        Context context = this.c;
        return context.getResources().getIdentifier(str, Constants.ID, context.getPackageName());
    }

    public final View[] f(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f1222f;
        if (viewArr == null || viewArr.length != this.f1220b) {
            this.f1222f = new View[this.f1220b];
        }
        for (int i9 = 0; i9 < this.f1220b; i9++) {
            this.f1222f[i9] = constraintLayout.getViewById(this.f1219a[i9]);
        }
        return this.f1222f;
    }

    public void g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f1221e = string;
                    setIds(string);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1219a, this.f1220b);
    }

    public void h(j jVar, n.l lVar, p pVar, SparseArray sparseArray) {
        k kVar = jVar.d;
        int[] iArr = kVar.f1262e0;
        int i9 = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = kVar.f1264f0;
            if (str != null && str.length() > 0) {
                String[] strArrSplit = kVar.f1264f0.split(",");
                getContext();
                int[] iArrCopyOf = new int[strArrSplit.length];
                int i10 = 0;
                for (String str2 : strArrSplit) {
                    int iE = e(str2.trim());
                    if (iE != 0) {
                        iArrCopyOf[i10] = iE;
                        i10++;
                    }
                }
                if (i10 != strArrSplit.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                }
                kVar.f1262e0 = iArrCopyOf;
            }
        }
        lVar.f11765h0 = 0;
        Arrays.fill(lVar.f11764g0, (Object) null);
        if (kVar.f1262e0 == null) {
            return;
        }
        while (true) {
            int[] iArr2 = kVar.f1262e0;
            if (i9 >= iArr2.length) {
                return;
            }
            n.f fVar = (n.f) sparseArray.get(iArr2[i9]);
            if (fVar != null) {
                lVar.C(fVar);
            }
            i9++;
        }
    }

    public void i(n.f fVar, boolean z10) {
    }

    public void j() {
    }

    public void k(ConstraintLayout constraintLayout) {
    }

    public final void l() {
        if (this.d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof e) {
            ((e) layoutParams).widget = this.d;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f1221e;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f1221e = str;
        if (str == null) {
            return;
        }
        int i9 = 0;
        this.f1220b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i9);
            if (iIndexOf == -1) {
                a(str.substring(i9));
                return;
            } else {
                a(str.substring(i9, iIndexOf));
                i9 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1221e = null;
        this.f1220b = 0;
        for (int i9 : iArr) {
            b(i9);
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1219a = new int[32];
        this.f1222f = null;
        this.f1223g = new HashMap();
        this.c = context;
        g(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f1219a = new int[32];
        this.f1222f = null;
        this.f1223g = new HashMap();
        this.c = context;
        g(attributeSet);
    }
}
