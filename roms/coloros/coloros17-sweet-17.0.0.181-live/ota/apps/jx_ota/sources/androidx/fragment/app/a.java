package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1635b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f1642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f1644m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f1645n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f1646o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1647p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k0 f1648q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1649r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1650s;

    public a(k0 k0Var) {
        k0Var.C();
        x xVar = k0Var.f1694n;
        if (xVar != null) {
            xVar.f1785j.getClassLoader();
        }
        this.f1634a = new ArrayList();
        this.f1639h = true;
        this.f1647p = false;
        this.f1650s = -1;
        this.f1648q = k0Var;
    }

    @Override // androidx.fragment.app.i0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f1638g) {
            return true;
        }
        k0 k0Var = this.f1648q;
        if (k0Var.d == null) {
            k0Var.d = new ArrayList();
        }
        k0Var.d.add(this);
        return true;
    }

    public final void b(r0 r0Var) {
        this.f1634a.add(r0Var);
        r0Var.c = this.f1635b;
        r0Var.d = this.c;
        r0Var.f1738e = this.d;
        r0Var.f1739f = this.f1636e;
    }

    public final void c(int i9) {
        if (this.f1638g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i9);
            }
            ArrayList arrayList = this.f1634a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                r0 r0Var = (r0) arrayList.get(i10);
                u uVar = r0Var.f1737b;
                if (uVar != null) {
                    uVar.f1769w += i9;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Bump nesting of " + r0Var.f1737b + " to " + r0Var.f1737b.f1769w);
                    }
                }
            }
        }
    }

    public final int d(boolean z10) {
        if (this.f1649r) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new t0());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f1649r = true;
        boolean z11 = this.f1638g;
        k0 k0Var = this.f1648q;
        if (z11) {
            this.f1650s = k0Var.f1689i.getAndIncrement();
        } else {
            this.f1650s = -1;
        }
        k0Var.s(this, z10);
        return this.f1650s;
    }

    public final void e(int i9, u uVar, String str, int i10) {
        Class<?> cls = uVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = uVar.D;
            if (str2 != null && !str.equals(str2)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(uVar);
                sb2.append(": was ");
                throw new IllegalStateException(androidx.view.e.q(sb2, uVar.D, " now ", str));
            }
            uVar.D = str;
        }
        if (i9 != 0) {
            if (i9 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + uVar + " with tag " + str + " to container view with no id");
            }
            int i11 = uVar.B;
            if (i11 != 0 && i11 != i9) {
                throw new IllegalStateException("Can't change container ID of fragment " + uVar + ": was " + uVar.B + " now " + i9);
            }
            uVar.B = i9;
            uVar.C = i9;
        }
        b(new r0(i10, uVar));
        uVar.x = this.f1648q;
    }

    public final void f(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1640i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1650s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1649r);
            if (this.f1637f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1637f));
            }
            if (this.f1635b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1635b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.f1636e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1636e));
            }
            if (this.f1641j != 0 || this.f1642k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1641j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1642k);
            }
            if (this.f1643l != 0 || this.f1644m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1643l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1644m);
            }
        }
        ArrayList arrayList = this.f1634a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            r0 r0Var = (r0) arrayList.get(i9);
            switch (r0Var.f1736a) {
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
                    str2 = "cmd=" + r0Var.f1736a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i9);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(r0Var.f1737b);
            if (z10) {
                if (r0Var.c != 0 || r0Var.d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(r0Var.c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(r0Var.d));
                }
                if (r0Var.f1738e != 0 || r0Var.f1739f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(r0Var.f1738e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(r0Var.f1739f));
                }
            }
        }
    }

    public final void g(int i9, u uVar) {
        if (i9 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        e(i9, uVar, null, 2);
    }

    public final void h(u uVar) {
        k0 k0Var = uVar.x;
        if (k0Var == null || k0Var == this.f1648q) {
            b(new r0(5, uVar));
            return;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + uVar.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1650s >= 0) {
            sb2.append(" #");
            sb2.append(this.f1650s);
        }
        if (this.f1640i != null) {
            sb2.append(" ");
            sb2.append(this.f1640i);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
