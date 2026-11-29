package w9;

import a0.j;
import a0.r;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.f0;
import androidx.core.view.h;
import androidx.core.view.t0;
import com.coui.appcompat.poplist.c0;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.gson.internal.i;
import com.oplus.drs.rom.sdk.comm.f;
import com.oplus.ota.R;
import com.oplus.otaui.activity.ContributorsListActivity;
import io.protostuff.ProtostuffException;
import io.protostuff.b;
import io.protostuff.p;
import io.protostuff.runtime.n0;
import j1.q;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import sd.c;
import v8.d;
import z5.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements q, com.google.android.material.button.a, i, io.protostuff.q, c, r, g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f13532b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13533a;

    public /* synthetic */ a(Object obj) {
        this.f13533a = obj;
    }

    @Override // io.protostuff.q
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Collection.class;
    }

    @Override // z5.g
    public int c() {
        return ((ExtendedFloatingActionButton) this.f13533a).getMeasuredHeight();
    }

    @Override // io.protostuff.q
    public void d(b bVar, Object obj) throws ProtostuffException {
        Collection collection = (Collection) obj;
        while (true) {
            int i9 = bVar.i();
            if (i9 == 0) {
                return;
            }
            if (i9 != 1) {
                throw new ProtostuffException("Corrupt input.");
            }
            bVar.c(collection, ((n0) this.f13533a).f10109i);
        }
    }

    @Override // z5.g
    public int e() {
        return ((ExtendedFloatingActionButton) this.f13533a).G;
    }

    @Override // io.protostuff.q
    public void f(p pVar, Object obj) {
        for (Object obj2 : (Collection) obj) {
            if (obj2 != null) {
                pVar.i(1, obj2, ((n0) this.f13533a).f10109i);
            }
        }
    }

    @Override // z5.g
    public int g() {
        return ((ExtendedFloatingActionButton) this.f13533a).F;
    }

    @Override // sd.c
    public void h() {
        ContributorsListActivity contributorsListActivity = (ContributorsListActivity) this.f13533a;
        String string = contributorsListActivity.getString(R.string.device_current_time_error);
        int i9 = ContributorsListActivity.V;
        contributorsListActivity.s0(string);
    }

    @Override // sd.c
    public void i() {
        int i9 = ContributorsListActivity.V;
        ContributorsListActivity contributorsListActivity = (ContributorsListActivity) this.f13533a;
        contributorsListActivity.t0();
        COUIToolbar cOUIToolbar = contributorsListActivity.J;
        if (cOUIToolbar == null) {
            return;
        }
        cOUIToolbar.setNavigationIcon(r.c.b(contributorsListActivity.r0(), R.drawable.logo_contributors_exit));
    }

    @Override // z5.g
    public int j() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f13533a;
        return (extendedFloatingActionButton.getMeasuredWidth() - (extendedFloatingActionButton.getCollapsedPadding() * 2)) + extendedFloatingActionButton.F + extendedFloatingActionButton.G;
    }

    @Override // z5.g
    public ViewGroup.LayoutParams k() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        Constructor constructor = (Constructor) this.f13533a;
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e3) {
            v6.a aVar = q7.c.f12646a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e3);
        } catch (InstantiationException e10) {
            throw new RuntimeException("Failed to invoke constructor '" + q7.c.b(constructor) + "' with no args", e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException("Failed to invoke constructor '" + q7.c.b(constructor) + "' with no args", e11.getCause());
        }
    }

    @Override // sd.c
    public void m() {
        ContributorsListActivity contributorsListActivity = (ContributorsListActivity) this.f13533a;
        String string = contributorsListActivity.getString(R.string.no_network_connect_str);
        int i9 = ContributorsListActivity.V;
        contributorsListActivity.s0(string);
    }

    public int n() {
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f13533a).getWritableDatabase();
        Cursor cursorRawQuery = writableDatabase.rawQuery("SELECT COUNT(*) FROM header_index", null);
        try {
            if (!cursorRawQuery.moveToFirst()) {
                cursorRawQuery.close();
                return 0;
            }
            if (cursorRawQuery.getLong(0) <= 50) {
                cursorRawQuery.close();
                return 0;
            }
            cursorRawQuery.close();
            Cursor cursorRawQuery2 = writableDatabase.rawQuery("SELECT created_at, _id FROM header_index ORDER BY created_at DESC, _id DESC LIMIT 1 OFFSET 49", null);
            try {
                if (!cursorRawQuery2.moveToFirst()) {
                    return 0;
                }
                long j2 = cursorRawQuery2.getLong(0);
                return writableDatabase.delete("header_index", "created_at < ? OR (created_at = ? AND _id < ?)", new String[]{String.valueOf(j2), String.valueOf(j2), String.valueOf(cursorRawQuery2.getLong(1))});
            } finally {
                cursorRawQuery2.close();
            }
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    public boolean o(String str) {
        if (str != null && !str.isEmpty()) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f13533a;
            Long l4 = (Long) concurrentHashMap.get(str);
            if (l4 == null) {
                return true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis >= l4.longValue()) {
                concurrentHashMap.remove(str);
                d.j("DomainHealth", "Domain cooldown expired, restored");
                d.h("DomainHealth", "Domain cooldown expired, restored: ".concat(str));
                return true;
            }
            d.f("DomainHealth", "Domain still in cooldown: " + str + ", remaining=" + ((l4.longValue() - jCurrentTimeMillis) / 1000) + "s");
        }
        return false;
    }

    public void p() {
        ya.c cVar = ((f) this.f13533a).d;
        if (cVar != null) {
            cVar.f();
        }
    }

    @Override // a0.r
    public boolean perform(View view, j jVar) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f13533a;
        if (!swipeDismissBehavior.a(view)) {
            return false;
        }
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z10 = f0.d(view) == 1;
        int i9 = swipeDismissBehavior.c;
        view.offsetLeftAndRight((!(i9 == 0 && z10) && (i9 != 1 || z10)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        return true;
    }

    @Override // j1.q
    public void r(j1.d dVar, boolean z10, float f3, float f10) {
        if (c0.f3958y) {
            Log.d("PopupMenuAnimCtrl-D", "onAnimationEnd enter popupKit: canceled=" + z10);
        }
        ta.d dVar2 = ((c0) this.f13533a).f3948n;
        if (dVar2 != null) {
            if (z10) {
                dVar2.j();
            } else {
                dVar2.k();
            }
        }
    }

    public a() {
        this.f13533a = new ConcurrentHashMap();
    }

    public a(Context context, u2.b bVar) {
        h hVar = new h();
        hVar.f1387a = new GestureDetector(context, bVar, null);
        this.f13533a = hVar;
    }
}
