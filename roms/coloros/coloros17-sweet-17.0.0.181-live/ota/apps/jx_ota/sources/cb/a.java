package cb;

import a5.e;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.emoji2.text.o;
import androidx.emoji2.text.s;
import com.oplus.drs.core.upload.upload.ChannelType;
import g.f;
import hg.k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import k.j;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.h;
import okio.Segment;
import v8.d;
import va.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile a f2885e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2887b;
    public final Object c;
    public final Object d;

    public a(Context context) {
        this.f2887b = new ConcurrentHashMap();
        this.c = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f2886a = k.q(context);
        HandlerThread handlerThread = new HandlerThread("DRS-CPPool-Evict");
        handlerThread.start();
        this.d = new Handler(handlerThread.getLooper());
    }

    public static a e(Context context) {
        a aVar = f2885e;
        if (aVar == null) {
            synchronized (a.class) {
                try {
                    aVar = f2885e;
                    if (aVar == null) {
                        aVar = new a(context);
                        f2885e = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return aVar;
    }

    public void a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((j) this.f2887b).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i9 = 0; i9 < size; i9++) {
                a(arrayList2.get(i9), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public void b() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) ((ConcurrentHashMap) this.f2887b).get("com.oplus.framework.network.drs.sdk.track");
        if (contentProviderClient == null) {
            a.a.o("DRS_SDK_COMM_CPClientPool", "evict: no cached client for authority=com.oplus.framework.network.drs.sdk.track");
        } else if (!((Set) this.c).add("com.oplus.framework.network.drs.sdk.track")) {
            a.a.o("DRS_SDK_COMM_CPClientPool", "evict: ping already in-flight for authority=com.oplus.framework.network.drs.sdk.track");
        } else {
            a.a.T("DRS_SDK_COMM_CPClientPool", "evict: ping-verifying before evict, authority=com.oplus.framework.network.drs.sdk.track");
            ((Handler) this.d).post(new e(4, this, contentProviderClient));
        }
    }

    public ContentProviderClient c() {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        ContentProviderClient contentProviderClient = (ContentProviderClient) ((ConcurrentHashMap) this.f2887b).get("com.oplus.framework.network.drs.sdk.track");
        if (contentProviderClient != null) {
            return contentProviderClient;
        }
        synchronized (((ConcurrentHashMap) this.f2887b)) {
            try {
                ContentProviderClient contentProviderClient2 = (ContentProviderClient) ((ConcurrentHashMap) this.f2887b).get("com.oplus.framework.network.drs.sdk.track");
                if (contentProviderClient2 != null) {
                    return contentProviderClient2;
                }
                a.a.C("DRS_SDK_COMM_CPClientPool", "acquiring new ContentProviderClient, authority=com.oplus.framework.network.drs.sdk.track");
                ContentResolver contentResolver = ((Context) this.f2886a).getContentResolver();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient("com.oplus.framework.network.drs.sdk.track");
                } catch (Throwable unused) {
                    a.a.r("DRS_SDK_COMM_CPClientPool", "acquire failed, authority=com.oplus.framework.network.drs.sdk.track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    contentProviderClientAcquireUnstableContentProviderClient = null;
                }
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    a.a.T("DRS_SDK_COMM_CPClientPool", "acquire returned null, authority=com.oplus.framework.network.drs.sdk.track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return null;
                }
                ((ConcurrentHashMap) this.f2887b).put("com.oplus.framework.network.drs.sdk.track", contentProviderClientAcquireUnstableContentProviderClient);
                a.a.C("DRS_SDK_COMM_CPClientPool", "acquired and cached ContentProviderClient, authority=com.oplus.framework.network.drs.sdk.track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return contentProviderClientAcquireUnstableContentProviderClient;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public f d(g.a aVar) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            f fVar = (f) arrayList.get(i9);
            if (fVar != null && fVar.f8982b == aVar) {
                return fVar;
            }
        }
        f fVar2 = new f((Context) this.f2886a, aVar);
        arrayList.add(fVar2);
        return fVar2;
    }

    public boolean f(g.a aVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f2887b).onActionItemClicked(d(aVar), new MenuItemWrapperICS((Context) this.f2886a, (w.b) menuItem));
    }

    public boolean g(g.a aVar, MenuBuilder menuBuilder) {
        f fVarD = d(aVar);
        j jVar = (j) this.d;
        Menu menuWrapperICS = (Menu) jVar.getOrDefault(menuBuilder, null);
        if (menuWrapperICS == null) {
            menuWrapperICS = new MenuWrapperICS((Context) this.f2886a, menuBuilder);
            jVar.put(menuBuilder, menuWrapperICS);
        }
        return ((ActionMode.Callback) this.f2887b).onCreateActionMode(fVarD, menuWrapperICS);
    }

    public void h(int i9, String str, Throwable th) {
        c cVar = (c) this.f2886a;
        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "sync rules failed, appId=%s, reason=%s, code=%s, msg=%s", null, cVar.f13420a, (String) this.c, Integer.valueOf(i9), str);
        ((va.f) this.d).h(cVar);
    }

    public a(int i9) {
        String str;
        switch (i9) {
            case 5:
                this.f2886a = new androidx.core.util.e(10);
                this.f2887b = new j();
                this.c = new ArrayList();
                this.d = new HashSet();
                break;
            default:
                ExecutorService executorServiceK = r8.e.k();
                this.f2886a = executorServiceK;
                com.oplus.drs.core.upload.upload.j jVar = new com.oplus.drs.core.upload.upload.j(executorServiceK);
                this.f2887b = jVar;
                ExecutorService executorServiceJ = r8.e.j();
                this.c = executorServiceJ;
                EnumMap enumMap = new EnumMap(ChannelType.class);
                enumMap.put(ChannelType.REALTIME, jVar);
                enumMap.put(ChannelType.PSEUDO, executorServiceJ);
                enumMap.put(ChannelType.NON_REALTIME, executorServiceJ);
                this.d = enumMap;
                StringBuilder sb2 = new StringBuilder("WorkerRegistry initialized:\n┌─────────────────┬──────────────────┐\n│ Channel         │ Worker           │\n├─────────────────┼──────────────────┤\n");
                for (Map.Entry entry : enumMap.entrySet()) {
                    Executor executor = (Executor) entry.getValue();
                    if (executor == ((com.oplus.drs.core.upload.upload.j) this.f2887b)) {
                        str = "rtPriorityWorker";
                    } else if (executor == ((ExecutorService) this.f2886a)) {
                        str = "rtWorkerRaw";
                    } else if (executor == ((ExecutorService) this.c)) {
                        str = "nrWorker";
                    } else {
                        str = "unknown";
                    }
                    sb2.append(String.format("│ %-15s │ %-16s │\n", ((ChannelType) entry.getKey()).getDisplayName(), str));
                }
                sb2.append("└─────────────────┴──────────────────┘");
                d.j("WorkerRegistry", sb2.toString());
                break;
        }
    }

    public a(Typeface typeface, androidx.emoji2.text.flatbuffer.b bVar) {
        int i9;
        int i10;
        this.d = typeface;
        this.f2886a = bVar;
        this.c = new s(Segment.SHARE_MINIMUM);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i11 = iA + bVar.f1381a;
            i9 = ((ByteBuffer) bVar.d).getInt(((ByteBuffer) bVar.d).getInt(i11) + i11);
        } else {
            i9 = 0;
        }
        this.f2887b = new char[i9 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i12 = iA2 + bVar.f1381a;
            i10 = ((ByteBuffer) bVar.d).getInt(((ByteBuffer) bVar.d).getInt(i12) + i12);
        } else {
            i10 = 0;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            o oVar = new o(this, i13);
            androidx.emoji2.text.flatbuffer.a aVarC = oVar.c();
            int iA3 = aVarC.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarC.d).getInt(iA3 + aVarC.f1381a) : 0, (char[]) this.f2887b, i13 * 2);
            v6.a.f("invalid metadata codepoint length", oVar.b() > 0);
            ((s) this.c).a(oVar, 0, oVar.b() - 1);
        }
    }

    public a(Context context, ActionMode.Callback callback) {
        this.f2886a = context;
        this.f2887b = callback;
        this.c = new ArrayList();
        this.d = new j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(kotlinx.coroutines.channels.e eVar, sf.d dVar, sf.d dVar2, h hVar) {
        this.f2886a = eVar;
        this.f2887b = (FunctionReferenceImpl) dVar;
        this.c = (FunctionReferenceImpl) dVar2;
        this.d = hVar;
    }

    public a(va.f fVar, c cVar, String str, String str2) {
        this.d = fVar;
        this.f2886a = cVar;
        this.f2887b = str;
        this.c = str2;
    }
}
