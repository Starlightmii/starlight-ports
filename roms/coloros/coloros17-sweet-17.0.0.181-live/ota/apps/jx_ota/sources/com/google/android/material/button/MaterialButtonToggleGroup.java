package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.k;
import androidx.core.view.t0;
import androidx.preference.a0;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.timepicker.i;
import i6.l;
import i6.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f5401p = R$style.Widget_MaterialComponents_MaterialButtonToggleGroup;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w9.a f5403b;
    public final LinkedHashSet c;
    public final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer[] f5404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashSet f5409j;

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            if (c(i9)) {
                return i9;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i9 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if ((getChildAt(i10) instanceof MaterialButton) && c(i10)) {
                i9++;
            }
        }
        return i9;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap weakHashMap = t0.f1408a;
            materialButton.setId(f0.a());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f5403b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i9 = firstVisibleChildIndex + 1; i9 < getChildCount(); i9++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i9);
            int iMin = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i9 - 1)).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                k.g(layoutParams2, 0);
                k.h(layoutParams2, -iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -iMin;
                k.h(layoutParams2, 0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            k.g(layoutParams3, 0);
            k.h(layoutParams3, 0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MaterialButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i9, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        b(materialButton.getId(), materialButton.f5397t);
        m shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f5402a.add(new e(shapeAppearanceModel.f9841e, shapeAppearanceModel.f9844h, shapeAppearanceModel.f9842f, shapeAppearanceModel.f9843g));
        t0.j(materialButton, new a0(this, 1));
    }

    public final void b(int i9, boolean z10) {
        if (i9 == -1) {
            Log.e("MaterialButtonToggleGroup", "Button ID is not valid: " + i9);
            return;
        }
        HashSet hashSet = new HashSet(this.f5409j);
        if (z10 && !hashSet.contains(Integer.valueOf(i9))) {
            if (this.f5406g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i9));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i9))) {
                return;
            }
            if (!this.f5407h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i9));
            }
        }
        d(hashSet);
    }

    public final boolean c(int i9) {
        return getChildAt(i9).getVisibility() != 8;
    }

    public final void d(Set set) {
        HashSet hashSet = this.f5409j;
        this.f5409j = new HashSet(set);
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            int id2 = ((MaterialButton) getChildAt(i9)).getId();
            boolean zContains = set.contains(Integer.valueOf(id2));
            View viewFindViewById = findViewById(id2);
            if (viewFindViewById instanceof MaterialButton) {
                this.f5405f = true;
                ((MaterialButton) viewFindViewById).setChecked(zContains);
                this.f5405f = false;
            }
            if (hashSet.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                set.contains(Integer.valueOf(id2));
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((i) it.next()).a();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.d);
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            treeMap.put((MaterialButton) getChildAt(i9), Integer.valueOf(i9));
        }
        this.f5404e = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        e eVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i9 = 0; i9 < childCount; i9++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i9);
            if (materialButton.getVisibility() != 8) {
                l lVarF = materialButton.getShapeAppearanceModel().f();
                e eVar2 = (e) this.f5402a.get(i9);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z10 = getOrientation() == 0;
                    i6.a aVar = e.f5428e;
                    if (i9 == firstVisibleChildIndex) {
                        eVar = z10 ? ViewUtils.isLayoutRtl(this) ? new e(aVar, aVar, eVar2.f5430b, eVar2.c) : new e(eVar2.f5429a, eVar2.d, aVar, aVar) : new e(eVar2.f5429a, aVar, eVar2.f5430b, aVar);
                    } else if (i9 != lastVisibleChildIndex) {
                        eVar2 = null;
                    } else if (z10) {
                        eVar = ViewUtils.isLayoutRtl(this) ? new e(eVar2.f5429a, eVar2.d, aVar, aVar) : new e(aVar, aVar, eVar2.f5430b, eVar2.c);
                    } else {
                        eVar = new e(aVar, eVar2.d, aVar, eVar2.c);
                    }
                    eVar2 = eVar;
                }
                if (eVar2 == null) {
                    lVarF.c(0.0f);
                } else {
                    lVarF.f9830e = eVar2.f5429a;
                    lVarF.f9833h = eVar2.d;
                    lVarF.f9831f = eVar2.f5430b;
                    lVarF.f9832g = eVar2.c;
                }
                materialButton.setShapeAppearanceModel(lVarF.a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (!this.f5406g || this.f5409j.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f5409j.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            int id2 = ((MaterialButton) getChildAt(i9)).getId();
            if (this.f5409j.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i9, int i10) {
        Integer[] numArr = this.f5404e;
        if (numArr != null && i10 < numArr.length) {
            return numArr[i10].intValue();
        }
        Log.w("MaterialButtonToggleGroup", "Child order wasn't updated");
        return i10;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i9 = this.f5408i;
        if (i9 != -1) {
            d(Collections.singleton(Integer.valueOf(i9)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a0.d.o(1, getVisibleButtonCount(), this.f5406g ? 1 : 2).f31a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        e();
        a();
        super.onMeasure(i9, i10);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f5402a.remove(iIndexOfChild);
        }
        e();
        a();
    }

    public void setSelectionRequired(boolean z10) {
        this.f5407h = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.f5406g != z10) {
            this.f5406g = z10;
            d(new HashSet());
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonToggleGroupStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i9) {
        int i10 = f5401p;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.f5402a = new ArrayList();
        this.f5403b = new w9.a(this);
        this.c = new LinkedHashSet();
        this.d = new d(this);
        this.f5405f = false;
        this.f5409j = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(getContext(), attributeSet, R$styleable.MaterialButtonToggleGroup, i9, i10, new int[0]);
        setSingleSelection(typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialButtonToggleGroup_singleSelection, false));
        this.f5408i = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialButtonToggleGroup_checkedButton, -1);
        this.f5407h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialButtonToggleGroup_selectionRequired, false);
        setChildrenDrawingOrderEnabled(true);
        typedArrayObtainStyledAttributes.recycle();
        WeakHashMap weakHashMap = t0.f1408a;
        e0.s(this, 1);
    }

    public void setSingleSelection(int i9) {
        setSingleSelection(getResources().getBoolean(i9));
    }
}
