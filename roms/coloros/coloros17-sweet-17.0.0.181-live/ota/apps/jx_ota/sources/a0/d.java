package a0;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.coui.appcompat.poplist.c0;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.oplus.otaui.activity.UpgradeInviteActivity;
import io.protostuff.runtime.n0;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class d implements j1.q, io.protostuff.q, sd.c, z5.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31a;

    public /* synthetic */ d(Object obj) {
        this.f31a = obj;
    }

    public static d o(int i9, int i10, int i11) {
        return new d(AccessibilityNodeInfo.CollectionInfo.obtain(i9, i10, false, i11));
    }

    public static int s(int i9) {
        if ((i9 & (-128)) == 0) {
            return 1;
        }
        if ((i9 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i9) == 0) {
            return 3;
        }
        return (i9 & (-268435456)) == 0 ? 4 : 5;
    }

    @Override // io.protostuff.q
    public void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Object.class;
    }

    @Override // z5.g
    public int c() {
        return ((ExtendedFloatingActionButton) this.f31a).getCollapsedSize();
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // z5.g
    public int e() {
        return ((ExtendedFloatingActionButton) this.f31a).getCollapsedPadding();
    }

    @Override // io.protostuff.q
    public void f(io.protostuff.p pVar, Object obj) {
        for (Object obj2 : (Object[]) obj) {
            if (obj2 != null) {
                pVar.i(1, obj2, ((n0) this.f31a).f10109i);
            }
        }
    }

    @Override // z5.g
    public int g() {
        return ((ExtendedFloatingActionButton) this.f31a).getCollapsedPadding();
    }

    @Override // sd.c
    public void h() {
        UpgradeInviteActivity upgradeInviteActivity = (UpgradeInviteActivity) this.f31a;
        o9.e eVarK0 = upgradeInviteActivity.k0();
        if (eVarK0 != null) {
            eVarK0.i0();
        }
        upgradeInviteActivity.r0();
    }

    @Override // sd.c
    public void i() {
        n8.l.c("UpgradeInviteActivity", "onLoadSuccess");
    }

    @Override // z5.g
    public int j() {
        return ((ExtendedFloatingActionButton) this.f31a).getCollapsedSize();
    }

    @Override // z5.g
    public ViewGroup.LayoutParams k() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f31a;
        return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
    }

    public Object l(com.google.gson.f fVar, Type type) {
        com.google.gson.b bVar = ((TreeTypeAdapter) this.f31a).c;
        bVar.getClass();
        return bVar.b(fVar, new r7.a(type));
    }

    @Override // sd.c
    public void m() {
        n8.l.c("UpgradeInviteActivity", "onLoadErr");
        UpgradeInviteActivity upgradeInviteActivity = (UpgradeInviteActivity) this.f31a;
        o9.e eVarK0 = upgradeInviteActivity.k0();
        if (eVarK0 != null) {
            eVarK0.i0();
        }
        upgradeInviteActivity.r0();
    }

    public h9.f n(String str, String str2, String str3) {
        String[] strArr;
        String str4;
        SQLiteDatabase readableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f31a).getReadableDatabase();
        if (str2 == null) {
            strArr = new String[]{str, str3};
            str4 = "scope=? AND appId IS NULL AND (area=? OR area IS NULL)";
        } else {
            strArr = new String[]{str, str2, str3};
            str4 = "scope=? AND appId=? AND (area=? OR area IS NULL)";
        }
        Cursor cursorQuery = readableDatabase.query("host_config", new String[]{"scope", "appId", "bizHost", "techHost", "v", "is_expired", "updated_at", "area"}, str4, strArr, null, null, null);
        try {
            if (!cursorQuery.moveToFirst()) {
                return null;
            }
            h9.f fVar = new h9.f();
            fVar.f9609a = cursorQuery.getString(0);
            fVar.f9610b = cursorQuery.getString(1);
            fVar.c = cursorQuery.getString(2);
            fVar.d = cursorQuery.getString(3);
            fVar.f9611e = cursorQuery.getInt(4);
            fVar.f9612f = cursorQuery.getInt(5);
            fVar.f9613g = cursorQuery.getLong(6);
            fVar.f9614h = cursorQuery.getString(7);
            return fVar;
        } finally {
            cursorQuery.close();
        }
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    public com.google.gson.f p(Object obj) {
        com.google.gson.b bVar = ((TreeTypeAdapter) this.f31a).c;
        bVar.getClass();
        Class<?> cls = obj.getClass();
        com.google.gson.internal.bind.g gVar = new com.google.gson.internal.bind.g();
        bVar.k(obj, cls, gVar);
        return gVar.s();
    }

    public void q(Serializable serializable, Object obj) {
        try {
            ((Field) this.f31a).set(serializable, obj);
        } catch (IllegalAccessException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // j1.q
    public void r(j1.d dVar, boolean z10, float f3, float f10) {
        if (c0.f3958y) {
            Log.d("PopupMenuAnimCtrl-D", "onAnimationEnd exit popupKit: canceled=" + z10);
        }
        ta.d dVar2 = ((c0) this.f31a).f3948n;
        if (dVar2 != null) {
            if (z10) {
                dVar2.j();
            } else {
                dVar2.l();
            }
        }
    }

    public void t(ByteString byteString) {
        ((BufferedSink) this.f31a).write(byteString);
    }

    public void u(int i9) {
        while (true) {
            int i10 = i9 & (-128);
            BufferedSink bufferedSink = (BufferedSink) this.f31a;
            if (i10 == 0) {
                bufferedSink.writeByte(i9);
                return;
            } else {
                bufferedSink.writeByte((i9 & 127) | 128);
                i9 >>>= 7;
            }
        }
    }

    public void v(long j2) {
        while (true) {
            long j3 = (-128) & j2;
            BufferedSink bufferedSink = (BufferedSink) this.f31a;
            if (j3 == 0) {
                bufferedSink.writeByte((int) j2);
                return;
            } else {
                bufferedSink.writeByte((((int) j2) & 127) | 128);
                j2 >>>= 7;
            }
        }
    }

    public d(Field field) {
        this.f31a = field;
        field.setAccessible(true);
    }
}
