package j8;

import a0.j;
import a0.r;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Path;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.h1;
import androidx.viewpager2.widget.ViewPager2;
import c8.v;
import com.google.common.reflect.w;
import com.google.gson.JsonIOException;
import com.google.gson.internal.i;
import com.heytap.msp.okipc.client.Callback;
import com.heytap.msp.okipc.client.ICall;
import com.heytap.msp.okipc.client.Response;
import com.oplus.anim.l;
import com.oplus.anim.network.FileExtension;
import com.oplus.anim.x;
import com.oplus.drs.rom.sdk.comm.d;
import com.platform.usercenter.network.header.HeaderConstant;
import io.protostuff.p;
import io.protostuff.q;
import io.protostuff.runtime.a1;
import io.protostuff.runtime.m0;
import io.protostuff.runtime.n0;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.zip.ZipInputStream;
import retrofit2.f;
import retrofit2.g;
import retrofit2.k0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements h1, r, i, q, f, Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10402a;

    public /* synthetic */ c(Object obj) {
        this.f10402a = obj;
    }

    public static h9.a o(Cursor cursor) {
        h9.a aVar = new h9.a();
        aVar.f9568a = cursor.getString(cursor.getColumnIndexOrThrow("appId"));
        aVar.f9569b = cursor.getString(cursor.getColumnIndexOrThrow("app_key"));
        aVar.c = cursor.getString(cursor.getColumnIndexOrThrow("app_secret"));
        return aVar;
    }

    @Override // io.protostuff.q
    public void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Object.class;
    }

    public void c(Path path) {
        ArrayList arrayList = (ArrayList) this.f10402a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            v vVar = (v) arrayList.get(size);
            a8.b bVar = l8.f.f11410a;
            if (vVar != null && !vVar.f2877a) {
                l8.f.a(path, vVar.d.l() / 100.0f, vVar.f2879e.l() / 100.0f, vVar.f2880f.l() / 360.0f);
            }
        }
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) {
        ((m0) obj).f10090a = a1.i(bVar, this, (n0) this.f10402a);
    }

    public void e(long j2) {
        long j3 = j2 - 604800000;
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) ((sc.c) this.f10402a).f13066a).getWritableDatabase();
        String[] strArr = {"event_all_net", "event_wifi", "event_real_time", "event_hash_all_net", "event_hash_wifi"};
        for (int i9 = 0; i9 < 5; i9++) {
            String str = strArr[i9];
            writableDatabase.delete(str, "event_time > 0 AND event_time < ?", new String[]{String.valueOf(j3)});
            writableDatabase.delete(str, "event_time <= 0", null);
        }
    }

    @Override // io.protostuff.q
    public void f(p pVar, Object obj) {
        a1.o(pVar, obj, (n0) this.f10402a);
    }

    public l g(Context context, String str, InputStream inputStream, String str2, String str3) {
        l lVarF;
        FileExtension fileExtension;
        if (str2 == null) {
            str2 = HeaderConstant.HEAD_V_APPLICATION_JSON;
        }
        boolean zContains = str2.contains("application/zip");
        b bVar = (b) this.f10402a;
        if (zContains || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || l8.f.f(str.split("\\?")[0], ".lottie")) {
            l8.c.a();
            FileExtension fileExtension2 = FileExtension.ZIP;
            lVarF = str3 != null ? x.f(context, new ZipInputStream(new FileInputStream(bVar.x(str, inputStream, fileExtension2))), str) : x.f(context, new ZipInputStream(inputStream), null);
            fileExtension = fileExtension2;
        } else {
            l8.c.a();
            fileExtension = FileExtension.JSON;
            lVarF = str3 != null ? x.c(new FileInputStream(bVar.x(str, inputStream, fileExtension).getAbsolutePath()), str) : x.c(inputStream, null);
        }
        if (str3 != null && lVarF.f7305a != null) {
            File file = new File(bVar.s(), b.h(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            l8.c.a();
            if (!zRenameTo) {
                l8.c.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return lVarF;
    }

    public h9.a h(String str) {
        Cursor cursorQuery = ((com.oplus.nearx.track.internal.db.c) this.f10402a).getReadableDatabase().query("app_secrets", null, "appId=?", new String[]{str}, null, null, null, "1");
        try {
            if (cursorQuery.moveToFirst()) {
                return o(cursorQuery);
            }
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    public int i(String str, int i9) {
        String str2 = (String) ((HashMap) this.f10402a).get(str);
        if (TextUtils.isEmpty(str2)) {
            return i9;
        }
        try {
            return Integer.parseInt(str2);
        } catch (NumberFormatException e3) {
            StringBuilder sbL = dc.a.l("getInt key=", str, ", value=", str2, ", exception=");
            sbL.append(e3.toString());
            a.a.T("MemoryPreference", sbL.toString());
            return i9;
        }
    }

    public long j(String str, long j2) {
        String str2 = (String) ((HashMap) this.f10402a).get(str);
        if (TextUtils.isEmpty(str2)) {
            return j2;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException e3) {
            StringBuilder sbL = dc.a.l("getLong key=", str, ", value=", str2, ", exception=");
            sbL.append(e3.toString());
            a.a.T("MemoryPreference", sbL.toString());
            return j2;
        }
    }

    public String k(String str, String str2) {
        String str3 = (String) ((HashMap) this.f10402a).get(str);
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        throw new JsonIOException((String) this.f10402a);
    }

    public boolean m() {
        try {
            return n("event_real_time") || n("event_all_net") || n("event_wifi") || n("event_hash_all_net") || n("event_hash_wifi");
        } catch (Throwable unused) {
            return true;
        }
    }

    public boolean n(String str) {
        return !((sc.c) this.f10402a).u(1, str).isEmpty();
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    @Override // retrofit2.f
    public void onFailure(retrofit2.c cVar, Throwable th) {
        ((g) this.f10402a).completeExceptionally(th);
    }

    @Override // retrofit2.f
    public void onResponse(retrofit2.c cVar, k0 k0Var) {
        ((g) this.f10402a).complete(k0Var);
    }

    public void p(String str, String str2) {
        ((HashMap) this.f10402a).put(str, str2);
    }

    @Override // a0.r
    public boolean perform(View view, j jVar) {
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = (ViewPager2) ((jc.i) this.f10402a).d;
        if (viewPager2.x) {
            viewPager2.c(currentItem);
        }
        return true;
    }

    public c() {
        this.f10402a = new ArrayList();
    }

    @Override // com.heytap.msp.okipc.client.Callback
    public void onFailure(ICall iCall, Throwable th) {
        ((w) this.f10402a).f(0, "", th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.msp.okipc.client.Callback
    public void onResponse(ICall iCall, Response response) {
        w wVar = (w) this.f10402a;
        if (response == null) {
            wVar.f(-1, "empty response", null);
            return;
        }
        Boolean bool = (Boolean) response.body;
        wVar.getClass();
        w8.b bVar = d.f7700e;
        if (bVar != null) {
            boolean zBooleanValue = bool.booleanValue();
            SharedPreferences sharedPreferences = bVar.f13530a.f13531a;
            if (sharedPreferences != null) {
                try {
                    sharedPreferences.edit().putBoolean("channel_remote", zBooleanValue).apply();
                } catch (Throwable unused) {
                }
            }
        }
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_DrsChannelManager", "channel_remote", bool);
        if (bool != null) {
            ((boolean[]) wVar.f6708b)[0] = bool.booleanValue();
            ((boolean[]) wVar.c)[0] = true;
        }
        ((CountDownLatch) wVar.d).countDown();
    }
}
