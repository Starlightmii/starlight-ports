package androidx.core.view;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.view.View;
import com.heytap.msp.ipc.client.IMspIPCLog;
import com.heytap.mspsdk.MspSdk;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements be.a, IMspIPCLog, w, tg.b, v3.f, xg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1416a;

    public /* synthetic */ z(int i9) {
        this.f1416a = i9;
    }

    @Override // be.a
    public void a(int i9) {
        switch (this.f1416a) {
            case 1:
                if (i9 == -2) {
                    kotlin.reflect.w.f10941a.h();
                    break;
                } else if (i9 == -1) {
                    kotlin.reflect.w.f10941a.d();
                    break;
                }
                break;
            case 2:
                if (i9 == -2) {
                    kotlin.reflect.w.f10941a.a();
                    break;
                } else if (i9 == -1) {
                    kotlin.reflect.w.f10941a.d();
                    break;
                }
                break;
            case 3:
                if (i9 == -2) {
                    kotlin.reflect.w.f10941a.h();
                    break;
                } else if (i9 == -1) {
                    kotlin.reflect.w.f10941a.i();
                    break;
                }
                break;
            default:
                if (i9 == -2) {
                    kotlin.reflect.w.f10941a.a();
                    break;
                } else if (i9 == -1) {
                    kotlin.reflect.w.f10941a.i();
                    break;
                }
                break;
        }
    }

    @Override // tg.b
    public void accept(Object obj) throws IOException {
        throw ((IOException) obj);
    }

    @Override // v3.f
    public Object apply(Object obj) {
        Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            Cursor cursor = cursorRawQuery;
            ArrayList arrayList = new ArrayList();
            while (cursor.moveToNext()) {
                ta.d dVarA = q3.b.a();
                dVarA.s(cursor.getString(1));
                dVarA.d = y3.a.b(cursor.getInt(2));
                String string = cursor.getString(3);
                dVarA.f13188b = string == null ? null : Base64.decode(string, 0);
                arrayList.add(dVarA.c());
            }
            return arrayList;
        } finally {
            cursorRawQuery.close();
        }
    }

    public void b(String str) {
        switch (this.f1416a) {
            case 12:
                ne.a.c("Net", str);
                break;
            default:
                ne.a.c("Net", str);
                break;
        }
    }

    @Override // androidx.core.view.w
    public n1 onApplyWindowInsets(View view, n1 n1Var) {
        return n1.f1400b;
    }

    @Override // com.heytap.msp.ipc.client.IMspIPCLog
    public int println(int i9, String str, String str2) {
        return MspSdk.lambda$init$0(i9, str, str2);
    }

    public /* synthetic */ z(w1.f fVar, int i9) {
        this.f1416a = i9;
    }

    @Override // xg.a
    public void accept(Object obj, Object obj2) throws IOException {
        Appendable appendable = (Appendable) obj;
        switch (this.f1416a) {
            case 16:
                appendable.append(zg.a.m((Type) obj2));
                break;
            case 17:
                TypeVariable typeVariable = (TypeVariable) obj2;
                appendable.append(typeVariable != null ? zg.a.m(typeVariable) : typeVariable.toString());
                break;
            default:
                appendable.append(obj2 instanceof Type ? zg.a.m((Type) obj2) : obj2.toString());
                break;
        }
    }
}
