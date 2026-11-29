package be;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.Window;
import androidx.appcompat.app.j;
import androidx.core.view.z;
import com.heytap.mcssdk.mode.Message;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.sau.common.R$string;
import hd.q;
import java.io.File;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f2666h = {"_id", "pkg_name", Message.TYPE, "new_version_code", "new_version_name", Message.DESCRIPTION, "can_use_old", "md5_patch", "md5_all", "url", "size", "all_size", "file_name", "old_file_dir", "download_finished", "patch_finished", "install_finished", "status_updating"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EntryActivity f2667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f2668b;
    public String c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w1.f f2670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ce.a f2671g;

    public f(EntryActivity entryActivity, ce.a aVar) {
        this.f2667a = entryActivity;
        this.f2671g = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00b2  */
    public static g b(f fVar, EntryActivity entryActivity, String str) {
        g gVar;
        if (entryActivity == null || str == null) {
            return null;
        }
        Cursor cursorQuery = entryActivity.getContentResolver().query(b.f2651a, f2666h, dc.a.u("pkg_name='", str, "'"), null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    gVar = new g();
                    gVar.f2672a = null;
                    gVar.f2673b = null;
                    gVar.c = -1;
                    gVar.d = null;
                    gVar.f2674e = null;
                    gVar.f2675f = 0;
                    gVar.f2676g = 0;
                    gVar.f2677h = 0;
                    gVar.f2678i = 0;
                    gVar.f2679j = 0;
                    gVar.f2672a = cursorQuery.getString(1);
                    cursorQuery.getInt(2);
                    gVar.c = cursorQuery.getInt(3);
                    gVar.d = cursorQuery.getString(4);
                    gVar.f2674e = cursorQuery.getString(5);
                    gVar.f2676g = cursorQuery.getInt(6);
                    cursorQuery.getString(7);
                    cursorQuery.getString(8);
                    cursorQuery.getString(9);
                    gVar.f2675f = cursorQuery.getInt(10);
                    cursorQuery.getInt(11);
                    gVar.f2673b = cursorQuery.getString(12);
                    cursorQuery.getString(13);
                    gVar.f2678i = cursorQuery.getInt(14);
                    gVar.f2677h = cursorQuery.getInt(15);
                    cursorQuery.getInt(16);
                    gVar.f2679j = cursorQuery.getInt(17);
                } else {
                    gVar = null;
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        } else {
            gVar = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (gVar == null || gVar.f2679j != 1) {
            return gVar;
        }
        return null;
    }

    public static boolean c(f fVar, EntryActivity entryActivity, g gVar) {
        Integer num;
        if (gVar == null) {
            return false;
        }
        int i9 = gVar.f2676g;
        int iIntValue = fVar.d;
        if (iIntValue != 0 || i9 != 0) {
            String str = gVar.f2672a;
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(entryActivity);
            int i10 = defaultSharedPreferences.getInt(str, 1);
            if (iIntValue == 0) {
                try {
                    Class<?> clsLoadClass = entryActivity.getClassLoader().loadClass("android.os.SystemProperties");
                    num = (Integer) clsLoadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsLoadClass, new String("persist.sys.sau.launchcheck"), new Integer(2));
                } catch (IllegalArgumentException e3) {
                    throw e3;
                } catch (Exception unused) {
                    num = 2;
                }
                iIntValue = num.intValue();
                if (iIntValue <= 0) {
                    iIntValue = 2;
                }
            }
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            if (i10 == 0 || i10 < iIntValue) {
                editorEdit.putInt(str, i10 + 1);
                editorEdit.commit();
                return false;
            }
            editorEdit.putInt(str, 1);
            editorEdit.commit();
            if (fVar.a(entryActivity, gVar) != 1) {
                return false;
            }
        } else if (fVar.a(entryActivity, gVar) != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011a  */
    public final int a(EntryActivity entryActivity, g gVar) {
        char c;
        Window window;
        NetworkInfo.State state;
        d dVar = new d();
        dVar.c = null;
        dVar.d = null;
        dVar.f2655e = null;
        dVar.f2656f = null;
        dVar.f2657g = 0;
        dVar.f2658h = true;
        dVar.f2659i = false;
        dVar.f2660j = false;
        dVar.f2661k = false;
        dVar.f2662l = null;
        sc.c cVar = new sc.c(dVar);
        ce.a aVar = this.f2671g;
        EntryActivity entryActivity2 = this.f2667a;
        dVar.f2653a = aVar.b(entryActivity2);
        dVar.f2654b = aVar.c(entryActivity2);
        w1.f fVar = this.f2670f;
        dVar.f2662l = entryActivity;
        dVar.f2663m = fVar;
        String str = this.c;
        dVar.c = gVar.f2672a;
        dVar.f2655e = gVar.d;
        dVar.f2656f = gVar.f2674e;
        dVar.f2657g = gVar.f2675f;
        dVar.f2658h = gVar.f2676g == 1;
        boolean z10 = gVar.f2677h == 1;
        dVar.f2659i = z10;
        dVar.f2660j = gVar.f2678i == 1;
        String str2 = gVar.f2673b;
        dVar.d = str2;
        if (str2 != null && z10 && !new File(dVar.d).exists()) {
            StringBuilder sbA = w.a("file not exist, set patchFinished to false.   lost file: ");
            sbA.append(dVar.d);
            Log.d("SauJar", sbA.toString());
            dVar.f2659i = false;
            dVar.f2661k = true;
        }
        StringBuilder sbA2 = w.a("AlertService receive info: ");
        sbA2.append(dVar.c);
        sbA2.append(", newVerName=");
        sbA2.append(dVar.f2655e);
        sbA2.append(", patchFinished=");
        sbA2.append(dVar.f2659i);
        sbA2.append(", canUseOld=");
        sbA2.append(dVar.f2658h);
        sbA2.append(", fileName=");
        sbA2.append(dVar.d);
        sbA2.append(", patchSize=");
        sbA2.append(dVar.f2657g);
        Log.d("SauJar", sbA2.toString());
        ConnectivityManager connectivityManager = (ConnectivityManager) dVar.f2662l.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        NetworkInfo.State state2 = NetworkInfo.State.UNKNOWN;
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            c = 0;
        } else {
            NetworkInfo.State state3 = connectivityManager.getNetworkInfo(1) != null ? connectivityManager.getNetworkInfo(1).getState() : state2;
            if (connectivityManager.getNetworkInfo(0) != null) {
                state2 = connectivityManager.getNetworkInfo(0).getState();
            }
            NetworkInfo.State state4 = NetworkInfo.State.CONNECTED;
            if (state3 == state4 || state3 == (state = NetworkInfo.State.CONNECTING)) {
                c = 2;
            } else if (state2 == state4 || state2 == state) {
                c = 1;
            } else {
                c = 0;
            }
        }
        if (c == 0 && !dVar.f2659i) {
            Log.d("SauJar", "no network connected and need download, so return.");
            return 0;
        }
        boolean z11 = c == 2;
        w.f10941a = cVar;
        q qVar = dVar.f2653a;
        boolean z12 = dVar.f2658h;
        boolean z13 = dVar.f2659i;
        final w1.f fVar2 = dVar.f2663m;
        if (qVar != null) {
            if (z13) {
                DialogInterface.OnCancelListener onCancelListener = new DialogInterface.OnCancelListener(fVar2) { // from class: be.h
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                    }
                };
                j jVar = (j) qVar.f9685b;
                if (jVar != null) {
                    jVar.setOnCancelListener(onCancelListener);
                }
                if (z12) {
                    qVar.w(6);
                    qVar.f9689h = new z(fVar2, 2);
                } else {
                    qVar.w(7);
                    qVar.f9689h = new z(fVar2, 1);
                }
            } else {
                DialogInterface.OnCancelListener onCancelListener2 = new DialogInterface.OnCancelListener(fVar2) { // from class: be.h
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                    }
                };
                j jVar2 = (j) qVar.f9685b;
                if (jVar2 != null) {
                    jVar2.setOnCancelListener(onCancelListener2);
                }
                if (z12) {
                    qVar.w(8);
                    qVar.f9689h = new z(fVar2, 4);
                } else {
                    qVar.w(9);
                    qVar.f9689h = new z(fVar2, 3);
                }
            }
        }
        q qVar2 = dVar.f2653a;
        String str3 = dVar.f2655e;
        String[] strArr = {"B", "KB", "MB", "GB"};
        double d = dVar.f2657g;
        int i9 = 0;
        while (d >= 1024.0d) {
            d /= 1024.0d;
            i9++;
        }
        String str4 = (Math.round(d * 10.0d) / 10.0f) + strArr[i9];
        String str5 = dVar.f2656f;
        boolean z14 = dVar.f2660j;
        if (qVar2 != null) {
            qVar2.f9686e = ((EntryActivity) qVar2.f9688g).getString(R$string.sau_dialog_vername) + str3;
            qVar2.d = ((EntryActivity) qVar2.f9688g).getString(R$string.sau_dialog_size) + str4;
            qVar2.A(str5);
            if (z14) {
                qVar2.z(2);
            } else if (!z11) {
                qVar2.z(1);
            }
        }
        j jVar3 = (j) dVar.f2653a.f9685b;
        if (jVar3 != null) {
            if (str != null) {
                jVar3.setTitle(str);
            }
            if (dVar.f2662l == null && (window = jVar3.getWindow()) != null) {
                window.setType(2038);
            }
        }
        EntryActivity entryActivity3 = dVar.f2662l;
        if (entryActivity3 == null || entryActivity3.isFinishing()) {
            Log.d("SauJar", "activity is finishing, do not show");
            return 0;
        }
        dVar.f2653a.B();
        return 1;
    }
}
