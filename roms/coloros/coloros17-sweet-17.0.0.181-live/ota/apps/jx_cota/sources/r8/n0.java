package r8;

import android.content.Context;
import android.os.UserManager;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.h1;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import i0.i1;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements h1, x2.g, k1.e, i0.u, b4.v, y0.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile n0 f8584b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8585a;

    public /* synthetic */ n0(Object obj) {
        this.f8585a = obj;
    }

    public static n0 f(Context context) {
        if (f8584b == null) {
            synchronized (n0.class) {
                try {
                    if (f8584b == null) {
                        n0 n0Var = new n0();
                        n0Var.f8585a = (UserManager) context.getSystemService("user");
                        f8584b = n0Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8584b;
    }

    @Override // k1.e
    public h1.d a() {
        ArrayList arrayList = (ArrayList) this.f8585a;
        return ((r1.a) arrayList.get(0)).c() ? new h1.i(arrayList, 1) : new h1.m(arrayList);
    }

    @Override // k1.e
    public List b() {
        return (ArrayList) this.f8585a;
    }

    @Override // k1.e
    public boolean c() {
        ArrayList arrayList = (ArrayList) this.f8585a;
        return arrayList.size() == 1 && ((r1.a) arrayList.get(0)).c();
    }

    @Override // y0.c
    public void d(int i7, Serializable serializable) {
        String str;
        switch (i7) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i7 == 6 || i7 == 7 || i7 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f8585a).setResultCode(i7);
    }

    @Override // x2.g
    public void e(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l2 = (Long) obj;
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.f8585a)) {
            ((ByteBuffer) this.f8585a).position(0);
            messageDigest.update(((ByteBuffer) this.f8585a).putLong(l2.longValue()).array());
        }
    }

    @Override // b4.v
    public void g(b4.f fVar, boolean z10, float f2, float f10) {
        t8.a aVar;
        if (z10 || (aVar = ((x4.w) this.f8585a).f10474q) == null) {
            return;
        }
        aVar.s();
    }

    @Override // i0.u
    public i1 onApplyWindowInsets(View view, i1 i1Var) {
        v.b bVar;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f8585a;
        if (!Objects.equals(coordinatorLayout.f1249o, i1Var)) {
            coordinatorLayout.f1249o = i1Var;
            boolean z10 = i1Var.d() > 0;
            coordinatorLayout.f1250p = z10;
            coordinatorLayout.setWillNotDraw(!z10 && coordinatorLayout.getBackground() == null);
            if (!i1Var.f6318a.k()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = coordinatorLayout.getChildAt(i7);
                    WeakHashMap weakHashMap = i0.o0.f6329a;
                    if (childAt.getFitsSystemWindows() && (bVar = ((v.e) childAt.getLayoutParams()).f9690a) != null) {
                        i1Var = bVar.onApplyWindowInsets(coordinatorLayout, childAt, i1Var);
                        if (i1Var.f6318a.k()) {
                            break;
                        }
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return i1Var;
    }
}
