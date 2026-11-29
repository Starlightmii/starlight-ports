package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.R$id;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v0 f1603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fragment f1604c;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1605e = -1;

    public u0(e eVar, v0 v0Var, Fragment fragment) {
        this.f1602a = eVar;
        this.f1603b = v0Var;
        this.f1604c = fragment;
    }

    public final void a() {
        View view;
        View view2;
        v0 v0Var = this.f1603b;
        v0Var.getClass();
        Fragment fragment = this.f1604c;
        ViewGroup viewGroup = fragment.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) v0Var.f1610a;
            int iIndexOf = arrayList.indexOf(fragment);
            for (int i7 = iIndexOf - 1; i7 >= 0; i7--) {
                Fragment fragment2 = (Fragment) arrayList.get(i7);
                if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                Fragment fragment3 = (Fragment) arrayList.get(iIndexOf);
                if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        fragment.mContainer.addView(fragment.mView, iIndexOfChild);
    }

    public final void b() {
        boolean zG = p0.G(3);
        Fragment fragment = this.f1604c;
        if (zG) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        u0 u0Var = null;
        v0 v0Var = this.f1603b;
        if (fragment2 != null) {
            u0 u0Var2 = (u0) ((HashMap) v0Var.f1611b).get(fragment2.mWho);
            if (u0Var2 == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
            u0Var = u0Var2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (u0Var = (u0) ((HashMap) v0Var.f1611b).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(a0.c.q(sb, fragment.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (u0Var != null) {
            u0Var.j();
        }
        p0 p0Var = fragment.mFragmentManager;
        fragment.mHost = p0Var.f1583t;
        fragment.mParentFragment = p0Var.f1585v;
        e eVar = this.f1602a;
        eVar.g(false);
        fragment.performAttach();
        eVar.b(false);
    }

    public final int c() {
        k1 k1Var;
        Fragment fragment = this.f1604c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f1605e;
        int iOrdinal = fragment.mMaxState.ordinal();
        int i7 = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                iMin = Math.max(this.f1605e, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1605e < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            m mVarI = m.i(viewGroup, fragment.getParentFragmentManager());
            mVarI.getClass();
            k1 k1VarF = mVarI.f(fragment);
            int i10 = k1VarF != null ? k1VarF.f1546b : 0;
            ArrayList arrayList = mVarI.f1557c;
            int size = arrayList.size();
            while (true) {
                if (i7 >= size) {
                    k1Var = null;
                    break;
                }
                Object obj = arrayList.get(i7);
                i7++;
                k1Var = (k1) obj;
                if (k1Var.f1547c.equals(fragment) && !k1Var.f1549f) {
                    break;
                }
            }
            i7 = (k1Var == null || !(i10 == 0 || i10 == 1)) ? i10 : k1Var.f1546b;
        }
        if (i7 == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i7 == 3) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (p0.G(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + fragment);
        }
        return iMin;
    }

    public final void d() {
        boolean zG = p0.G(3);
        Fragment fragment = this.f1604c;
        if (zG) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            fragment.mState = 1;
        } else {
            e eVar = this.f1602a;
            eVar.h(false);
            fragment.performCreate(fragment.mSavedFragmentState);
            eVar.c(false);
        }
    }

    public final void e() {
        String resourceName;
        Fragment fragment = this.f1604c;
        if (fragment.mFromLayout) {
            return;
        }
        if (p0.G(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            int i7 = fragment.mContainerId;
            if (i7 == 0) {
                viewGroup = null;
            } else {
                if (i7 == -1) {
                    throw new IllegalArgumentException(a0.c.m("Cannot create fragment ", fragment, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.f1584u.b(i7);
                if (viewGroup == null) {
                    if (!fragment.mRestored) {
                        try {
                            resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    u0.c cVar = u0.d.f9512a;
                    u0.d.b(new u0.a(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    u0.d.a(fragment).getClass();
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, fragment.mSavedFragmentState);
        View view = fragment.mView;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R$id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                a();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            View view2 = fragment.mView;
            WeakHashMap weakHashMap = i0.o0.f6329a;
            if (view2.isAttachedToWindow()) {
                i0.d0.c(fragment.mView);
            } else {
                View view3 = fragment.mView;
                view3.addOnAttachStateChangeListener(new t0(view3));
            }
            fragment.performViewCreated();
            this.f1602a.m(false);
            int visibility = fragment.mView.getVisibility();
            fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
            if (fragment.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.setFocusedView(viewFindFocus);
                    if (p0.G(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    public final void f() {
        Fragment fragmentB;
        boolean zG = p0.G(3);
        Fragment fragment = this.f1604c;
        if (zG) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        boolean zIsChangingConfigurations = true;
        int i7 = 0;
        boolean z10 = fragment.mRemoving && !fragment.isInBackStack();
        v0 v0Var = this.f1603b;
        if (z10 && !fragment.mBeingSaved) {
        }
        if (!z10) {
            r0 r0Var = (r0) v0Var.d;
            if (!((r0Var.d.containsKey(fragment.mWho) && r0Var.f1594g) ? r0Var.f1595h : true)) {
                String str = fragment.mTargetWho;
                if (str != null && (fragmentB = v0Var.b(str)) != null && fragmentB.mRetainInstance) {
                    fragment.mTarget = fragmentB;
                }
                fragment.mState = 0;
                return;
            }
        }
        d0 d0Var = fragment.mHost;
        if (d0Var instanceof androidx.lifecycle.a1) {
            zIsChangingConfigurations = ((r0) v0Var.d).f1595h;
        } else {
            FragmentActivity fragmentActivity = d0Var.f1503b;
            if (fragmentActivity != null) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if ((z10 && !fragment.mBeingSaved) || zIsChangingConfigurations) {
            ((r0) v0Var.d).d(fragment);
        }
        fragment.performDestroy();
        this.f1602a.d(false);
        ArrayList arrayListD = v0Var.d();
        int size = arrayListD.size();
        while (i7 < size) {
            Object obj = arrayListD.get(i7);
            i7++;
            u0 u0Var = (u0) obj;
            if (u0Var != null) {
                String str2 = fragment.mWho;
                Fragment fragment2 = u0Var.f1604c;
                if (str2.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str3 = fragment.mTargetWho;
        if (str3 != null) {
            fragment.mTarget = v0Var.b(str3);
        }
        v0Var.h(this);
    }

    public final void g() {
        View view;
        boolean zG = p0.G(3);
        Fragment fragment = this.f1604c;
        if (zG) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.f1602a.n(false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.e(null);
        fragment.mInLayout = false;
    }

    public final void h() {
        boolean zG = p0.G(3);
        Fragment fragment = this.f1604c;
        if (zG) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.performDetach();
        this.f1602a.e(false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            r0 r0Var = (r0) this.f1603b.d;
            if (!((r0Var.d.containsKey(fragment.mWho) && r0Var.f1594g) ? r0Var.f1595h : true)) {
                return;
            }
        }
        if (p0.G(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.initState();
    }

    public final void i() {
        Fragment fragment = this.f1604c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (p0.G(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), null, fragment.mSavedFragmentState);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R$id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.f1602a.m(false);
                fragment.mState = 2;
            }
        }
    }

    public final void j() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z10 = this.d;
        Fragment fragment = this.f1604c;
        if (z10) {
            if (p0.G(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z11 = false;
            while (true) {
                int iC = c();
                int i7 = fragment.mState;
                v0 v0Var = this.f1603b;
                if (iC == i7) {
                    if (!z11 && i7 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !fragment.mBeingSaved) {
                        if (p0.G(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fragment);
                        }
                        ((r0) v0Var.d).d(fragment);
                        v0Var.h(this);
                        if (p0.G(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + fragment);
                        }
                        fragment.initState();
                    }
                    if (fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            m mVarI = m.i(viewGroup, fragment.getParentFragmentManager());
                            if (fragment.mHidden) {
                                mVarI.getClass();
                                if (p0.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragment);
                                }
                                mVarI.b(3, 1, this);
                            } else {
                                mVarI.getClass();
                                if (p0.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragment);
                                }
                                mVarI.b(2, 1, this);
                            }
                        }
                        p0 p0Var = fragment.mFragmentManager;
                        if (p0Var != null && fragment.mAdded && p0.H(fragment)) {
                            p0Var.D = true;
                        }
                        fragment.mHiddenChanged = false;
                        fragment.onHiddenChanged(fragment.mHidden);
                        fragment.mChildFragmentManager.n();
                    }
                    return;
                }
                e eVar = this.f1602a;
                if (iC <= i7) {
                    switch (i7 - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            if (fragment.mBeingSaved) {
                                if (((FragmentState) ((HashMap) v0Var.f1612c).get(fragment.mWho)) == null) {
                                    m();
                                }
                            }
                            f();
                            break;
                        case 1:
                            g();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (p0.G(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.mBeingSaved) {
                                m();
                            } else if (fragment.mView != null && fragment.mSavedViewState == null) {
                                n();
                            }
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                m mVarI2 = m.i(viewGroup2, fragment.getParentFragmentManager());
                                mVarI2.getClass();
                                if (p0.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragment);
                                }
                                mVarI2.b(1, 3, this);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            if (p0.G(3)) {
                                Log.d("FragmentManager", "movefrom STARTED: " + fragment);
                            }
                            fragment.performStop();
                            eVar.l(false);
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            if (p0.G(3)) {
                                Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
                            }
                            fragment.performPause();
                            eVar.f(false);
                            break;
                    }
                } else {
                    switch (i7 + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            if (p0.G(3)) {
                                Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
                            }
                            fragment.performActivityCreated(fragment.mSavedFragmentState);
                            eVar.a(false);
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                m mVarI3 = m.i(viewGroup3, fragment.getParentFragmentManager());
                                int iC2 = a0.c.c(fragment.mView.getVisibility());
                                mVarI3.getClass();
                                if (p0.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragment);
                                }
                                mVarI3.b(iC2, 2, this);
                            }
                            fragment.mState = 4;
                            break;
                        case 5:
                            if (p0.G(3)) {
                                Log.d("FragmentManager", "moveto STARTED: " + fragment);
                            }
                            fragment.performStart();
                            eVar.k(false);
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            l();
                            break;
                    }
                }
                z11 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void k(ClassLoader classLoader) {
        Fragment fragment = this.f1604c;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("android:view_registry_state");
        fragment.mTargetWho = fragment.mSavedFragmentState.getString("android:target_state");
        if (fragment.mTargetWho != null) {
            fragment.mTargetRequestCode = fragment.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Boolean bool = fragment.mSavedUserVisibleHint;
        if (bool != null) {
            fragment.mUserVisibleHint = bool.booleanValue();
            fragment.mSavedUserVisibleHint = null;
        } else {
            fragment.mUserVisibleHint = fragment.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        if (fragment.mUserVisibleHint) {
            return;
        }
        fragment.mDeferStart = true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public final void l() {
        boolean zRequestFocus;
        String str;
        boolean zG = p0.G(3);
        Fragment fragment = this.f1604c;
        if (zG) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        View focusedView = fragment.getFocusedView();
        if (focusedView != null) {
            if (focusedView == fragment.mView) {
                zRequestFocus = focusedView.requestFocus();
                if (p0.G(2)) {
                    StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                    sb.append(focusedView);
                    sb.append(StringUtils.SPACE);
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    sb.append(" on Fragment ");
                    sb.append(fragment);
                    sb.append(" resulting in focused view ");
                    sb.append(fragment.mView.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == fragment.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                zRequestFocus = focusedView.requestFocus();
                if (p0.G(2)) {
                    StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb2.append(focusedView);
                    sb2.append(StringUtils.SPACE);
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb2.append(str);
                    sb2.append(" on Fragment ");
                    sb2.append(fragment);
                    sb2.append(" resulting in focused view ");
                    sb2.append(fragment.mView.findFocus());
                    Log.v("FragmentManager", sb2.toString());
                }
            }
        }
        fragment.setFocusedView(null);
        fragment.performResume();
        this.f1602a.i(false);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public final void m() {
        Fragment fragment = this.f1604c;
        FragmentState fragmentState = new FragmentState(fragment);
        if (fragment.mState <= -1 || fragmentState.f1473m != null) {
            fragmentState.f1473m = fragment.mSavedFragmentState;
        } else {
            Bundle bundle = new Bundle();
            fragment.performSaveInstanceState(bundle);
            this.f1602a.j(false);
            if (bundle.isEmpty()) {
                bundle = null;
            }
            if (fragment.mView != null) {
                n();
            }
            if (fragment.mSavedViewState != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putSparseParcelableArray("android:view_state", fragment.mSavedViewState);
            }
            if (fragment.mSavedViewRegistryState != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBundle("android:view_registry_state", fragment.mSavedViewRegistryState);
            }
            if (!fragment.mUserVisibleHint) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android:user_visible_hint", fragment.mUserVisibleHint);
            }
            fragmentState.f1473m = bundle;
            if (fragment.mTargetWho != null) {
                if (bundle == null) {
                    fragmentState.f1473m = new Bundle();
                }
                fragmentState.f1473m.putString("android:target_state", fragment.mTargetWho);
                int i7 = fragment.mTargetRequestCode;
                if (i7 != 0) {
                    fragmentState.f1473m.putInt("android:target_req_state", i7);
                }
            }
        }
    }

    public final void n() {
        Fragment fragment = this.f1604c;
        if (fragment.mView == null) {
            return;
        }
        if (p0.G(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + fragment + " with view " + fragment.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.mViewLifecycleOwner.d.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle;
    }

    public u0(e eVar, v0 v0Var, ClassLoader classLoader, j0 j0Var, FragmentState fragmentState) {
        this.f1602a = eVar;
        this.f1603b = v0Var;
        Fragment fragmentInstantiate = Fragment.instantiate(j0Var.f1539a.f1583t.f1503b, fragmentState.f1463a, null);
        Bundle bundle = fragmentState.j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentInstantiate.setArguments(bundle);
        fragmentInstantiate.mWho = fragmentState.f1464b;
        fragmentInstantiate.mFromLayout = fragmentState.f1465c;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = fragmentState.d;
        fragmentInstantiate.mContainerId = fragmentState.f1466e;
        fragmentInstantiate.mTag = fragmentState.f1467f;
        fragmentInstantiate.mRetainInstance = fragmentState.f1468g;
        fragmentInstantiate.mRemoving = fragmentState.f1469h;
        fragmentInstantiate.mDetached = fragmentState.f1470i;
        fragmentInstantiate.mHidden = fragmentState.f1471k;
        fragmentInstantiate.mMaxState = androidx.lifecycle.n.values()[fragmentState.f1472l];
        Bundle bundle2 = fragmentState.f1473m;
        if (bundle2 != null) {
            fragmentInstantiate.mSavedFragmentState = bundle2;
        } else {
            fragmentInstantiate.mSavedFragmentState = new Bundle();
        }
        this.f1604c = fragmentInstantiate;
        if (p0.G(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentInstantiate);
        }
    }

    public u0(e eVar, v0 v0Var, Fragment fragment, FragmentState fragmentState) {
        this.f1602a = eVar;
        this.f1603b = v0Var;
        this.f1604c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = fragmentState.f1473m;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }
}
