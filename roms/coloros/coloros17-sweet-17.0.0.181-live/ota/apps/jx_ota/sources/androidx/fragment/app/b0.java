package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f1654a;

    public b0(k0 k0Var) {
        this.f1654a = k0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        p0 p0VarF;
        View view2;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        k0 k0Var = this.f1654a;
        if (zEquals) {
            FragmentContainerView fragmentContainerView = new FragmentContainerView(context, attributeSet);
            fragmentContainerView.d = true;
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FragmentContainerView);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(R$styleable.FragmentContainerView_android_name);
            }
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.FragmentContainerView_android_tag);
            typedArrayObtainStyledAttributes.recycle();
            int id2 = fragmentContainerView.getId();
            u uVarY = k0Var.y(id2);
            if (classAttribute != null && uVarY == null) {
                if (id2 <= 0) {
                    throw new IllegalStateException(dc.a.u("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                }
                f0 f0VarC = k0Var.C();
                context.getClassLoader();
                u uVarA = f0VarC.a(classAttribute);
                uVarA.J = true;
                x xVar = uVarA.f1770y;
                if ((xVar != null ? xVar.f1784i : null) != null) {
                    uVarA.J = true;
                }
                a aVar = new a(k0Var);
                aVar.f1647p = true;
                uVarA.K = fragmentContainerView;
                aVar.e(fragmentContainerView.getId(), uVarA, string, 1);
                if (aVar.f1638g) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                aVar.f1639h = false;
                aVar.f1648q.v(aVar, true);
            }
            for (p0 p0Var : k0Var.c.e()) {
                u uVar = p0Var.c;
                if (uVar.C == fragmentContainerView.getId() && (view2 = uVar.L) != null && view2.getParent() == null) {
                    uVar.K = fragmentContainerView;
                    p0Var.b();
                }
            }
            return fragmentContainerView;
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes2.getString(R$styleable.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(R$styleable.Fragment_android_id, -1);
        String string2 = typedArrayObtainStyledAttributes2.getString(R$styleable.Fragment_android_tag);
        typedArrayObtainStyledAttributes2.recycle();
        if (attributeValue != null) {
            try {
                zIsAssignableFrom = u.class.isAssignableFrom(f0.b(attributeValue, context.getClassLoader()));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id3 = view != null ? view.getId() : 0;
                if (id3 == -1 && resourceId == -1 && string2 == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                u uVarY2 = resourceId != -1 ? k0Var.y(resourceId) : null;
                if (uVarY2 == null && string2 != null) {
                    uVarY2 = k0Var.z(string2);
                }
                if (uVarY2 == null && id3 != -1) {
                    uVarY2 = k0Var.y(id3);
                }
                if (uVarY2 == null) {
                    f0 f0VarC2 = k0Var.C();
                    context.getClassLoader();
                    uVarY2 = f0VarC2.a(attributeValue);
                    uVarY2.f1765s = true;
                    uVarY2.B = resourceId != 0 ? resourceId : id3;
                    uVarY2.C = id3;
                    uVarY2.D = string2;
                    uVarY2.f1766t = true;
                    uVarY2.x = k0Var;
                    x xVar2 = k0Var.f1694n;
                    uVarY2.f1770y = xVar2;
                    FragmentActivity fragmentActivity = xVar2.f1785j;
                    uVarY2.J = true;
                    if ((xVar2 != null ? xVar2.f1784i : null) != null) {
                        uVarY2.J = true;
                    }
                    p0VarF = k0Var.a(uVarY2);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Fragment " + uVarY2 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    if (uVarY2.f1766t) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(id3) + " with another fragment for " + attributeValue);
                    }
                    uVarY2.f1766t = true;
                    uVarY2.x = k0Var;
                    x xVar3 = k0Var.f1694n;
                    uVarY2.f1770y = xVar3;
                    FragmentActivity fragmentActivity2 = xVar3.f1785j;
                    uVarY2.J = true;
                    if ((xVar3 != null ? xVar3.f1784i : null) != null) {
                        uVarY2.J = true;
                    }
                    p0VarF = k0Var.f(uVarY2);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Retained Fragment " + uVarY2 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                }
                uVarY2.K = (ViewGroup) view;
                p0VarF.k();
                p0VarF.j();
                View view3 = uVarY2.L;
                if (view3 == null) {
                    throw new IllegalStateException(dc.a.u("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view3.setId(resourceId);
                }
                if (uVarY2.L.getTag() == null) {
                    uVarY2.L.setTag(string2);
                }
                uVarY2.L.addOnAttachStateChangeListener(new a0(this, p0VarF));
                return uVarY2.L;
            }
        }
        return null;
    }
}
