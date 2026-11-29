package defpackage;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.a;
import com.oplus.ota.shelf.NotifyBean;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.invoke.VarHandle;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class bc {
    public static volatile bc h;
    public final /* synthetic */ int a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public bc(int i) {
        this.a = i;
        switch (i) {
            case 1:
                m6 m6Var = m6.c;
                Map map = Collections.EMPTY_MAP;
                List list = Collections.EMPTY_LIST;
                this.c = new ThreadLocal();
                this.d = new ConcurrentHashMap();
                i1 i1Var = new i1(12);
                VarHandle.storeStoreFence();
                this.e = i1Var;
                int i2 = 1;
                this.b = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(of.A);
                arrayList.add(kb.b);
                arrayList.add(m6Var);
                arrayList.addAll(list);
                arrayList.add(of.p);
                arrayList.add(of.g);
                arrayList.add(of.d);
                arrayList.add(of.e);
                arrayList.add(of.f);
                r7 r7Var = of.k;
                arrayList.add(of.b(Long.TYPE, Long.class, r7Var));
                int i3 = 0;
                arrayList.add(of.b(Double.TYPE, Double.class, new r7(i3)));
                arrayList.add(of.b(Float.TYPE, Float.class, new r7(i2)));
                arrayList.add(ib.a);
                arrayList.add(of.h);
                arrayList.add(of.i);
                be beVar = new be(1);
                beVar.b = r7Var;
                VarHandle.storeStoreFence();
                arrayList.add(of.a(AtomicLong.class, beVar.a()));
                int i4 = 2;
                be beVar2 = new be(2);
                beVar2.b = r7Var;
                VarHandle.storeStoreFence();
                arrayList.add(of.a(AtomicLongArray.class, beVar2.a()));
                arrayList.add(of.j);
                arrayList.add(of.l);
                arrayList.add(of.q);
                arrayList.add(of.r);
                arrayList.add(of.a(BigDecimal.class, of.m));
                arrayList.add(of.a(BigInteger.class, of.n));
                arrayList.add(of.a(y8.class, of.o));
                arrayList.add(of.s);
                arrayList.add(of.t);
                arrayList.add(of.v);
                arrayList.add(of.w);
                arrayList.add(of.y);
                arrayList.add(of.u);
                arrayList.add(of.b);
                arrayList.add(ae.e);
                arrayList.add(of.x);
                if (ce.a) {
                    arrayList.add(ce.c);
                    arrayList.add(ce.b);
                    arrayList.add(ce.d);
                }
                arrayList.add(t3.d);
                arrayList.add(of.a);
                g5 g5Var = new g5(i3);
                g5Var.b = i1Var;
                VarHandle.storeStoreFence();
                arrayList.add(g5Var);
                g5 g5Var2 = new g5(i4);
                g5Var2.b = i1Var;
                VarHandle.storeStoreFence();
                arrayList.add(g5Var2);
                g5 g5Var3 = new g5(i2);
                g5Var3.b = i1Var;
                VarHandle.storeStoreFence();
                this.f = g5Var3;
                arrayList.add(g5Var3);
                arrayList.add(of.B);
                lf lfVar = new lf(i4);
                lfVar.b = i1Var;
                lfVar.c = m6Var;
                VarHandle.storeStoreFence();
                arrayList.add(lfVar);
                this.g = Collections.unmodifiableList(arrayList);
                break;
        }
    }

    public static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public static bc f(Service service) {
        if (h == null) {
            synchronized (bc.class) {
                try {
                    if (h == null) {
                        bc bcVar = new bc(0);
                        bcVar.e = new Object();
                        bcVar.c = service.getApplicationContext();
                        bcVar.d = new NotifyBean();
                        bcVar.f = new ArrayList();
                        VarHandle.storeStoreFence();
                        h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return h;
    }

    public String b() {
        String strI;
        try {
            strI = new bc(1).i((NotifyBean) this.d, NotifyBean.class);
        } catch (Exception e) {
            nb.b("RUSShelfHelper", "data to json failed:" + e.getMessage());
            strI = "";
        }
        nb.b("RUSShelfHelper", "data:" + strI);
        return strI;
    }

    public synchronized ArrayList c() {
        NotifyBean notifyBeanG;
        try {
            if (!"true".equals(g8.g("persist.sys.sota.reboot", "false"))) {
                if (!((ArrayList) this.f).isEmpty()) {
                    ((ArrayList) this.f).clear();
                }
                return (ArrayList) this.f;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jQ = g8.q((Context) this.c, "sota_intercept_times");
            long jQ2 = g8.q((Context) this.c, "sota_update_time");
            boolean z = jQ >= 2;
            boolean z2 = Math.abs(jCurrentTimeMillis - jQ2) > a.f;
            if (z && z2) {
                nb.a("RUSShelfHelper", "match and update.");
                if (!((ArrayList) this.f).isEmpty()) {
                    ((ArrayList) this.f).clear();
                }
                return (ArrayList) this.f;
            }
            if (((ArrayList) this.f).isEmpty() && (notifyBeanG = g()) != null && notifyBeanG.hasBusinessCode()) {
                ((ArrayList) this.f).addAll(notifyBeanG.mBusinessCode);
            }
            if (jQ <= 3) {
                jQ++;
            }
            nb.a("RUSShelfHelper", "need filter reason: times:" + jQ + "  time:" + jQ2 + " now time:" + jCurrentTimeMillis);
            g8.I((Context) this.c, "sota_intercept_times", jQ);
            return (ArrayList) this.f;
        } catch (Throwable th) {
            throw th;
        }
    }

    public Object d(String str, Class cls) {
        pf pfVar = new pf(cls);
        Object objB = null;
        if (str != null) {
            StringReader stringReader = new StringReader(str);
            v8 v8Var = new v8();
            v8Var.c = new char[1024];
            v8Var.d = 0;
            v8Var.e = 0;
            v8Var.f = 0;
            v8Var.g = 0;
            v8Var.h = 0;
            int[] iArr = new int[32];
            v8Var.l = iArr;
            boolean z = true;
            v8Var.m = 1;
            iArr[0] = 6;
            v8Var.n = new String[32];
            v8Var.o = new int[32];
            v8Var.a = stringReader;
            VarHandle.storeStoreFence();
            v8Var.b = true;
            try {
                try {
                    try {
                        try {
                            try {
                                v8Var.S();
                                try {
                                    objB = e(pfVar).b(v8Var);
                                } catch (EOFException e) {
                                    e = e;
                                    z = false;
                                    if (!z) {
                                        throw new q8(e);
                                    }
                                }
                            } catch (IOException e2) {
                                throw new q8(e2);
                            }
                        } catch (IllegalStateException e3) {
                            throw new q8(e3);
                        }
                    } catch (AssertionError e4) {
                        throw new AssertionError("AssertionError (GSON 2.10.1): " + e4.getMessage(), e4);
                    }
                } catch (Throwable th) {
                    v8Var.b = false;
                    throw th;
                }
            } catch (EOFException e5) {
                e = e5;
            }
            v8Var.b = false;
            if (objB != null) {
                try {
                    if (v8Var.S() != 10) {
                        throw new q8("JSON document was not fully consumed.");
                    }
                } catch (s9 e6) {
                    throw new q8(e6);
                } catch (IOException e7) {
                    throw new q8(e7);
                }
            }
        }
        if (cls == Integer.TYPE) {
            cls = Integer.class;
        } else if (cls == Float.TYPE) {
            cls = Float.class;
        } else if (cls == Byte.TYPE) {
            cls = Byte.class;
        } else if (cls == Double.TYPE) {
            cls = Double.class;
        } else if (cls == Long.TYPE) {
            cls = Long.class;
        } else if (cls == Character.TYPE) {
            cls = Character.class;
        } else if (cls == Boolean.TYPE) {
            cls = Boolean.class;
        } else if (cls == Short.TYPE) {
            cls = Short.class;
        } else if (cls == Void.TYPE) {
            cls = Void.class;
        }
        return cls.cast(objB);
    }

    public jf e(pf pfVar) {
        boolean z;
        ThreadLocal threadLocal = (ThreadLocal) this.c;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.d;
        jf jfVar = (jf) concurrentHashMap.get(pfVar);
        if (jfVar != null) {
            return jfVar;
        }
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            jf jfVar2 = (jf) map.get(pfVar);
            if (jfVar2 != null) {
                return jfVar2;
            }
            z = false;
        }
        try {
            s7 s7Var = new s7();
            s7Var.a = null;
            map.put(pfVar, s7Var);
            Iterator it = ((List) this.g).iterator();
            jf jfVarA = null;
            while (it.hasNext()) {
                jfVarA = ((kf) it.next()).a(this, pfVar);
                if (jfVarA != null) {
                    if (s7Var.a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    s7Var.a = jfVarA;
                    map.put(pfVar, jfVarA);
                    break;
                }
            }
            if (z) {
                threadLocal.remove();
            }
            if (jfVarA == null) {
                k3.x(pfVar, "GSON (2.10.1) cannot handle ");
                return null;
            }
            if (z) {
                concurrentHashMap.putAll(map);
            }
            return jfVarA;
        } catch (Throwable th) {
            if (z) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public NotifyBean g() {
        String strB = g8.B((Context) this.c, "need_notify_sota_update_data", "");
        nb.a("RUSShelfHelper", "business data:" + strB);
        try {
            return (NotifyBean) new bc(1).d(strB, NotifyBean.class);
        } catch (Exception e) {
            nb.b("RUSShelfHelper", "parse json failed:" + e.getMessage());
            return null;
        }
    }

    public void h(List list, String str, boolean z) {
        nb.a("RUSShelfHelper", "sota notify.");
        Intent intent = new Intent("oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS");
        intent.putStringArrayListExtra("ROM_UPDATE_CONFIG_LIST", (ArrayList) list);
        if (!z) {
            intent.setFlags(1073741824);
        } else if (TextUtils.isEmpty(str)) {
            return;
        } else {
            intent.setPackage(str);
        }
        ((Context) this.c).getApplicationContext().sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
    }

    public String i(Object obj, Class cls) {
        StringWriter stringWriter = new StringWriter();
        try {
            w8 w8Var = new w8(stringWriter);
            w8Var.f = this.b;
            w8Var.e = false;
            w8Var.h = false;
            j(obj, cls, w8Var);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new q8(e);
        }
    }

    public void j(Object obj, Class cls, w8 w8Var) {
        jf jfVarE = e(new pf(cls));
        boolean z = w8Var.e;
        w8Var.e = true;
        boolean z2 = w8Var.f;
        w8Var.f = this.b;
        boolean z3 = w8Var.h;
        w8Var.h = false;
        try {
            try {
                try {
                    jfVarE.c(w8Var, obj);
                    w8Var.e = z;
                    w8Var.f = z2;
                    w8Var.h = z3;
                } catch (IOException e) {
                    throw new q8(e);
                }
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            w8Var.e = z;
            w8Var.f = z2;
            w8Var.h = z3;
            throw th;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "{serializeNulls:false,factories:" + ((List) this.g) + ",instanceCreators:" + ((i1) this.e) + "}";
            default:
                return super.toString();
        }
    }
}
