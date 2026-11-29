package wa;

import a8.d;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.rom.sdk.comm.router.IpcChannelChooser$Transport;
import com.oplus.drs.rom.sdk.comm.sender.SendResult$Code;
import com.oplus.drs.rom.sdk.comm.strategy.IpcFailoverManager;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import ta.c;
import u3.h;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13537b;
    public final TrackType c;
    public final oa.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ua.a f13538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f13539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f13540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f13541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f13542i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f13543j = new AtomicBoolean(false);

    public b(Context context, String str, TrackType trackType, oa.b bVar, ua.a aVar) {
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.f13536a = context;
        this.f13537b = str;
        this.c = trackType;
        this.d = bVar;
        this.f13538e = aVar;
        this.f13539f = c.e(context);
        this.f13540g = new d(context);
        HandlerThread handlerThread = new HandlerThread("drs-sdk-sender");
        handlerThread.start();
        this.f13541h = new Handler(handlerThread.getLooper());
        aVar.f13315e.add(this);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x023f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0245  */
    /* JADX WARN: Code duplicated, block: B:86:0x030a  */
    public final void a() {
        IpcChannelChooser$Transport ipcChannelChooser$Transport;
        long j2;
        int i9;
        ua.a aVar;
        boolean z10;
        int i10;
        ArrayList arrayList;
        List arrayList2;
        b bVar = this;
        ua.a aVar2 = bVar.f13538e;
        IpcChannelChooser$Transport ipcChannelChooser$TransportA = aVar2.a();
        long j3 = aVar2.d.get();
        oa.b bVar2 = bVar.d;
        int iJ = bVar2.j(j3);
        Long lValueOf = Long.valueOf(j3);
        Integer numValueOf = Integer.valueOf(iJ);
        String str = bVar.f13537b;
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_TrackSender", "drainLoop start: transport=%s, epoch=%s, appId=%s, recycledOrphans=%s", ipcChannelChooser$TransportA, lValueOf, str, numValueOf);
        if (ipcChannelChooser$TransportA != IpcChannelChooser$Transport.PROVIDER_NEW) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_TrackSender", "drainLoop: not active transport (%s), exit", ipcChannelChooser$TransportA);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = 0;
        int i11 = 0;
        while (!bVar.f13543j.get()) {
            if (!aVar2.e(ipcChannelChooser$TransportA, j3)) {
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_TrackSender", "drainLoop: transport/epoch mismatch, exit. totalSent=%s, rounds=%s", Integer.valueOf(size), Integer.valueOf(i11));
                return;
            }
            int iC = bVar2.c(j3);
            if (iC <= 0) {
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_TrackSender", "drainLoop: nothing to claim, exit. totalSent=%s, rounds=%s, costMs=%s", Integer.valueOf(size), Integer.valueOf(i11), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            }
            int i12 = i11 + 1;
            List<ClientDataEntity> listH = bVar2.h(j3);
            if (listH == null || listH.isEmpty()) {
                return;
            }
            String str2 = str;
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_TrackSender", "drainLoop round #%s: claimed=%s, queried=%s, epoch=%s", Integer.valueOf(i12), Integer.valueOf(iC), Integer.valueOf(listH.size()), Long.valueOf(j3));
            HashSet hashSet = new HashSet(listH.size() * 2);
            for (ClientDataEntity clientDataEntity : listH) {
                if (clientDataEntity != null) {
                    hashSet.add(Long.valueOf(clientDataEntity.getId()));
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (ClientDataEntity clientDataEntity2 : listH) {
                if (clientDataEntity2 != null) {
                    String appId = clientDataEntity2.getAppId() != null ? clientDataEntity2.getAppId() : "";
                    List list = (List) linkedHashMap.get(appId);
                    int i13 = size;
                    if (list == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(appId, arrayList2);
                    } else {
                        arrayList2 = list;
                    }
                    arrayList2.add(clientDataEntity2);
                    size = i13;
                }
            }
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_TrackSender", "drainLoop round #%s: appId groups=%s", Integer.valueOf(i12), Integer.valueOf(linkedHashMap.size()));
            Iterator it = linkedHashMap.entrySet().iterator();
            size = size;
            while (true) {
                if (!it.hasNext()) {
                    ipcChannelChooser$Transport = ipcChannelChooser$TransportA;
                    j2 = jCurrentTimeMillis;
                    i9 = i12;
                    aVar = aVar2;
                    z10 = false;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = it;
                ArrayList arrayList4 = new ArrayList();
                int i14 = size;
                ArrayList arrayList5 = new ArrayList();
                j2 = jCurrentTimeMillis;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('[');
                ArrayList arrayList6 = new ArrayList();
                Iterator it3 = list2.iterator();
                int i15 = 2;
                while (true) {
                    z10 = true;
                    if (!it3.hasNext()) {
                        break;
                    }
                    ClientDataEntity clientDataEntity3 = (ClientDataEntity) it3.next();
                    if (clientDataEntity3 == null) {
                        aVar2 = aVar2;
                        ipcChannelChooser$TransportA = ipcChannelChooser$TransportA;
                        i10 = i12;
                        arrayList = arrayList6;
                    } else {
                        String data = clientDataEntity3.getData();
                        if (TextUtils.isEmpty(data)) {
                            i10 = i12;
                        } else {
                            i10 = i12;
                            try {
                                new JSONObject(data);
                                Charset charset = StandardCharsets.UTF_8;
                                aVar2 = aVar2;
                                int length = data.getBytes(charset).length;
                                int i16 = !arrayList6.isEmpty() ? 1 : 0;
                                if (arrayList6.isEmpty()) {
                                    ipcChannelChooser$TransportA = ipcChannelChooser$TransportA;
                                } else {
                                    ipcChannelChooser$TransportA = ipcChannelChooser$TransportA;
                                    if (i15 + i16 + length > 614400) {
                                        sb2.append(']');
                                        arrayList3.add(new a(new ArrayList(arrayList6), sb2.toString().getBytes(charset)));
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append('[');
                                        arrayList = new ArrayList();
                                        i15 = 2;
                                        i16 = 0;
                                        sb2 = sb3;
                                    }
                                    if (arrayList.isEmpty() || i15 + length <= 614400) {
                                        if (!arrayList.isEmpty()) {
                                            sb2.append(',');
                                        }
                                        sb2.append(data);
                                        arrayList.add(Long.valueOf(clientDataEntity3.getId()));
                                        i15 = i16 + length + i15;
                                    } else {
                                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_TrackSender", "single row too large, will delete: id=%s, bytes=%s", null, Long.valueOf(clientDataEntity3.getId()), Integer.valueOf(length));
                                        arrayList4.add(Long.valueOf(clientDataEntity3.getId()));
                                    }
                                }
                                arrayList = arrayList6;
                                if (arrayList.isEmpty()) {
                                    if (!arrayList.isEmpty()) {
                                        sb2.append(',');
                                    }
                                    sb2.append(data);
                                    arrayList.add(Long.valueOf(clientDataEntity3.getId()));
                                    i15 = i16 + length + i15;
                                } else {
                                    if (!arrayList.isEmpty()) {
                                        sb2.append(',');
                                    }
                                    sb2.append(data);
                                    arrayList.add(Long.valueOf(clientDataEntity3.getId()));
                                    i15 = i16 + length + i15;
                                }
                            } catch (Throwable unused) {
                                arrayList = arrayList6;
                                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_TrackSender", "poison row, will delete: id=%s", null, Long.valueOf(clientDataEntity3.getId()));
                                arrayList5.add(Long.valueOf(clientDataEntity3.getId()));
                            }
                        }
                        arrayList = arrayList6;
                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_TrackSender", "poison row, will delete: id=%s", null, Long.valueOf(clientDataEntity3.getId()));
                        arrayList5.add(Long.valueOf(clientDataEntity3.getId()));
                    }
                    arrayList6 = arrayList;
                    i12 = i10;
                    aVar2 = aVar2;
                    ipcChannelChooser$TransportA = ipcChannelChooser$TransportA;
                }
                ua.a aVar3 = aVar2;
                ipcChannelChooser$Transport = ipcChannelChooser$TransportA;
                i9 = i12;
                ArrayList arrayList7 = arrayList6;
                if (!arrayList7.isEmpty()) {
                    sb2.append(']');
                    arrayList3.add(new a(new ArrayList(arrayList7), sb2.toString().getBytes(StandardCharsets.UTF_8)));
                }
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_TrackSender", "drainLoop: appId=%s, rows=%s -> slices=%s, poison=%s, oversized=%s", str3, Integer.valueOf(list2.size()), Integer.valueOf(arrayList3.size()), Integer.valueOf(arrayList5.size()), Integer.valueOf(arrayList4.size()));
                if (arrayList5.isEmpty()) {
                    bVar = this;
                } else {
                    int iD = bVar2.d(arrayList5, j3);
                    hashSet.removeAll(arrayList5);
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_TrackSender", "drop %s poison rows, deleted=%s", null, Integer.valueOf(arrayList5.size()), Integer.valueOf(iD));
                    if (iD < arrayList5.size()) {
                        bVar = this;
                        bVar.b(arrayList5, j3);
                    } else {
                        bVar = this;
                    }
                }
                if (!arrayList4.isEmpty()) {
                    int iD2 = bVar2.d(arrayList4, j3);
                    hashSet.removeAll(arrayList4);
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_TrackSender", "drop %s oversized rows (>%sB), deleted=%s", null, Integer.valueOf(arrayList4.size()), 614400, Integer.valueOf(iD2));
                    if (iD2 < arrayList4.size()) {
                        bVar.b(arrayList4, j3);
                    }
                }
                size = i14;
                int i17 = 0;
                while (i17 < arrayList3.size()) {
                    a aVar4 = (a) arrayList3.get(i17);
                    ua.a aVar5 = aVar3;
                    IpcChannelChooser$Transport ipcChannelChooser$Transport2 = ipcChannelChooser$Transport;
                    if (!aVar5.e(ipcChannelChooser$Transport2, j3)) {
                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_TrackSender", "transport changed mid-flight, release remaining=%s", null, Integer.valueOf(hashSet.size()));
                        bVar.b(new ArrayList(hashSet), j3);
                        return;
                    }
                    String string = UUID.randomUUID().toString();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    i17++;
                    Integer numValueOf2 = Integer.valueOf(i17);
                    Integer numValueOf3 = Integer.valueOf(arrayList3.size());
                    ipcChannelChooser$Transport = ipcChannelChooser$Transport2;
                    Integer numValueOf4 = Integer.valueOf(aVar4.f13534a.size());
                    byte[] bArr = aVar4.f13535b;
                    aVar3 = aVar5;
                    String str4 = str3;
                    com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_TrackSender", "drainLoop: sending slice[%s/%s] appId=%s, rows=%s, bodyBytes=%s, reqId=%s", numValueOf2, numValueOf3, str3, numValueOf4, Integer.valueOf(bArr.length), string);
                    d dVarB = bVar.f13539f.b("track", string, bArr);
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                    SendResult$Code sendResult$Code = SendResult$Code.OK;
                    SendResult$Code sendResult$Code2 = (SendResult$Code) dVarB.f167b;
                    boolean z11 = sendResult$Code2 == sendResult$Code;
                    TrackType trackType = bVar.c;
                    if (!z11) {
                        boolean z12 = sendResult$Code2 == SendResult$Code.FLOW_CONTROLLED;
                        String str5 = (String) dVarB.c;
                        if (z12) {
                            bVar.f13540g.u(str4 != null ? str4 : str2);
                            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_TrackSender", "flow controlled, appId=%s, msg=%s, release=%s, costMs=%s", null, str4, str5, Integer.valueOf(hashSet.size()), Long.valueOf(jCurrentTimeMillis3));
                            aVar = aVar3;
                        } else if (sendResult$Code2 == SendResult$Code.PROVIDER_VERSION_TOO_LOW) {
                            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_TrackSender", "drainLoop: version too low, invalidate probe, costMs=%s", null, Long.valueOf(jCurrentTimeMillis3));
                            aVar = aVar3;
                            aVar.d("provider_version_too_low");
                        } else {
                            aVar = aVar3;
                            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_TrackSender", "drainLoop: transport error, msg=%s, release=%s, costMs=%s", null, str5, Integer.valueOf(hashSet.size()), Long.valueOf(jCurrentTimeMillis3));
                            IpcFailoverManager.a(bVar.f13536a, trackType, str5 != null ? str5 : "transport_error");
                            aVar.d("transport_error: " + str5);
                        }
                        bVar.b(new ArrayList(hashSet), j3);
                        break;
                    }
                    ArrayList arrayList8 = aVar4.f13534a;
                    int iD3 = bVar2.d(arrayList8, j3);
                    hashSet.removeAll(arrayList8);
                    size += arrayList8.size();
                    com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_TrackSender", "drainLoop: slice[%s/%s] ok, appId=%s, rows=%s, costMs=%s, totalSent=%s", Integer.valueOf(i17), Integer.valueOf(arrayList3.size()), str4, Integer.valueOf(arrayList8.size()), Long.valueOf(jCurrentTimeMillis3), Integer.valueOf(size));
                    if (iD3 < arrayList8.size()) {
                        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_TrackSender", "deleteByIdsAndEpoch partial: expected=%s, deleted=%s, force release to retry", null, Integer.valueOf(arrayList8.size()), Integer.valueOf(iD3));
                        bVar.b(arrayList8, j3);
                    }
                    IpcFailoverManager.b(trackType);
                    str3 = str4;
                }
                it = it2;
                jCurrentTimeMillis = j2;
                i12 = i9;
                aVar2 = aVar3;
                ipcChannelChooser$TransportA = ipcChannelChooser$Transport;
            }
            if (z10) {
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_TrackSender", "drainLoop exit (error/flow-control): totalSent=%s, rounds=%s, costMs=%s", Integer.valueOf(size), Integer.valueOf(i9), Long.valueOf(System.currentTimeMillis() - j2));
                return;
            }
            aVar2 = aVar;
            str = str2;
            jCurrentTimeMillis = j2;
            i11 = i9;
            ipcChannelChooser$TransportA = ipcChannelChooser$Transport;
        }
    }

    public final void b(ArrayList arrayList, long j2) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.k(arrayList, j2);
    }

    public final void c() {
        if (this.f13543j.get()) {
            return;
        }
        d dVar = this.f13540g;
        String str = this.f13537b;
        if (dVar.s(str)) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_TrackSender", "appId=%s under daily flow control, skip drain", str);
        } else {
            this.f13541h.post(new h(this, 2));
        }
    }
}
