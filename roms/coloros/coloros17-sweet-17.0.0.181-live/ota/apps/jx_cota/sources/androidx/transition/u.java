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
import androidx.appcompat.widget.f3;
import i0.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class u implements Cloneable {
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
    private ArrayList<b0> mEndValuesList;
    private s mEpicenterCallback;
    private l.b mNameOverrides;
    z mPropagation;
    private ArrayList<b0> mStartValuesList;
    private static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    private static final o STRAIGHT_PATH_MOTION = new p();
    private static ThreadLocal<l.b> sRunningAnimators = new ThreadLocal<>();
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
    private c0 mStartValues = new c0();
    private c0 mEndValues = new c0();
    a0 mParent = null;
    private int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    boolean mCanRemoveViews = false;
    ArrayList<Animator> mCurrentAnimators = new ArrayList<>();
    private int mNumInstances = 0;
    private boolean mPaused = false;
    private boolean mEnded = false;
    private ArrayList<t> mListeners = null;
    private ArrayList<Animator> mAnimators = new ArrayList<>();
    private o mPathMotion = STRAIGHT_PATH_MOTION;

    public static void a(c0 c0Var, View view, b0 b0Var) {
        c0Var.f2155a.put(view, b0Var);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = c0Var.f2156b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = o0.f6329a;
        String strK = i0.f0.k(view);
        if (strK != null) {
            l.b bVar = c0Var.d;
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
                l.e eVar = c0Var.f2157c;
                if (eVar.f6847a) {
                    eVar.b();
                }
                if (l.d.b(eVar.f6848b, eVar.d, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    eVar.e(view, itemIdAtPosition);
                    return;
                }
                View view2 = (View) eVar.c(itemIdAtPosition, null);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    eVar.e(null, itemIdAtPosition);
                }
            }
        }
    }

    public static l.b c() {
        l.b bVar = sRunningAnimators.get();
        if (bVar != null) {
            return bVar;
        }
        l.b bVar2 = new l.b();
        sRunningAnimators.set(bVar2);
        return bVar2;
    }

    public static boolean d(b0 b0Var, b0 b0Var2, String str) {
        Object obj = b0Var.f2152a.get(str);
        Object obj2 = b0Var2.f2152a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public u addListener(t tVar) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(tVar);
        return this;
    }

    public u addTarget(View view) {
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
        animator.addListener(new androidx.appcompat.widget.d(1, this));
        animator.start();
    }

    public final void b(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.mTargetIdExcludes;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.mTargetExcludes;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.mTargetTypeExcludes;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        if (this.mTargetTypeExcludes.get(i7).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    b0 b0Var = new b0(view);
                    if (z10) {
                        captureStartValues(b0Var);
                    } else {
                        captureEndValues(b0Var);
                    }
                    b0Var.f2154c.add(this);
                    capturePropagationValues(b0Var);
                    if (z10) {
                        a(this.mStartValues, view, b0Var);
                    } else {
                        a(this.mEndValues, view, b0Var);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.mTargetIdChildExcludes;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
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
                                b(viewGroup.getChildAt(i11), z10);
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
        ArrayList<t> arrayList = this.mListeners;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
        int size2 = arrayList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((t) arrayList2.get(i7)).d();
        }
    }

    public abstract void captureEndValues(b0 b0Var);

    public void capturePropagationValues(b0 b0Var) {
    }

    public abstract void captureStartValues(b0 b0Var);

    public void captureValues(ViewGroup viewGroup, boolean z10) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        l.b bVar;
        clearValues(z10);
        if ((this.mTargetIds.size() > 0 || this.mTargets.size() > 0) && (((arrayList = this.mTargetNames) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetTypes) == null || arrayList2.isEmpty()))) {
            for (int i7 = 0; i7 < this.mTargetIds.size(); i7++) {
                View viewFindViewById = viewGroup.findViewById(this.mTargetIds.get(i7).intValue());
                if (viewFindViewById != null) {
                    b0 b0Var = new b0(viewFindViewById);
                    if (z10) {
                        captureStartValues(b0Var);
                    } else {
                        captureEndValues(b0Var);
                    }
                    b0Var.f2154c.add(this);
                    capturePropagationValues(b0Var);
                    if (z10) {
                        a(this.mStartValues, viewFindViewById, b0Var);
                    } else {
                        a(this.mEndValues, viewFindViewById, b0Var);
                    }
                }
            }
            for (int i10 = 0; i10 < this.mTargets.size(); i10++) {
                View view = this.mTargets.get(i10);
                b0 b0Var2 = new b0(view);
                if (z10) {
                    captureStartValues(b0Var2);
                } else {
                    captureEndValues(b0Var2);
                }
                b0Var2.f2154c.add(this);
                capturePropagationValues(b0Var2);
                if (z10) {
                    a(this.mStartValues, view, b0Var2);
                } else {
                    a(this.mEndValues, view, b0Var2);
                }
            }
        } else {
            b(viewGroup, z10);
        }
        if (z10 || (bVar = this.mNameOverrides) == null) {
            return;
        }
        int i11 = bVar.f6872c;
        ArrayList arrayList3 = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList3.add(this.mStartValues.d.remove((String) this.mNameOverrides.h(i12)));
        }
        for (int i13 = 0; i13 < i11; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.mStartValues.d.put((String) this.mNameOverrides.l(i13), view2);
            }
        }
    }

    public void clearValues(boolean z10) {
        if (z10) {
            this.mStartValues.f2155a.clear();
            this.mStartValues.f2156b.clear();
            this.mStartValues.f2157c.a();
        } else {
            this.mEndValues.f2155a.clear();
            this.mEndValues.f2156b.clear();
            this.mEndValues.f2157c.a();
        }
    }

    public Animator createAnimator(ViewGroup viewGroup, b0 b0Var, b0 b0Var2) {
        return null;
    }

    public void createAnimators(ViewGroup viewGroup, c0 c0Var, c0 c0Var2, ArrayList<b0> arrayList, ArrayList<b0> arrayList2) {
        Animator animatorCreateAnimator;
        int i7;
        View view;
        b0 b0Var;
        Animator animator;
        b0 b0Var2;
        l.b bVarC = c();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            b0 b0Var3 = arrayList.get(i10);
            b0 b0Var4 = arrayList2.get(i10);
            if (b0Var3 != null && !b0Var3.f2154c.contains(this)) {
                b0Var3 = null;
            }
            if (b0Var4 != null && !b0Var4.f2154c.contains(this)) {
                b0Var4 = null;
            }
            if (!(b0Var3 == null && b0Var4 == null) && ((b0Var3 == null || b0Var4 == null || isTransitionRequired(b0Var3, b0Var4)) && (animatorCreateAnimator = createAnimator(viewGroup, b0Var3, b0Var4)) != null)) {
                if (b0Var4 != null) {
                    String[] transitionProperties = getTransitionProperties();
                    view = b0Var4.f2153b;
                    if (transitionProperties != null && transitionProperties.length > 0) {
                        b0Var2 = new b0(view);
                        b0 b0Var5 = (b0) c0Var2.f2155a.getOrDefault(view, null);
                        if (b0Var5 != null) {
                            int i11 = 0;
                            while (i11 < transitionProperties.length) {
                                HashMap map = b0Var2.f2152a;
                                int i12 = size;
                                String str = transitionProperties[i11];
                                map.put(str, b0Var5.f2152a.get(str));
                                i11++;
                                size = i12;
                            }
                        }
                        i7 = size;
                        int i13 = bVarC.f6872c;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= i13) {
                                animator = animatorCreateAnimator;
                                break;
                            }
                            r rVar = (r) bVarC.getOrDefault((Animator) bVarC.h(i14), null);
                            if (rVar.f2206c != null && rVar.f2204a == view && rVar.f2205b.equals(getName()) && rVar.f2206c.equals(b0Var2)) {
                                animator = null;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        i7 = size;
                        animator = animatorCreateAnimator;
                        b0Var2 = null;
                    }
                    animatorCreateAnimator = animator;
                    b0Var = b0Var2;
                } else {
                    i7 = size;
                    view = b0Var3.f2153b;
                    b0Var = null;
                }
                if (animatorCreateAnimator != null) {
                    String name = getName();
                    f3 f3Var = d0.f2160a;
                    j0 j0Var = new j0(viewGroup);
                    r rVar2 = new r();
                    rVar2.f2204a = view;
                    rVar2.f2205b = name;
                    rVar2.f2206c = b0Var;
                    rVar2.d = j0Var;
                    rVar2.f2207e = this;
                    bVarC.put(animatorCreateAnimator, rVar2);
                    this.mAnimators.add(animatorCreateAnimator);
                }
            } else {
                i7 = size;
            }
            i10++;
            size = i7;
        }
        if (sparseIntArray.size() != 0) {
            for (int i15 = 0; i15 < sparseIntArray.size(); i15++) {
                Animator animator2 = this.mAnimators.get(sparseIntArray.keyAt(i15));
                animator2.setStartDelay(animator2.getStartDelay() + (((long) sparseIntArray.valueAt(i15)) - Long.MAX_VALUE));
            }
        }
    }

    public void end() {
        int i7 = this.mNumInstances - 1;
        this.mNumInstances = i7;
        if (i7 == 0) {
            ArrayList<t> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((t) arrayList2.get(i10)).e(this);
                }
            }
            for (int i11 = 0; i11 < this.mStartValues.f2157c.f(); i11++) {
                View view = (View) this.mStartValues.f2157c.g(i11);
                if (view != null) {
                    WeakHashMap weakHashMap = o0.f6329a;
                    view.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.mEndValues.f2157c.f(); i12++) {
                View view2 = (View) this.mEndValues.f2157c.g(i12);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = o0.f6329a;
                    view2.setHasTransientState(false);
                }
            }
            this.mEnded = true;
        }
    }

    public u excludeChildren(View view, boolean z10) {
        ArrayList<View> arrayListA = this.mTargetChildExcludes;
        if (view != null) {
            arrayListA = z10 ? t2.d.a(view, arrayListA) : t2.d.r(view, arrayListA);
        }
        this.mTargetChildExcludes = arrayListA;
        return this;
    }

    public u excludeTarget(View view, boolean z10) {
        ArrayList<View> arrayListA = this.mTargetExcludes;
        if (view != null) {
            arrayListA = z10 ? t2.d.a(view, arrayListA) : t2.d.r(view, arrayListA);
        }
        this.mTargetExcludes = arrayListA;
        return this;
    }

    public void forceToEnd(ViewGroup viewGroup) {
        l.b bVarC = c();
        int i7 = bVarC.f6872c;
        if (viewGroup == null || i7 == 0) {
            return;
        }
        f3 f3Var = d0.f2160a;
        WindowId windowId = viewGroup.getWindowId();
        l.b bVar = new l.b(bVarC);
        bVarC.clear();
        for (int i10 = i7 - 1; i10 >= 0; i10--) {
            r rVar = (r) bVar.l(i10);
            if (rVar.f2204a != null && rVar.d.f2194a.equals(windowId)) {
                ((Animator) bVar.h(i10)).end();
            }
        }
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Rect getEpicenter() {
        s sVar = this.mEpicenterCallback;
        if (sVar == null) {
            return null;
        }
        return sVar.a();
    }

    public s getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    public b0 getMatchedTransitionValues(View view, boolean z10) {
        a0 a0Var = this.mParent;
        if (a0Var != null) {
            return a0Var.getMatchedTransitionValues(view, z10);
        }
        ArrayList<b0> arrayList = z10 ? this.mStartValuesList : this.mEndValuesList;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                i7 = -1;
                break;
            }
            b0 b0Var = arrayList.get(i7);
            if (b0Var == null) {
                return null;
            }
            if (b0Var.f2153b == view) {
                break;
            }
            i7++;
        }
        if (i7 >= 0) {
            return (z10 ? this.mEndValuesList : this.mStartValuesList).get(i7);
        }
        return null;
    }

    public String getName() {
        return this.mName;
    }

    public o getPathMotion() {
        return this.mPathMotion;
    }

    public z getPropagation() {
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

    public b0 getTransitionValues(View view, boolean z10) {
        a0 a0Var = this.mParent;
        if (a0Var != null) {
            return a0Var.getTransitionValues(view, z10);
        }
        return (b0) (z10 ? this.mStartValues : this.mEndValues).f2155a.getOrDefault(view, null);
    }

    public boolean isTransitionRequired(b0 b0Var, b0 b0Var2) {
        if (b0Var != null && b0Var2 != null) {
            String[] transitionProperties = getTransitionProperties();
            if (transitionProperties != null) {
                for (String str : transitionProperties) {
                    if (d(b0Var, b0Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = b0Var.f2152a.keySet().iterator();
                while (it.hasNext()) {
                    if (d(b0Var, b0Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isValidTarget(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.mTargetIdExcludes;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.mTargetExcludes;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.mTargetTypeExcludes;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (this.mTargetTypeExcludes.get(i7).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetNameExcludes != null) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (i0.f0.k(view) != null && this.mTargetNameExcludes.contains(i0.f0.k(view))) {
                return false;
            }
        }
        if ((this.mTargetIds.size() == 0 && this.mTargets.size() == 0 && (((arrayList = this.mTargetTypes) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetNames) == null || arrayList2.isEmpty()))) || this.mTargetIds.contains(Integer.valueOf(id)) || this.mTargets.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.mTargetNames;
        if (arrayList6 != null) {
            WeakHashMap weakHashMap2 = o0.f6329a;
            if (arrayList6.contains(i0.f0.k(view))) {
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
        if (this.mEnded) {
            return;
        }
        for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
            this.mCurrentAnimators.get(size).pause();
        }
        ArrayList<t> arrayList = this.mListeners;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((t) arrayList2.get(i7)).a();
            }
        }
        this.mPaused = true;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v0, types: [androidx.transition.u] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean] */
    public void playTransition(ViewGroup viewGroup) {
        ?? r10;
        r rVar;
        View view;
        int i7;
        b0 b0Var;
        View view2;
        View view3;
        int i10 = 1;
        this.mStartValuesList = new ArrayList<>();
        this.mEndValuesList = new ArrayList<>();
        c0 c0Var = this.mStartValues;
        c0 c0Var2 = this.mEndValues;
        l.b bVar = new l.b(c0Var.f2155a);
        l.b bVar2 = new l.b(c0Var2.f2155a);
        int i11 = 0;
        while (true) {
            int[] iArr = this.mMatchOrder;
            if (i11 >= iArr.length) {
                break;
            }
            int i12 = iArr[i11];
            if (i12 == i10) {
                i7 = i10;
                for (int i13 = bVar.f6872c - 1; i13 >= 0; i13--) {
                    View view4 = (View) bVar.h(i13);
                    if (view4 != null && isValidTarget(view4) && (b0Var = (b0) bVar2.remove(view4)) != null && isValidTarget(b0Var.f2153b)) {
                        this.mStartValuesList.add((b0) bVar.j(i13));
                        this.mEndValuesList.add(b0Var);
                    }
                }
            } else if (i12 != 2) {
                if (i12 == 3) {
                    SparseArray sparseArray = c0Var.f2156b;
                    SparseArray sparseArray2 = c0Var2.f2156b;
                    int size = sparseArray.size();
                    int i14 = 0;
                    while (i14 < size) {
                        View view5 = (View) sparseArray.valueAt(i14);
                        if (view5 != null && isValidTarget(view5) && (view3 = (View) sparseArray2.get(sparseArray.keyAt(i14))) != null && isValidTarget(view3)) {
                            b0 b0Var2 = (b0) bVar.getOrDefault(view5, null);
                            b0 b0Var3 = (b0) bVar2.getOrDefault(view3, null);
                            if (b0Var2 != null && b0Var3 != null) {
                                this.mStartValuesList.add(b0Var2);
                                this.mEndValuesList.add(b0Var3);
                                bVar.remove(view5);
                                bVar2.remove(view3);
                            }
                        }
                        i14++;
                        i10 = i10;
                    }
                } else if (i12 == 4) {
                    l.e eVar = c0Var.f2157c;
                    int iF = eVar.f();
                    for (int i15 = 0; i15 < iF; i15 += i10) {
                        View view6 = (View) eVar.g(i15);
                        if (view6 != null && isValidTarget(view6)) {
                            View view7 = (View) c0Var2.f2157c.c(eVar.d(i15), null);
                            if (view7 != null && isValidTarget(view7)) {
                                b0 b0Var4 = (b0) bVar.getOrDefault(view6, null);
                                b0 b0Var5 = (b0) bVar2.getOrDefault(view7, null);
                                if (b0Var4 != null && b0Var5 != null) {
                                    this.mStartValuesList.add(b0Var4);
                                    this.mEndValuesList.add(b0Var5);
                                    bVar.remove(view6);
                                    bVar2.remove(view7);
                                }
                            }
                        }
                    }
                }
                i7 = i10;
            } else {
                i7 = i10;
                l.b bVar3 = c0Var.d;
                l.b bVar4 = c0Var2.d;
                int i16 = bVar3.f6872c;
                for (int i17 = 0; i17 < i16; i17++) {
                    View view8 = (View) bVar3.l(i17);
                    if (view8 != null && isValidTarget(view8) && (view2 = (View) bVar4.getOrDefault(bVar3.h(i17), null)) != null && isValidTarget(view2)) {
                        b0 b0Var6 = (b0) bVar.getOrDefault(view8, null);
                        b0 b0Var7 = (b0) bVar2.getOrDefault(view2, null);
                        if (b0Var6 != null && b0Var7 != null) {
                            this.mStartValuesList.add(b0Var6);
                            this.mEndValuesList.add(b0Var7);
                            bVar.remove(view8);
                            bVar2.remove(view2);
                        }
                    }
                }
            }
            i11++;
            i10 = i7;
        }
        ?? r16 = i10;
        for (int i18 = 0; i18 < bVar.f6872c; i18++) {
            b0 b0Var8 = (b0) bVar.l(i18);
            if (isValidTarget(b0Var8.f2153b)) {
                this.mStartValuesList.add(b0Var8);
                this.mEndValuesList.add(null);
            }
        }
        for (int i19 = 0; i19 < bVar2.f6872c; i19++) {
            b0 b0Var9 = (b0) bVar2.l(i19);
            if (isValidTarget(b0Var9.f2153b)) {
                this.mEndValuesList.add(b0Var9);
                this.mStartValuesList.add(null);
            }
        }
        l.b bVarC = c();
        int i20 = bVarC.f6872c;
        f3 f3Var = d0.f2160a;
        WindowId windowId = viewGroup.getWindowId();
        int i21 = i20 - 1;
        while (i21 >= 0) {
            Animator animator = (Animator) bVarC.h(i21);
            if (animator == null || (rVar = (r) bVarC.getOrDefault(animator, null)) == null || (view = rVar.f2204a) == null || !rVar.d.f2194a.equals(windowId)) {
                r10 = r16;
            } else {
                r10 = r16;
                b0 transitionValues = getTransitionValues(view, r10);
                b0 matchedTransitionValues = getMatchedTransitionValues(view, r10);
                if (transitionValues == null && matchedTransitionValues == null) {
                    matchedTransitionValues = (b0) this.mEndValues.f2155a.getOrDefault(view, null);
                }
                if ((transitionValues != null || matchedTransitionValues != null) && rVar.f2207e.isTransitionRequired(rVar.f2206c, matchedTransitionValues)) {
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        bVarC.remove(animator);
                    }
                }
            }
            i21--;
            r16 = r10;
        }
        createAnimators(viewGroup, this.mStartValues, this.mEndValues, this.mStartValuesList, this.mEndValuesList);
        runAnimators();
    }

    public u removeListener(t tVar) {
        ArrayList<t> arrayList = this.mListeners;
        if (arrayList != null) {
            arrayList.remove(tVar);
            if (this.mListeners.size() == 0) {
                this.mListeners = null;
            }
        }
        return this;
    }

    public u removeTarget(View view) {
        this.mTargets.remove(view);
        return this;
    }

    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
                    this.mCurrentAnimators.get(size).resume();
                }
                ArrayList<t> arrayList = this.mListeners;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                    int size2 = arrayList2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        ((t) arrayList2.get(i7)).c();
                    }
                }
            }
            this.mPaused = false;
        }
    }

    public void runAnimators() {
        start();
        l.b bVarC = c();
        ArrayList<Animator> arrayList = this.mAnimators;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Animator animator = arrayList.get(i7);
            i7++;
            Animator animator2 = animator;
            if (bVarC.containsKey(animator2)) {
                start();
                if (animator2 != null) {
                    animator2.addListener(new q(this, bVarC));
                    animate(animator2);
                }
            }
        }
        this.mAnimators.clear();
        end();
    }

    public void setCanRemoveViews(boolean z10) {
        this.mCanRemoveViews = z10;
    }

    public u setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public void setEpicenterCallback(s sVar) {
        this.mEpicenterCallback = sVar;
    }

    public u setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.mMatchOrder = DEFAULT_MATCH_ORDER;
            return;
        }
        for (int i7 = 0; i7 < iArr.length; i7++) {
            int i10 = iArr[i7];
            if (i10 < 1 || i10 > 4) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            for (int i11 = 0; i11 < i7; i11++) {
                if (iArr[i11] == i10) {
                    throw new IllegalArgumentException("matches contains a duplicate value");
                }
            }
        }
        this.mMatchOrder = (int[]) iArr.clone();
    }

    public void setPathMotion(o oVar) {
        if (oVar == null) {
            this.mPathMotion = STRAIGHT_PATH_MOTION;
        } else {
            this.mPathMotion = oVar;
        }
    }

    public void setPropagation(z zVar) {
    }

    public u setStartDelay(long j) {
        this.mStartDelay = j;
        return this;
    }

    public void start() {
        if (this.mNumInstances == 0) {
            ArrayList<t> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((t) arrayList2.get(i7)).b(this);
                }
            }
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public String toString(String str) {
        StringBuilder sbA = n.f.a(str);
        sbA.append(getClass().getSimpleName());
        sbA.append("@");
        sbA.append(Integer.toHexString(hashCode()));
        sbA.append(": ");
        String string = sbA.toString();
        if (this.mDuration != -1) {
            StringBuilder sbB = n.f.b(string, "dur(");
            sbB.append(this.mDuration);
            sbB.append(") ");
            string = sbB.toString();
        }
        if (this.mStartDelay != -1) {
            StringBuilder sbB2 = n.f.b(string, "dly(");
            sbB2.append(this.mStartDelay);
            sbB2.append(") ");
            string = sbB2.toString();
        }
        if (this.mInterpolator != null) {
            StringBuilder sbB3 = n.f.b(string, "interp(");
            sbB3.append(this.mInterpolator);
            sbB3.append(") ");
            string = sbB3.toString();
        }
        if (this.mTargetIds.size() <= 0 && this.mTargets.size() <= 0) {
            return string;
        }
        String strN = a0.c.n(string, "tgts(");
        if (this.mTargetIds.size() > 0) {
            for (int i7 = 0; i7 < this.mTargetIds.size(); i7++) {
                if (i7 > 0) {
                    strN = a0.c.n(strN, ", ");
                }
                StringBuilder sbA2 = n.f.a(strN);
                sbA2.append(this.mTargetIds.get(i7));
                strN = sbA2.toString();
            }
        }
        if (this.mTargets.size() > 0) {
            for (int i10 = 0; i10 < this.mTargets.size(); i10++) {
                if (i10 > 0) {
                    strN = a0.c.n(strN, ", ");
                }
                StringBuilder sbA3 = n.f.a(strN);
                sbA3.append(this.mTargets.get(i10));
                strN = sbA3.toString();
            }
        }
        return a0.c.n(strN, ")");
    }

    public u addTarget(int i7) {
        if (i7 != 0) {
            this.mTargetIds.add(Integer.valueOf(i7));
        }
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: clone */
    public u mo0clone() {
        try {
            u uVar = (u) super.clone();
            uVar.mAnimators = new ArrayList<>();
            uVar.mStartValues = new c0();
            uVar.mEndValues = new c0();
            uVar.mStartValuesList = null;
            uVar.mEndValuesList = null;
            return uVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public u removeTarget(int i7) {
        if (i7 != 0) {
            this.mTargetIds.remove(Integer.valueOf(i7));
        }
        return this;
    }

    public u addTarget(String str) {
        if (this.mTargetNames == null) {
            this.mTargetNames = new ArrayList<>();
        }
        this.mTargetNames.add(str);
        return this;
    }

    public u removeTarget(String str) {
        ArrayList<String> arrayList = this.mTargetNames;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    public u excludeChildren(int i7, boolean z10) {
        ArrayList<Integer> arrayListR = this.mTargetIdChildExcludes;
        if (i7 > 0) {
            if (z10) {
                arrayListR = t2.d.a(Integer.valueOf(i7), arrayListR);
            } else {
                arrayListR = t2.d.r(Integer.valueOf(i7), arrayListR);
            }
        }
        this.mTargetIdChildExcludes = arrayListR;
        return this;
    }

    public u excludeTarget(int i7, boolean z10) {
        ArrayList<Integer> arrayListR = this.mTargetIdExcludes;
        if (i7 > 0) {
            if (z10) {
                arrayListR = t2.d.a(Integer.valueOf(i7), arrayListR);
            } else {
                arrayListR = t2.d.r(Integer.valueOf(i7), arrayListR);
            }
        }
        this.mTargetIdExcludes = arrayListR;
        return this;
    }

    public u removeTarget(Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.mTargetTypes;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    public u addTarget(Class<?> cls) {
        if (this.mTargetTypes == null) {
            this.mTargetTypes = new ArrayList<>();
        }
        this.mTargetTypes.add(cls);
        return this;
    }

    public u excludeChildren(Class<?> cls, boolean z10) {
        ArrayList<Class<?>> arrayListR = this.mTargetTypeChildExcludes;
        if (cls != null) {
            if (z10) {
                arrayListR = t2.d.a(cls, arrayListR);
            } else {
                arrayListR = t2.d.r(cls, arrayListR);
            }
        }
        this.mTargetTypeChildExcludes = arrayListR;
        return this;
    }

    public u excludeTarget(String str, boolean z10) {
        ArrayList<String> arrayListR = this.mTargetNameExcludes;
        if (str != null) {
            if (z10) {
                arrayListR = t2.d.a(str, arrayListR);
            } else {
                arrayListR = t2.d.r(str, arrayListR);
            }
        }
        this.mTargetNameExcludes = arrayListR;
        return this;
    }

    public u excludeTarget(Class<?> cls, boolean z10) {
        ArrayList<Class<?>> arrayListR = this.mTargetTypeExcludes;
        if (cls != null) {
            if (z10) {
                arrayListR = t2.d.a(cls, arrayListR);
            } else {
                arrayListR = t2.d.r(cls, arrayListR);
            }
        }
        this.mTargetTypeExcludes = arrayListR;
        return this;
    }

    public String toString() {
        return toString("");
    }
}
