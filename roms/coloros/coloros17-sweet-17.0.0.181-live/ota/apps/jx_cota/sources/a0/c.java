package a0;

import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.p0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static int A(int i7, int i10, int i11, int i12) {
        return ((i7 + i10) - i11) - i12;
    }

    public static /* synthetic */ String B(int i7) {
        if (i7 == 1) {
            return "NONE";
        }
        if (i7 != 2) {
            return i7 != 3 ? "null" : "REMOVING";
        }
        return "ADDING";
    }

    public static /* synthetic */ String C(int i7) {
        if (i7 == 1) {
            return "REMOVED";
        }
        if (i7 == 2) {
            return "VISIBLE";
        }
        if (i7 != 3) {
            return i7 != 4 ? "null" : "INVISIBLE";
        }
        return "GONE";
    }

    public static final void a(View view, int i7) {
        int iC = n.f.c(i7);
        if (iC == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (p0.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (iC == 1) {
            if (p0.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            view.setVisibility(0);
            return;
        }
        if (iC == 2) {
            if (p0.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (iC != 3) {
            return;
        }
        if (p0.G(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }

    public static /* synthetic */ String b(int i7) {
        if (i7 != 1) {
            return i7 != 2 ? "AES/CBC/PKCS5Padding" : "AES/CTR/NoPadding";
        }
        return "AES/GCM/NoPadding";
    }

    public static int c(int i7) {
        if (i7 == 0) {
            return 2;
        }
        if (i7 == 4) {
            return 4;
        }
        if (i7 == 8) {
            return 3;
        }
        throw new IllegalArgumentException(okio.a.f(i7, "Unknown visibility "));
    }

    public static int d(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return c(view.getVisibility());
    }

    public static int e(String str) {
        if (str.equals("AES/GCM/NoPadding")) {
            return 1;
        }
        if (str.equals("AES/CTR/NoPadding")) {
            return 2;
        }
        return str.equals("AES/CBC/PKCS5Padding") ? 3 : 0;
    }

    public static /* synthetic */ boolean f(int i7) {
        if (i7 == 1 || i7 == 2 || i7 == 3) {
            return false;
        }
        if (i7 == 4 || i7 == 5) {
            return true;
        }
        throw null;
    }

    public static /* synthetic */ String g(int i7) {
        switch (i7) {
            case 1:
                return "NONEwithECDSA";
            case 2:
                return "SHA224withECDSA";
            case 3:
                return "SHA256withECDSA";
            case 4:
                return "SHA384withECDSA";
            case 5:
                return "SHA512withECDSA";
            case 6:
                return "SHA224withRSA/PSS";
            case 7:
                return "SHA256withRSA/PSS";
            case 8:
                return "SHA384withRSA/PSS";
            case 9:
                return "SHA512withRSA/PSS";
            default:
                throw null;
        }
    }

    public static int h(int i7, int i10, int i11, int i12) {
        return ((i7 - i10) * i11) + i12;
    }

    public static ClassCastException i(ArrayList arrayList, int i7) {
        arrayList.get(i7).getClass();
        return new ClassCastException();
    }

    public static Object j(List list, int i7) {
        return list.get(list.size() - i7);
    }

    public static String k(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static String l(String str, int i7, String str2) {
        return str + i7 + str2;
    }

    public static String m(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String n(String str, String str2) {
        return str + str2;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String q(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder r(String str, int i7, int i10, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i7);
        sb.append(str2);
        sb.append(i10);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder s(String str, int i7, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i7);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder t(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void u(ArrayMap arrayMap, StringBuilder sb, String str) {
        sb.append(arrayMap.toString());
        g0.a(str, sb.toString());
    }

    public static /* synthetic */ void v(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void w(String str, int i7, String str2) {
        g0.a(str2, str + i7);
    }

    public static void x(String str, Exception exc, String str2) {
        t2.b.b(str2, str + exc);
    }

    public static void y(StringBuilder sb, int i7, String str) {
        sb.append(i7);
        Log.d(str, sb.toString());
    }

    public static void z(StringBuilder sb, int i7, String str, String str2, String str3) {
        sb.append(i7);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }
}
