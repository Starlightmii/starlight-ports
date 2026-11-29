package androidx.fragment.app;

import android.util.Log;
import com.coui.appcompat.panel.COUIPanelFragment;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a extends y0 implements n0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p0 f1478q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1479r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1480s;

    public a(p0 p0Var) {
        p0Var.D();
        d0 d0Var = p0Var.f1583t;
        if (d0Var != null) {
            d0Var.f1503b.getClassLoader();
        }
        this.f1638a = new ArrayList();
        this.f1644h = true;
        this.f1651p = false;
        this.f1480s = -1;
        this.f1478q = p0Var;
    }

    @Override // androidx.fragment.app.n0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (p0.G(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f1643g) {
            return true;
        }
        p0 p0Var = this.f1478q;
        if (p0Var.d == null) {
            p0Var.d = new ArrayList();
        }
        p0Var.d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.y0
    public final void c(int i7, Fragment fragment, String str, int i10) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            u0.d.c(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i7 != 0) {
            if (i7 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i11 = fragment.mFragmentId;
            if (i11 != 0 && i11 != i7) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i7);
            }
            fragment.mFragmentId = i7;
            fragment.mContainerId = i7;
        }
        b(new x0(fragment, i10));
        fragment.mFragmentManager = this.f1478q;
    }

    public final void d(int i7) {
        if (this.f1643g) {
            if (p0.G(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i7);
            }
            ArrayList arrayList = this.f1638a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                x0 x0Var = (x0) arrayList.get(i10);
                Fragment fragment = x0Var.f1631b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i7;
                    if (p0.G(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + x0Var.f1631b + " to " + x0Var.f1631b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final int e(boolean z10) {
        if (this.f1479r) {
            throw new IllegalStateException("commit already called");
        }
        if (p0.G(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new i1());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f1479r = true;
        boolean z11 = this.f1643g;
        p0 p0Var = this.f1478q;
        if (z11) {
            this.f1480s = p0Var.f1573i.getAndIncrement();
        } else {
            this.f1480s = -1;
        }
        p0Var.v(this, z10);
        return this.f1480s;
    }

    public final void f(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1645i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1480s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1479r);
            if (this.f1642f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1642f));
            }
            if (this.f1639b != 0 || this.f1640c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1639b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1640c));
            }
            if (this.d != 0 || this.f1641e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1641e));
            }
            if (this.j != 0 || this.f1646k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1646k);
            }
            if (this.f1647l != 0 || this.f1648m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1647l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1648m);
            }
        }
        ArrayList arrayList = this.f1638a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            x0 x0Var = (x0) arrayList.get(i7);
            switch (x0Var.f1630a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + x0Var.f1630a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i7);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(StringUtils.SPACE);
            printWriter.println(x0Var.f1631b);
            if (z10) {
                if (x0Var.d != 0 || x0Var.f1633e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(x0Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(x0Var.f1633e));
                }
                if (x0Var.f1634f != 0 || x0Var.f1635g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(x0Var.f1634f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(x0Var.f1635g));
                }
            }
        }
    }

    public final a g(Fragment fragment) {
        p0 p0Var = fragment.mFragmentManager;
        if (p0Var == null || p0Var == this.f1478q) {
            b(new x0(fragment, 4));
            return this;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final a h(Fragment fragment) {
        p0 p0Var = fragment.mFragmentManager;
        if (p0Var == null || p0Var == this.f1478q) {
            b(new x0(fragment, 3));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final a i(COUIPanelFragment cOUIPanelFragment) {
        p0 p0Var = cOUIPanelFragment.mFragmentManager;
        if (p0Var == null || p0Var == this.f1478q) {
            b(new x0(cOUIPanelFragment, 5));
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + cOUIPanelFragment.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1480s >= 0) {
            sb.append(" #");
            sb.append(this.f1480s);
        }
        if (this.f1645i != null) {
            sb.append(StringUtils.SPACE);
            sb.append(this.f1645i);
        }
        sb.append("}");
        return sb.toString();
    }
}
