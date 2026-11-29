package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R$styleable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f1512a;

    public f0(p0 p0Var) {
        this.f1512a = p0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        u0 u0VarF;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        p0 p0Var = this.f1512a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, p0Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Fragment);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(R$styleable.Fragment_android_name);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Fragment_android_id, -1);
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.Fragment_android_tag);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(j0.a(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentA = resourceId != -1 ? p0Var.A(resourceId) : null;
                    if (fragmentA == null && string != null) {
                        v0 v0Var = p0Var.f1568c;
                        ArrayList arrayList = (ArrayList) v0Var.f1610a;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                Fragment fragment = (Fragment) arrayList.get(size);
                                if (fragment != null && string.equals(fragment.mTag)) {
                                    fragmentA = fragment;
                                    break;
                                }
                                size--;
                            } else {
                                Iterator it = ((HashMap) v0Var.f1611b).values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        fragmentA = null;
                                        break;
                                    }
                                    u0 u0Var = (u0) it.next();
                                    if (u0Var != null) {
                                        Fragment fragment2 = u0Var.f1604c;
                                        if (string.equals(fragment2.mTag)) {
                                            fragmentA = fragment2;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (fragmentA == null && id != -1) {
                        fragmentA = p0Var.A(id);
                    }
                    if (fragmentA == null) {
                        j0 j0VarD = p0Var.D();
                        context.getClassLoader();
                        fragmentA = Fragment.instantiate(j0VarD.f1539a.f1583t.f1503b, attributeValue, null);
                        fragmentA.mFromLayout = true;
                        fragmentA.mFragmentId = resourceId != 0 ? resourceId : id;
                        fragmentA.mContainerId = id;
                        fragmentA.mTag = string;
                        fragmentA.mInLayout = true;
                        fragmentA.mFragmentManager = p0Var;
                        d0 d0Var = p0Var.f1583t;
                        fragmentA.mHost = d0Var;
                        fragmentA.onInflate((Context) d0Var.f1503b, attributeSet, fragmentA.mSavedFragmentState);
                        u0VarF = p0Var.a(fragmentA);
                        if (p0.G(2)) {
                            Log.v("FragmentManager", "Fragment " + fragmentA + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (fragmentA.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        fragmentA.mInLayout = true;
                        fragmentA.mFragmentManager = p0Var;
                        d0 d0Var2 = p0Var.f1583t;
                        fragmentA.mHost = d0Var2;
                        fragmentA.onInflate((Context) d0Var2.f1503b, attributeSet, fragmentA.mSavedFragmentState);
                        u0VarF = p0Var.f(fragmentA);
                        if (p0.G(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + fragmentA + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    u0.c cVar = u0.d.f9512a;
                    u0.d.b(new u0.a(fragmentA, "Attempting to use <fragment> tag to add fragment " + fragmentA + " to container " + viewGroup));
                    u0.d.a(fragmentA).getClass();
                    fragmentA.mContainer = viewGroup;
                    u0VarF.j();
                    u0VarF.i();
                    View view2 = fragmentA.mView;
                    if (view2 == null) {
                        throw new IllegalStateException(a0.c.o("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragmentA.mView.getTag() == null) {
                        fragmentA.mView.setTag(string);
                    }
                    fragmentA.mView.addOnAttachStateChangeListener(new e0(this, u0VarF));
                    return fragmentA.mView;
                }
            }
        }
        return null;
    }
}
