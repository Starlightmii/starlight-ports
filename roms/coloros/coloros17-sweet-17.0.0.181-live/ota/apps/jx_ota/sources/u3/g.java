package u3;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.google.android.datatransport.cct.internal.ClientInfo$ClientType;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.backends.BackendResponse$Status;
import com.heytap.backup.sdk.common.plugin.BRPluginConfigParser;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import p3.j;
import p3.k;
import p3.l;
import p3.m;
import p3.o;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r3.e f13247b;
    public final v3.c c;
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f13248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w3.b f13249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x3.a f13250g;

    public g(Context context, r3.e eVar, v3.c cVar, c cVar2, Executor executor, w3.b bVar, x3.a aVar) {
        this.f13246a = context;
        this.f13247b = eVar;
        this.c = cVar;
        this.d = cVar2;
        this.f13248e = executor;
        this.f13249f = bVar;
        this.f13250g = aVar;
    }

    public final void a(final q3.b bVar, int i9) {
        r3.f fVar;
        long j2;
        r3.a aVar;
        String str;
        com.google.crypto.tink.shaded.protobuf.d dVarD;
        String str2;
        Integer numValueOf;
        k kVar;
        final g gVar = this;
        r3.f fVarA = gVar.f13247b.a(bVar.f12629a);
        long jMax = 0;
        while (true) {
            final int i10 = 0;
            w3.a aVar2 = new w3.a(gVar) { // from class: u3.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ g f13241b;

                {
                    this.f13241b = gVar;
                }

                @Override // w3.a
                public final Object execute() {
                    Boolean bool;
                    switch (i10) {
                        case 0:
                            q3.b bVar2 = bVar;
                            v3.h hVar = (v3.h) this.f13241b.c;
                            SQLiteDatabase sQLiteDatabaseA = hVar.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                Long lB = v3.h.b(sQLiteDatabaseA, bVar2);
                                if (lB == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = hVar.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseA.setTransactionSuccessful();
                                sQLiteDatabaseA.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseA.endTransaction();
                                throw th2;
                            }
                        default:
                            v3.h hVar2 = (v3.h) this.f13241b.c;
                            hVar2.getClass();
                            return (Iterable) hVar2.c(new androidx.window.embedding.a(6, hVar2, bVar));
                    }
                }
            };
            v3.h hVar = (v3.h) gVar.f13249f;
            if (!((Boolean) hVar.d(aVar2)).booleanValue()) {
                final long j3 = jMax;
                final g gVar2 = gVar;
                hVar.d(new w3.a() { // from class: u3.f
                    @Override // w3.a
                    public final Object execute() {
                        g gVar3 = this.f13244a;
                        long jA = gVar3.f13250g.a() + j3;
                        v3.h hVar2 = (v3.h) gVar3.c;
                        q3.b bVar2 = bVar;
                        hVar2.getClass();
                        hVar2.c(new v3.e(jA, bVar2));
                        return null;
                    }
                });
                return;
            }
            final int i11 = 1;
            final Iterable iterable = (Iterable) hVar.d(new w3.a(gVar) { // from class: u3.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ g f13241b;

                {
                    this.f13241b = gVar;
                }

                @Override // w3.a
                public final Object execute() {
                    Boolean bool;
                    switch (i11) {
                        case 0:
                            q3.b bVar2 = bVar;
                            v3.h hVar2 = (v3.h) this.f13241b.c;
                            SQLiteDatabase sQLiteDatabaseA = hVar2.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                Long lB = v3.h.b(sQLiteDatabaseA, bVar2);
                                if (lB == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = hVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseA.setTransactionSuccessful();
                                sQLiteDatabaseA.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseA.endTransaction();
                                throw th2;
                            }
                        default:
                            v3.h hVar3 = (v3.h) this.f13241b.c;
                            hVar3.getClass();
                            return (Iterable) hVar3.c(new androidx.window.embedding.a(6, hVar3, bVar));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (fVarA == null) {
                e9.a.i("Uploader", "Unknown backend for %s, deleting event batch for it...", bVar);
                aVar = new r3.a(BackendResponse$Status.FATAL_ERROR, -1L);
                fVar = fVarA;
                j2 = jMax;
            } else {
                ArrayList<q3.a> arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((v3.b) it.next()).c);
                }
                o3.c cVar = (o3.c) fVarA;
                HashMap map = new HashMap();
                for (q3.a aVar3 : arrayList) {
                    String str3 = aVar3.f12625a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(aVar3);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(aVar3);
                        map.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    q3.a aVar4 = (q3.a) ((List) entry.getValue()).get(0);
                    QosTier qosTier = QosTier.DEFAULT;
                    long jA = cVar.f11992f.a();
                    long jA2 = cVar.f11991e.a();
                    j jVar = new j(ClientInfo$ClientType.ANDROID_FIREBASE, new p3.h(Integer.valueOf(aVar4.b("sdk-version")), aVar4.a("model"), aVar4.a("hardware"), aVar4.a("device"), aVar4.a("product"), aVar4.a("os-uild"), aVar4.a("manufacturer"), aVar4.a("fingerprint"), aVar4.a("locale"), aVar4.a("country"), aVar4.a("mcc_mnc"), aVar4.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = ((List) entry.getValue()).iterator();
                    while (it3.hasNext()) {
                        q3.a aVar5 = (q3.a) it3.next();
                        r3.f fVar2 = fVarA;
                        q3.d dVar = aVar5.c;
                        Iterator it4 = it2;
                        n3.a aVar6 = dVar.f12634a;
                        Iterator it5 = it3;
                        boolean zEquals = aVar6.equals(new n3.a("proto"));
                        byte[] bArr = dVar.f12635b;
                        if (zEquals) {
                            kVar = new k();
                            kVar.f12544b = bArr;
                        } else {
                            if (aVar6.equals(new n3.a(BRPluginConfigParser.JSON_ENCODE))) {
                                String str4 = new String(bArr, Charset.forName("UTF-8"));
                                k kVar2 = new k();
                                kVar2.f12543a = str4;
                                kVar = kVar2;
                            } else {
                                Log.w("TransportRuntime.".concat("CctTransportBackend"), "Received event of unsupported encoding " + aVar6 + ". Skipping...");
                            }
                            it3 = it5;
                            fVarA = fVar2;
                            it2 = it4;
                            jMax = jMax;
                        }
                        kVar.c = Long.valueOf(aVar5.d);
                        kVar.d = Long.valueOf(aVar5.f12627e);
                        String str5 = (String) aVar5.f12628f.get("tz-offset");
                        kVar.f12545e = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        kVar.f12547g = new o(NetworkConnectionInfo$NetworkType.forNumber(aVar5.b("net-type")), NetworkConnectionInfo$MobileSubtype.forNumber(aVar5.b("mobile-subtype")));
                        Integer num = aVar5.f12626b;
                        if (num != null) {
                            kVar.f12546f = num;
                        }
                        String strL = ((Long) kVar.c) == null ? " eventTimeMs" : "";
                        if (((Long) kVar.d) == null) {
                            strL = strL.concat(" eventUptimeMs");
                        }
                        if (((Long) kVar.f12545e) == null) {
                            strL = androidx.view.e.l(strL, " timezoneOffsetSeconds");
                        }
                        if (!strL.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strL));
                        }
                        arrayList4.add(new l(((Long) kVar.c).longValue(), (Integer) kVar.f12546f, ((Long) kVar.d).longValue(), kVar.f12544b, kVar.f12543a, ((Long) kVar.f12545e).longValue(), (o) kVar.f12547g));
                        it3 = it5;
                        fVarA = fVar2;
                        it2 = it4;
                        jMax = jMax;
                    }
                    arrayList3.add(new m(jA, jA2, jVar, numValueOf, str2, arrayList4, qosTier));
                    fVarA = fVarA;
                    it2 = it2;
                    jMax = jMax;
                }
                fVar = fVarA;
                j2 = jMax;
                p3.i iVar = new p3.i(arrayList3);
                byte[] bArr2 = bVar.f12630b;
                URL urlB = cVar.d;
                if (bArr2 != null) {
                    try {
                        o3.a aVarA = o3.a.a(bArr2);
                        str = aVarA.f11986b;
                        if (str == null) {
                            str = null;
                        }
                        String str6 = aVarA.f11985a;
                        if (str6 != null) {
                            urlB = o3.c.b(str6);
                        }
                    } catch (IllegalArgumentException unused2) {
                        aVar = new r3.a(BackendResponse$Status.FATAL_ERROR, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    o3.b bVar2 = new o3.b(urlB, iVar, str);
                    androidx.window.area.c cVar2 = new androidx.window.area.c(cVar, 12);
                    int i12 = 5;
                    do {
                        dVarD = cVar2.d(bVar2);
                        URL url = (URL) dVarD.c;
                        if (url != null) {
                            e9.a.i("CctTransportBackend", "Following redirect to: %s", url);
                            bVar2 = new o3.b(url, bVar2.f11988b, bVar2.c);
                        } else {
                            bVar2 = null;
                        }
                        if (bVar2 == null) {
                            break;
                        } else {
                            i12--;
                        }
                    } while (i12 >= 1);
                    int i13 = dVarD.f6814a;
                    aVar = i13 == 200 ? new r3.a(BackendResponse$Status.OK, dVarD.f6815b) : (i13 >= 500 || i13 == 404) ? new r3.a(BackendResponse$Status.TRANSIENT_ERROR, -1L) : new r3.a(BackendResponse$Status.FATAL_ERROR, -1L);
                } catch (IOException e3) {
                    Log.e("TransportRuntime.".concat("CctTransportBackend"), "Could not make request to the backend", e3);
                    aVar = new r3.a(BackendResponse$Status.TRANSIENT_ERROR, -1L);
                }
            }
            BackendResponse$Status backendResponse$Status = BackendResponse$Status.TRANSIENT_ERROR;
            BackendResponse$Status backendResponse$Status2 = aVar.f12753a;
            if (backendResponse$Status2 == backendResponse$Status) {
                final long j4 = j2;
                hVar.d(new w3.a() { // from class: u3.e
                    @Override // w3.a
                    public final Object execute() {
                        g gVar3 = this.f13242a;
                        v3.h hVar2 = (v3.h) gVar3.c;
                        hVar2.getClass();
                        Iterable iterable2 = iterable;
                        if (iterable2.iterator().hasNext()) {
                            String str7 = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + v3.h.e(iterable2);
                            SQLiteDatabase sQLiteDatabaseA = hVar2.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                sQLiteDatabaseA.compileStatement(str7).execute();
                                sQLiteDatabaseA.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                                sQLiteDatabaseA.setTransactionSuccessful();
                                sQLiteDatabaseA.endTransaction();
                            } catch (Throwable th) {
                                sQLiteDatabaseA.endTransaction();
                                throw th;
                            }
                        }
                        hVar2.c(new v3.e(gVar3.f13250g.a() + j4, bVar));
                        return null;
                    }
                });
                this.d.a(bVar, i9 + 1, true);
                return;
            } else {
                hVar.d(new androidx.window.embedding.a(5, this, iterable));
                jMax = backendResponse$Status2 == BackendResponse$Status.OK ? Math.max(j2, aVar.f12754b) : j2;
                gVar = this;
                fVarA = fVar;
            }
        }
    }
}
