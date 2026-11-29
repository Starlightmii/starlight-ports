package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.appcompat.widget.g3;
import androidx.core.view.k0;
import androidx.core.view.t0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements Cloneable {
    static final boolean DBG = false;
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    private static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    private static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    private static final String MATCH_NAME_STR = "name";
    private ArrayList<w> mEndValuesList;
    private n mEpicenterCallback;
    private k.b mNameOverrides;
    u mPropagation;
    private ArrayList<w> mStartValuesList;
    private static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    private static final j STRAIGHT_PATH_MOTION = new k();
    private static ThreadLocal<k.b> sRunningAnimators = new ThreadLocal<>();
    private String mName = getClass().getName();
    private long mStartDelay = -1;
    long mDuration = -1;
    private TimeInterpolator mInterpolator = null;
    ArrayList<Integer> mTargetIds = new ArrayList<>();
    ArrayList<View> mTargets = new ArrayList<>();
    private ArrayList<String> mTargetNames = null;
    private ArrayList<Class<?>> mTargetTypes = null;
    private ArrayList<Integer> mTargetIdExcludes = null;
    private ArrayList<View> mTargetExcludes = null;
    private ArrayList<Class<?>> mTargetTypeExcludes = null;
    private ArrayList<String> mTargetNameExcludes = null;
    private ArrayList<Integer> mTargetIdChildExcludes = null;
    private ArrayList<View> mTargetChildExcludes = null;
    private ArrayList<Class<?>> mTargetTypeChildExcludes = null;
    private x mStartValues = new x();
    private x mEndValues = new x();
    v mParent = null;
    private int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    private ViewGroup mSceneRoot = null;
    boolean mCanRemoveViews = false;
    ArrayList<Animator> mCurrentAnimators = new ArrayList<>();
    private int mNumInstances = 0;
    private boolean mPaused = false;
    private boolean mEnded = false;
    private ArrayList<o> mListeners = null;
    private ArrayList<Animator> mAnimators = new ArrayList<>();
    private j mPathMotion = STRAIGHT_PATH_MOTION;

    public static void b(x xVar, View view, w wVar) {
        xVar.f2331a.put(view, wVar);
        int id2 = view.getId();
        if (id2 >= 0) {
            SparseArray sparseArray = xVar.f2332b;
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap weakHashMap = t0.f1408a;
        String strK = k0.k(view);
        if (strK != null) {
            k.b bVar = xVar.d;
            if (bVar.containsKey(strK)) {
                bVar.put(strK, null);
            } else {
                bVar.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                k.e eVar = xVar.c;
                if (eVar.f10562a) {
                    eVar.c();
                }
                if (k.d.b(eVar.f10563b, eVar.d, itemIdAtPosition) < 0) {
                    androidx.core.view.e0.r(view, true);
                    eVar.e(view, itemIdAtPosition);
                    return;
                }
                View view2 = (View) eVar.d(null, itemIdAtPosition);
                if (view2 != null) {
                    androidx.core.view.e0.r(view2, false);
                    eVar.e(null, itemIdAtPosition);
                }
            }
        }
    }

    public static k.b d() {
        k.b bVar = sRunningAnimators.get();
        if (bVar != null) {
            return bVar;
        }
        k.b bVar2 = new k.b();
        sRunningAnimators.set(bVar2);
        return bVar2;
    }

    public static boolean e(w wVar, w wVar2, String str) {
        Object obj = wVar.f2329a.get(str);
        Object obj2 = wVar2.f2329a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public p addListener(o oVar) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(oVar);
        return this;
    }

    public p addTarget(View view) {
        this.mTargets.add(view);
        return this;
    }

    public void animate(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(animator.getStartDelay() + getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new a2.y(this, 2));
        animator.start();
    }

    public final void c(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList<Integer> arrayList = this.mTargetIdExcludes;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
            ArrayList<View> arrayList2 = this.mTargetExcludes;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.mTargetTypeExcludes;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        if (this.mTargetTypeExcludes.get(i9).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    w wVar = new w(view);
                    if (z10) {
                        captureStartValues(wVar);
                    } else {
                        captureEndValues(wVar);
                    }
                    wVar.c.add(this);
                    capturePropagationValues(wVar);
                    if (z10) {
                        b(this.mStartValues, view, wVar);
                    } else {
                        b(this.mEndValues, view, wVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.mTargetIdChildExcludes;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                        ArrayList<View> arrayList5 = this.mTargetChildExcludes;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.mTargetTypeChildExcludes;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i10 = 0; i10 < size2; i10++) {
                                    if (this.mTargetTypeChildExcludes.get(i10).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                                c(viewGroup.getChildAt(i11), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    public void cancel() {
        for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
            this.mCurrentAnimators.get(size).cancel();
        }
        ArrayList<o> arrayList = this.mListeners;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
        int size2 = arrayList2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((o) arrayList2.get(i9)).d();
        }
    }

    public abstract void captureEndValues(w wVar);

    public void capturePropagationValues(w wVar) {
    }

    public abstract void captureStartValues(w wVar);

    public void captureValues(ViewGroup viewGroup, boolean z10) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        k.b bVar;
        clearValues(z10);
        if ((this.mTargetIds.size() > 0 || this.mTargets.size() > 0) && (((arrayList = this.mTargetNames) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetTypes) == null || arrayList2.isEmpty()))) {
            for (int i9 = 0; i9 < this.mTargetIds.size(); i9++) {
                View viewFindViewById = viewGroup.findViewById(this.mTargetIds.get(i9).intValue());
                if (viewFindViewById != null) {
                    w wVar = new w(viewFindViewById);
                    if (z10) {
                        captureStartValues(wVar);
                    } else {
                        captureEndValues(wVar);
                    }
                    wVar.c.add(this);
                    capturePropagationValues(wVar);
                    if (z10) {
                        b(this.mStartValues, viewFindViewById, wVar);
                    } else {
                        b(this.mEndValues, viewFindViewById, wVar);
                    }
                }
            }
            for (int i10 = 0; i10 < this.mTargets.size(); i10++) {
                View view = this.mTargets.get(i10);
                w wVar2 = new w(view);
                if (z10) {
                    captureStartValues(wVar2);
                } else {
                    captureEndValues(wVar2);
                }
                wVar2.c.add(this);
                capturePropagationValues(wVar2);
                if (z10) {
                    b(this.mStartValues, view, wVar2);
                } else {
                    b(this.mEndValues, view, wVar2);
                }
            }
        } else {
            c(viewGroup, z10);
        }
        if (z10 || (bVar = this.mNameOverrides) == null) {
            return;
        }
        int i11 = bVar.c;
        ArrayList arrayList3 = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList3.add(this.mStartValues.d.remove((String) this.mNameOverrides.h(i12)));
        }
        for (int i13 = 0; i13 < i11; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.mStartValues.d.put((String) this.mNameOverrides.j(i13), view2);
            }
        }
    }

    public void clearValues(boolean z10) {
        if (z10) {
            this.mStartValues.f2331a.clear();
            this.mStartValues.f2332b.clear();
            this.mStartValues.c.b();
        } else {
            this.mEndValues.f2331a.clear();
            this.mEndValues.f2332b.clear();
            this.mEndValues.c.b();
        }
    }

    public Animator createAnimator(ViewGroup viewGroup, w wVar, w wVar2) {
        return null;
    }

    public void createAnimators(ViewGroup viewGroup, x xVar, x xVar2, ArrayList<w> arrayList, ArrayList<w> arrayList2) {
        Animator animatorCreateAnimator;
        int i9;
        View view;
        w wVar;
        Animator animator;
        k.b bVarD = d();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            w wVar2 = arrayList.get(i10);
            w wVar3 = arrayList2.get(i10);
            w wVar4 = null;
            if (wVar2 != null && !wVar2.c.contains(this)) {
                wVar2 = null;
            }
            if (wVar3 != null && !wVar3.c.contains(this)) {
                wVar3 = null;
            }
            if (!(wVar2 == null && wVar3 == null) && ((wVar2 == null || wVar3 == null || isTransitionRequired(wVar2, wVar3)) && (animatorCreateAnimator = createAnimator(viewGroup, wVar2, wVar3)) != null)) {
                if (wVar3 != null) {
                    String[] transitionProperties = getTransitionProperties();
                    view = wVar3.f2330b;
                    if (transitionProperties == null || transitionProperties.length <= 0) {
                        i9 = size;
                        wVar = null;
                    } else {
                        wVar = new w(view);
                        w wVar5 = (w) xVar2.f2331a.getOrDefault(view, null);
                        if (wVar5 != null) {
                            int i11 = 0;
                            while (i11 < transitionProperties.length) {
                                HashMap map = wVar.f2329a;
                                int i12 = size;
                                String str = transitionProperties[i11];
                                map.put(str, wVar5.f2329a.get(str));
                                i11++;
                                size = i12;
                            }
                        }
                        i9 = size;
                        int i13 = bVarD.c;
                        int i14 = 0;
                        while (true) {
                            if (i14 < i13) {
                                animator = null;
                                m mVar = (m) bVarD.getOrDefault((Animator) bVarD.h(i14), null);
                                if (mVar.c != null && mVar.f2317a == view && mVar.f2318b.equals(getName()) && mVar.c.equals(wVar)) {
                                    break;
                                } else {
                                    i14++;
                                }
                            }
                        }
                        animatorCreateAnimator = animator;
                        wVar4 = wVar;
                    }
                    animator = animatorCreateAnimator;
                    animatorCreateAnimator = animator;
                    wVar4 = wVar;
                } else {
                    i9 = size;
                    view = wVar2.f2330b;
                }
                if (animatorCreateAnimator != null) {
                    String name = getName();
                    g3 g3Var = y.f2333a;
                    e0 e0Var = new e0(viewGroup);
                    m mVar2 = new m();
                    mVar2.f2317a = view;
                    mVar2.f2318b = name;
                    mVar2.c = wVar4;
                    mVar2.d = e0Var;
                    mVar2.f2319e = this;
                    bVarD.put(animatorCreateAnimator, mVar2);
                    this.mAnimators.add(animatorCreateAnimator);
                }
            } else {
                i9 = size;
            }
            i10++;
            size = i9;
        }
        if (sparseIntArray.size() != 0) {
            for (int i15 = 0; i15 < sparseIntArray.size(); i15++) {
                Animator animator2 = this.mAnimators.get(sparseIntArray.keyAt(i15));
                animator2.setStartDelay(animator2.getStartDelay() + (((long) sparseIntArray.valueAt(i15)) - Long.MAX_VALUE));
            }
        }
    }

    public void end() {
        int i9 = this.mNumInstances - 1;
        this.mNumInstances = i9;
        if (i9 == 0) {
            ArrayList<o> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((o) arrayList2.get(i10)).e(this);
                }
            }
            for (int i11 = 0; i11 < this.mStartValues.c.f(); i11++) {
                View view = (View) this.mStartValues.c.g(i11);
                if (view != null) {
                    WeakHashMap weakHashMap = t0.f1408a;
                    androidx.core.view.e0.r(view, false);
                }
            }
            for (int i12 = 0; i12 < this.mEndValues.c.f(); i12++) {
                View view2 = (View) this.mEndValues.c.g(i12);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = t0.f1408a;
                    androidx.core.view.e0.r(view2, false);
                }
            }
            this.mEnded = true;
        }
    }

    public p excludeChildren(View view, boolean z10) {
        ArrayList<View> arrayListB = this.mTargetChildExcludes;
        if (view != null) {
            arrayListB = z10 ? v6.a.b(view, arrayListB) : v6.a.X(view, arrayListB);
        }
        this.mTargetChildExcludes = arrayListB;
        return this;
    }

    public p excludeTarget(View view, boolean z10) {
        ArrayList<View> arrayListB = this.mTargetExcludes;
        if (view != null) {
            arrayListB = z10 ? v6.a.b(view, arrayListB) : v6.a.X(view, arrayListB);
        }
        this.mTargetExcludes = arrayListB;
        return this;
    }

    public void forceToEnd(ViewGroup viewGroup) {
        e0 e0Var;
        k.b bVarD = d();
        int i9 = bVarD.c;
        if (viewGroup == null || i9 == 0) {
            return;
        }
        g3 g3Var = y.f2333a;
        WindowId windowId = viewGroup.getWindowId();
        k.b bVar = new k.b(bVarD);
        bVarD.clear();
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            m mVar = (m) bVar.j(i10);
            if (mVar.f2317a != null && (e0Var = mVar.d) != null && e0Var.f2304a.equals(windowId)) {
                ((Animator) bVar.h(i10)).end();
            }
        }
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Rect getEpicenter() {
        return null;
    }

    public n getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    public w getMatchedTransitionValues(View view, boolean z10) {
        v vVar = this.mParent;
        if (vVar != null) {
            return vVar.getMatchedTransitionValues(view, z10);
        }
        ArrayList<w> arrayList = z10 ? this.mStartValuesList : this.mEndValuesList;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            }
            w wVar = arrayList.get(i9);
            if (wVar == null) {
                return null;
            }
            if (wVar.f2330b == view) {
                break;
            }
            i9++;
        }
        if (i9 >= 0) {
            return (z10 ? this.mEndValuesList : this.mStartValuesList).get(i9);
        }
        return null;
    }

    public String getName() {
        return this.mName;
    }

    public j getPathMotion() {
        return this.mPathMotion;
    }

    public u getPropagation() {
        return null;
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    public List<String> getTargetNames() {
        return this.mTargetNames;
    }

    public List<Class<?>> getTargetTypes() {
        return this.mTargetTypes;
    }

    public List<View> getTargets() {
        return this.mTargets;
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public w getTransitionValues(View view, boolean z10) {
        v vVar = this.mParent;
        if (vVar != null) {
            return vVar.getTransitionValues(view, z10);
        }
        return (w) (z10 ? this.mStartValues : this.mEndValues).f2331a.getOrDefault(view, null);
    }

    public boolean isTransitionRequired(w wVar, w wVar2) {
        if (wVar == null || wVar2 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties == null) {
            Iterator it = wVar.f2329a.keySet().iterator();
            while (it.hasNext()) {
                if (e(wVar, wVar2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : transitionProperties) {
            if (!e(wVar, wVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public boolean isValidTarget(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id2 = view.getId();
        ArrayList<Integer> arrayList3 = this.mTargetIdExcludes;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.mTargetExcludes;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.mTargetTypeExcludes;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (this.mTargetTypeExcludes.get(i9).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetNameExcludes != null) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (k0.k(view) != null && this.mTargetNameExcludes.contains(k0.k(view))) {
                return false;
            }
        }
        if ((this.mTargetIds.size() == 0 && this.mTargets.size() == 0 && (((arrayList = this.mTargetTypes) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetNames) == null || arrayList2.isEmpty()))) || this.mTargetIds.contains(Integer.valueOf(id2)) || this.mTargets.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.mTargetNames;
        if (arrayList6 != null) {
            WeakHashMap weakHashMap2 = t0.f1408a;
            if (arrayList6.contains(k0.k(view))) {
                return true;
            }
        }
        if (this.mTargetTypes != null) {
            for (int i10 = 0; i10 < this.mTargetTypes.size(); i10++) {
                if (this.mTargetTypes.get(i10).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void pause(View view) {
        e0 e0Var;
        if (this.mEnded) {
            return;
        }
        k.b bVarD = d();
        int i9 = bVarD.c;
        g3 g3Var = y.f2333a;
        WindowId windowId = view.getWindowId();
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            m mVar = (m) bVarD.j(i10);
            if (mVar.f2317a != null && (e0Var = mVar.d) != null && e0Var.f2304a.equals(windowId)) {
                ((Animator) bVarD.h(i10)).pause();
            }
        }
        ArrayList<o> arrayList = this.mListeners;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((o) arrayList2.get(i11)).b();
            }
        }
        this.mPaused = true;
    }

    public void playTransition(ViewGroup viewGroup) {
        m mVar;
        View view;
        e0 e0Var;
        w wVar;
        View view2;
        this.mStartValuesList = new ArrayList<>();
        this.mEndValuesList = new ArrayList<>();
        x xVar = this.mStartValues;
        x xVar2 = this.mEndValues;
        k.b bVar = new k.b(xVar.f2331a);
        k.b bVar2 = new k.b(xVar2.f2331a);
        int i9 = 0;
        while (true) {
            int[] iArr = this.mMatchOrder;
            Object obj = null;
            if (i9 >= iArr.length) {
                break;
            }
            int i10 = iArr[i9];
            if (i10 == 1) {
                for (int i11 = bVar.c - 1; i11 >= 0; i11--) {
                    View view3 = (View) bVar.h(i11);
                    if (view3 != null && isValidTarget(view3) && (wVar = (w) bVar2.remove(view3)) != null && isValidTarget(wVar.f2330b)) {
                        this.mStartValuesList.add((w) bVar.i(i11));
                        this.mEndValuesList.add(wVar);
                    }
                }
            } else if (i10 == 2) {
                k.b bVar3 = xVar.d;
                int i12 = bVar3.c;
                for (int i13 = 0; i13 < i12; i13++) {
                    View view4 = (View) bVar3.j(i13);
                    if (view4 != null && isValidTarget(view4)) {
                        View view5 = (View) xVar2.d.getOrDefault(bVar3.h(i13), null);
                        if (view5 != null && isValidTarget(view5)) {
                            w wVar2 = (w) bVar.getOrDefault(view4, null);
                            w wVar3 = (w) bVar2.getOrDefault(view5, null);
                            if (wVar2 != null && wVar3 != null) {
                                this.mStartValuesList.add(wVar2);
                                this.mEndValuesList.add(wVar3);
                                bVar.remove(view4);
                                bVar2.remove(view5);
                            }
                        }
                    }
                }
            } else if (i10 == 3) {
                SparseArray sparseArray = xVar.f2332b;
                SparseArray sparseArray2 = xVar2.f2332b;
                int size = sparseArray.size();
                int i14 = 0;
                while (i14 < size) {
                    View view6 = (View) sparseArray.valueAt(i14);
                    if (view6 != null && isValidTarget(view6) && (view2 = (View) sparseArray2.get(sparseArray.keyAt(i14))) != null && isValidTarget(view2)) {
                        w wVar4 = (w) bVar.getOrDefault(view6, obj);
                        w wVar5 = (w) bVar2.getOrDefault(view2, obj);
                        if (wVar4 != null && wVar5 != null) {
                            this.mStartValuesList.add(wVar4);
                            this.mEndValuesList.add(wVar5);
                            bVar.remove(view6);
                            bVar2.remove(view2);
                        }
                    }
                    i14++;
                    obj = null;
                }
            } else if (i10 == 4) {
                k.e eVar = xVar.c;
                int iF = eVar.f();
                for (int i15 = 0; i15 < iF; i15++) {
                    View view7 = (View) eVar.g(i15);
                    if (view7 != null && isValidTarget(view7)) {
                        if (eVar.f10562a) {
                            eVar.c();
                        }
                        View view8 = (View) xVar2.c.d(null, eVar.f10563b[i15]);
                        if (view8 != null && isValidTarget(view8)) {
                            w wVar6 = (w) bVar.getOrDefault(view7, null);
                            w wVar7 = (w) bVar2.getOrDefault(view8, null);
                            if (wVar6 != null && wVar7 != null) {
                                this.mStartValuesList.add(wVar6);
                                this.mEndValuesList.add(wVar7);
                                bVar.remove(view7);
                                bVar2.remove(view8);
                            }
                        }
                    }
                }
            }
            i9++;
        }
        for (int i16 = 0; i16 < bVar.c; i16++) {
            w wVar8 = (w) bVar.j(i16);
            if (isValidTarget(wVar8.f2330b)) {
                this.mStartValuesList.add(wVar8);
                this.mEndValuesList.add(null);
            }
        }
        for (int i17 = 0; i17 < bVar2.c; i17++) {
            w wVar9 = (w) bVar2.j(i17);
            if (isValidTarget(wVar9.f2330b)) {
                this.mEndValuesList.add(wVar9);
                this.mStartValuesList.add(null);
            }
        }
        k.b bVarD = d();
        int i18 = bVarD.c;
        g3 g3Var = y.f2333a;
        WindowId windowId = viewGroup.getWindowId();
        for (int i19 = i18 - 1; i19 >= 0; i19--) {
            Animator animator = (Animator) bVarD.h(i19);
            if (animator != null && (mVar = (m) bVarD.getOrDefault(animator, null)) != null && (view = mVar.f2317a) != null && (e0Var = mVar.d) != null && e0Var.f2304a.equals(windowId)) {
                w transitionValues = getTransitionValues(view, true);
                w matchedTransitionValues = getMatchedTransitionValues(view, true);
                if (transitionValues == null && matchedTransitionValues == null) {
                    matchedTransitionValues = (w) this.mEndValues.f2331a.getOrDefault(view, null);
                }
                if ((transitionValues != null || matchedTransitionValues != null) && mVar.f2319e.isTransitionRequired(mVar.c, matchedTransitionValues)) {
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        bVarD.remove(animator);
                    }
                }
            }
        }
        createAnimators(viewGroup, this.mStartValues, this.mEndValues, this.mStartValuesList, this.mEndValuesList);
        runAnimators();
    }

    public p removeListener(o oVar) {
        ArrayList<o> arrayList = this.mListeners;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(oVar);
        if (this.mListeners.size() == 0) {
            this.mListeners = null;
        }
        return this;
    }

    public p removeTarget(View view) {
        this.mTargets.remove(view);
        return this;
    }

    public void resume(View view) {
        e0 e0Var;
        if (this.mPaused) {
            if (!this.mEnded) {
                k.b bVarD = d();
                int i9 = bVarD.c;
                g3 g3Var = y.f2333a;
                WindowId windowId = view.getWindowId();
                for (int i10 = i9 - 1; i10 >= 0; i10--) {
                    m mVar = (m) bVarD.j(i10);
                    if (mVar.f2317a != null && (e0Var = mVar.d) != null && e0Var.f2304a.equals(windowId)) {
                        ((Animator) bVarD.h(i10)).resume();
                    }
                }
                ArrayList<o> arrayList = this.mListeners;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ((o) arrayList2.get(i11)).c();
                    }
                }
            }
            this.mPaused = false;
        }
    }

    public void runAnimators() {
        start();
        k.b bVarD = d();
        for (Animator animator : this.mAnimators) {
            if (bVarD.containsKey(animator)) {
                start();
                if (animator != null) {
                    animator.addListener(new l(this, bVarD));
                    animate(animator);
                }
            }
        }
        this.mAnimators.clear();
        end();
    }

    public void setCanRemoveViews(boolean z10) {
        this.mCanRemoveViews = z10;
    }

    public p setDuration(long j2) {
        this.mDuration = j2;
        return this;
    }

    public void setEpicenterCallback(n nVar) {
    }

    public p setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.mMatchOrder = DEFAULT_MATCH_ORDER;
            return;
        }
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int i10 = iArr[i9];
            if (i10 < 1 || i10 > 4) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            for (int i11 = 0; i11 < i9; i11++) {
                if (iArr[i11] == i10) {
                    throw new IllegalArgumentException("matches contains a duplicate value");
                }
            }
        }
        this.mMatchOrder = (int[]) iArr.clone();
    }

    public void setPathMotion(j jVar) {
        if (jVar == null) {
            this.mPathMotion = STRAIGHT_PATH_MOTION;
        } else {
            this.mPathMotion = jVar;
        }
    }

    public void setPropagation(u uVar) {
    }

    public p setSceneRoot(ViewGroup viewGroup) {
        this.mSceneRoot = viewGroup;
        return this;
    }

    public p setStartDelay(long j2) {
        this.mStartDelay = j2;
        return this;
    }

    public void start() {
        if (this.mNumInstances == 0) {
            ArrayList<o> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((o) arrayList2.get(i9)).a();
                }
            }
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public String toString(String str) {
        StringBuilder sbS = androidx.view.e.s(str);
        sbS.append(getClass().getSimpleName());
        sbS.append("@");
        sbS.append(Integer.toHexString(hashCode()));
        sbS.append(": ");
        String string = sbS.toString();
        if (this.mDuration != -1) {
            string = androidx.view.e.n(androidx.view.e.u(string, "dur("), this.mDuration, ") ");
        }
        if (this.mStartDelay != -1) {
            string = androidx.view.e.n(androidx.view.e.u(string, "dly("), this.mStartDelay, ") ");
        }
        if (this.mInterpolator != null) {
            StringBuilder sbU = androidx.view.e.u(string, "interp(");
            sbU.append(this.mInterpolator);
            sbU.append(") ");
            string = sbU.toString();
        }
        if (this.mTargetIds.size() <= 0 && this.mTargets.size() <= 0) {
            return string;
        }
        String strL = androidx.view.e.l(string, "tgts(");
        if (this.mTargetIds.size() > 0) {
            for (int i9 = 0; i9 < this.mTargetIds.size(); i9++) {
                if (i9 > 0) {
                    strL = androidx.view.e.l(strL, ", ");
                }
                StringBuilder sbS2 = androidx.view.e.s(strL);
                sbS2.append(this.mTargetIds.get(i9));
                strL = sbS2.toString();
            }
        }
        if (this.mTargets.size() > 0) {
            for (int i10 = 0; i10 < this.mTargets.size(); i10++) {
                if (i10 > 0) {
                    strL = androidx.view.e.l(strL, ", ");
                }
                StringBuilder sbS3 = androidx.view.e.s(strL);
                sbS3.append(this.mTargets.get(i10));
                strL = sbS3.toString();
            }
        }
        return androidx.view.e.l(strL, ")");
    }

    public p addTarget(int i9) {
        if (i9 != 0) {
            this.mTargetIds.add(Integer.valueOf(i9));
        }
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public p mo1clone() {
        try {
            p pVar = (p) super.clone();
            pVar.mAnimators = new ArrayList<>();
            pVar.mStartValues = new x();
            pVar.mEndValues = new x();
            pVar.mStartValuesList = null;
            pVar.mEndValuesList = null;
            return pVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public p removeTarget(int i9) {
        if (i9 != 0) {
            this.mTargetIds.remove(Integer.valueOf(i9));
        }
        return this;
    }

    public p addTarget(String str) {
        if (this.mTargetNames == null) {
            this.mTargetNames = new ArrayList<>();
        }
        this.mTargetNames.add(str);
        return this;
    }

    public p removeTarget(String str) {
        ArrayList<String> arrayList = this.mTargetNames;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    public p excludeChildren(int i9, boolean z10) {
        ArrayList<Integer> arrayListX = this.mTargetIdChildExcludes;
        if (i9 > 0) {
            if (z10) {
                arrayListX = v6.a.b(Integer.valueOf(i9), arrayListX);
            } else {
                arrayListX = v6.a.X(Integer.valueOf(i9), arrayListX);
            }
        }
        this.mTargetIdChildExcludes = arrayListX;
        return this;
    }

    public p excludeTarget(int i9, boolean z10) {
        ArrayList<Integer> arrayListX = this.mTargetIdExcludes;
        if (i9 > 0) {
            if (z10) {
                arrayListX = v6.a.b(Integer.valueOf(i9), arrayListX);
            } else {
                arrayListX = v6.a.X(Integer.valueOf(i9), arrayListX);
            }
        }
        this.mTargetIdExcludes = arrayListX;
        return this;
    }

    public p removeTarget(Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.mTargetTypes;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    public p addTarget(Class<?> cls) {
        if (this.mTargetTypes == null) {
            this.mTargetTypes = new ArrayList<>();
        }
        this.mTargetTypes.add(cls);
        return this;
    }

    public p excludeChildren(Class<?> cls, boolean z10) {
        ArrayList<Class<?>> arrayListX = this.mTargetTypeChildExcludes;
        if (cls != null) {
            if (z10) {
                arrayListX = v6.a.b(cls, arrayListX);
            } else {
                arrayListX = v6.a.X(cls, arrayListX);
            }
        }
        this.mTargetTypeChildExcludes = arrayListX;
        return this;
    }

    public p excludeTarget(String str, boolean z10) {
        ArrayList<String> arrayListX = this.mTargetNameExcludes;
        if (str != null) {
            if (z10) {
                arrayListX = v6.a.b(str, arrayListX);
            } else {
                arrayListX = v6.a.X(str, arrayListX);
            }
        }
        this.mTargetNameExcludes = arrayListX;
        return this;
    }

    public p excludeTarget(Class<?> cls, boolean z10) {
        ArrayList<Class<?>> arrayListX = this.mTargetTypeExcludes;
        if (cls != null) {
            if (z10) {
                arrayListX = v6.a.b(cls, arrayListX);
            } else {
                arrayListX = v6.a.X(cls, arrayListX);
            }
        }
        this.mTargetTypeExcludes = arrayListX;
        return this;
    }

    public String toString() {
        return toString("");
    }
}
