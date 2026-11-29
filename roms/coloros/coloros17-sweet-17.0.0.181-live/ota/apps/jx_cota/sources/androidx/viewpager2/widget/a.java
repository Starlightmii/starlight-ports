package androidx.viewpager2.widget;

import android.view.View;
import i0.f0;
import i0.o0;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2287a;

    public /* synthetic */ a(int i7) {
        this.f2287a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2287a) {
            case 0:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 1:
                Method method = (Method) obj;
                Method method2 = (Method) obj2;
                int iCompareTo = method.getName().compareTo(method2.getName());
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                Class<?> returnType = method.getReturnType();
                Class<?> returnType2 = method2.getReturnType();
                if (!returnType.equals(returnType2)) {
                    if (returnType.isAssignableFrom(returnType2)) {
                        return -1;
                    }
                    if (returnType2.isAssignableFrom(returnType)) {
                        return 1;
                    }
                }
                return 0;
            case 2:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 3:
                return ((e1.f) obj).f5542a - ((e1.f) obj2).f5542a;
            case 4:
                return ((n.g) obj).f7198b - ((n.g) obj2).f7198b;
            case 5:
                if (obj != null) {
                    throw new ClassCastException();
                }
                obj2.getClass();
                throw new ClassCastException();
            default:
                WeakHashMap weakHashMap = o0.f6329a;
                float fM = f0.m((View) obj);
                float fM2 = f0.m((View) obj2);
                if (fM > fM2) {
                    return -1;
                }
                return fM < fM2 ? 1 : 0;
        }
    }
}
