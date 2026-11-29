package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.EmptyList;
import kotlin.collections.t;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.n0;
import okhttp3.r;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f12141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final okhttp3.a f12142b;
    public final i c;
    public final r d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.app.i f12143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public hd.g f12144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n0 f12148j;

    public e(l connectionPool, okhttp3.a aVar, i call, r eventListener) {
        kotlin.jvm.internal.j.g(connectionPool, "connectionPool");
        kotlin.jvm.internal.j.g(call, "call");
        kotlin.jvm.internal.j.g(eventListener, "eventListener");
        this.f12141a = connectionPool;
        this.f12142b = aVar;
        this.c = call;
        this.d = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:132:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:141:0x0333  */
    /* JADX WARN: Code duplicated, block: B:142:0x0353  */
    /* JADX WARN: Code duplicated, block: B:181:0x0321 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0354 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x03c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x016e  */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object, java.util.List] */
    public final k a(int i9, int i10, int i11, int i12, boolean z10, boolean z11) throws IOException {
        n0 n0Var;
        androidx.appcompat.app.i iVar;
        hd.g gVar;
        ArrayList arrayList;
        androidx.appcompat.app.i iVar2;
        boolean z12;
        okhttp3.a aVar;
        Proxy proxy;
        String hostName;
        int port;
        List listS;
        List listE;
        boolean zContains;
        m routeDatabase;
        Socket socketL;
        while (!this.c.f12165u) {
            k kVar = this.c.f12160j;
            if (kVar != null) {
                synchronized (kVar) {
                    try {
                        socketL = (kVar.f12174j || !b(kVar.f12168b.f12236a.f12075i)) ? this.c.l() : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.c.f12160j == null) {
                    if (socketL != null) {
                        cg.b.e(socketL);
                    }
                    r rVar = this.d;
                    i call = this.c;
                    rVar.getClass();
                    kotlin.jvm.internal.j.g(call, "call");
                    this.f12145g = 0;
                    this.f12146h = 0;
                    this.f12147i = 0;
                    if (this.f12141a.a(this.f12142b, this.c, null, false)) {
                        kVar = this.c.f12160j;
                        kotlin.jvm.internal.j.d(kVar);
                        r rVar2 = this.d;
                        i call2 = this.c;
                        rVar2.getClass();
                        kotlin.jvm.internal.j.g(call2, "call");
                    } else {
                        n0Var = this.f12148j;
                        try {
                            if (n0Var != null) {
                                this.f12148j = null;
                            } else {
                                iVar = this.f12143e;
                                if (iVar == null && iVar.c()) {
                                    androidx.appcompat.app.i iVar3 = this.f12143e;
                                    kotlin.jvm.internal.j.d(iVar3);
                                    if (!iVar3.c()) {
                                        throw new NoSuchElementException();
                                    }
                                    int i13 = iVar3.f476a;
                                    iVar3.f476a = i13 + 1;
                                    n0Var = (n0) ((ArrayList) iVar3.f477b).get(i13);
                                } else {
                                    gVar = this.f12144f;
                                    if (gVar == null) {
                                        gVar = new hd.g(this.f12142b, this.c.f12153a.getRouteDatabase(), this.c, this.d);
                                        this.f12144f = gVar;
                                    }
                                    if (gVar.l()) {
                                        throw new NoSuchElementException();
                                    }
                                    arrayList = new ArrayList();
                                    while (gVar.f9664b < ((List) gVar.f9667g).size()) {
                                        if (gVar.f9664b < ((List) gVar.f9667g).size()) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        aVar = (okhttp3.a) gVar.c;
                                        if (z12) {
                                            throw new SocketException("No route to " + aVar.f12075i.d + "; exhausted proxy configurations: " + ((List) gVar.f9667g));
                                        }
                                        List list = (List) gVar.f9667g;
                                        int i14 = gVar.f9664b;
                                        gVar.f9664b = i14 + 1;
                                        proxy = (Proxy) list.get(i14);
                                        ArrayList arrayList2 = new ArrayList();
                                        gVar.f9668h = arrayList2;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            x xVar = aVar.f12075i;
                                            hostName = xVar.d;
                                            port = xVar.f12254e;
                                        } else {
                                            SocketAddress proxyAddress = proxy.address();
                                            if (!(proxyAddress instanceof InetSocketAddress)) {
                                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
                                            }
                                            kotlin.jvm.internal.j.f(proxyAddress, "proxyAddress");
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
                                            kotlin.jvm.internal.j.g(inetSocketAddress, "<this>");
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostName = inetSocketAddress.getHostName();
                                                kotlin.jvm.internal.j.f(hostName, "hostName");
                                            } else {
                                                hostName = address.getHostAddress();
                                                kotlin.jvm.internal.j.f(hostName, "address.hostAddress");
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList2.add(InetSocketAddress.createUnresolved(hostName, port));
                                        } else {
                                            byte[] bArr = cg.b.f2947a;
                                            kotlin.jvm.internal.j.g(hostName, "<this>");
                                            if (cg.b.f2950f.matches(hostName)) {
                                                listE = o9.e.E(InetAddress.getByName(hostName));
                                            } else {
                                                ((r) gVar.f9666f).getClass();
                                                okhttp3.f call3 = (okhttp3.f) gVar.f9665e;
                                                kotlin.jvm.internal.j.g(call3, "call");
                                                ((i6.e) aVar.f12069a).getClass();
                                                try {
                                                    InetAddress[] allByName = InetAddress.getAllByName(hostName);
                                                    kotlin.jvm.internal.j.f(allByName, "getAllByName(hostname)");
                                                    int length = allByName.length;
                                                    if (length != 0) {
                                                        listS = length != 1 ? kotlin.collections.k.S(allByName) : o9.e.E(allByName[0]);
                                                    } else {
                                                        listS = EmptyList.INSTANCE;
                                                    }
                                                    if (listS.isEmpty()) {
                                                        throw new UnknownHostException(aVar.f12069a + " returned no addresses for " + hostName);
                                                    }
                                                    listE = listS;
                                                } catch (NullPointerException e3) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostName));
                                                    unknownHostException.initCause(e3);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator it = listE.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = gVar.f9668h.iterator();
                                        while (it2.hasNext()) {
                                            n0 n0Var2 = new n0((okhttp3.a) gVar.c, proxy, (InetSocketAddress) it2.next());
                                            m mVar = (m) gVar.d;
                                            synchronized (mVar) {
                                                zContains = mVar.f12184a.contains(n0Var2);
                                            }
                                            if (zContains) {
                                                ((ArrayList) gVar.f9669i).add(n0Var2);
                                            } else {
                                                arrayList.add(n0Var2);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        t.w0(arrayList, (ArrayList) gVar.f9669i);
                                        ((ArrayList) gVar.f9669i).clear();
                                    }
                                    iVar2 = new androidx.appcompat.app.i();
                                    iVar2.f477b = arrayList;
                                    this.f12143e = iVar2;
                                    if (!this.c.f12165u) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.f12141a.a(this.f12142b, this.c, arrayList, false)) {
                                        kVar = this.c.f12160j;
                                        kotlin.jvm.internal.j.d(kVar);
                                        r rVar3 = this.d;
                                        i call4 = this.c;
                                        rVar3.getClass();
                                        kotlin.jvm.internal.j.g(call4, "call");
                                    } else {
                                        if (iVar2.c()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i15 = iVar2.f476a;
                                        iVar2.f476a = i15 + 1;
                                        n0Var = (n0) arrayList.get(i15);
                                        kVar = new k(this.f12141a, n0Var);
                                        this.c.f12167w = kVar;
                                        kVar.c(i9, i10, i11, i12, z10, this.c, this.d);
                                        this.c.f12167w = null;
                                        routeDatabase = this.c.f12153a.getRouteDatabase();
                                        synchronized (routeDatabase) {
                                            routeDatabase.f12184a.remove(n0Var);
                                        }
                                        if (this.f12141a.a(this.f12142b, this.c, arrayList, true)) {
                                            k kVar2 = this.c.f12160j;
                                            kotlin.jvm.internal.j.d(kVar2);
                                            this.f12148j = n0Var;
                                            Socket socket = kVar.d;
                                            kotlin.jvm.internal.j.d(socket);
                                            cg.b.e(socket);
                                            r rVar4 = this.d;
                                            i call5 = this.c;
                                            rVar4.getClass();
                                            kotlin.jvm.internal.j.g(call5, "call");
                                            kVar = kVar2;
                                        } else {
                                            synchronized (kVar) {
                                                l lVar = this.f12141a;
                                                lVar.getClass();
                                                byte[] bArr2 = cg.b.f2947a;
                                                lVar.d.add(kVar);
                                                lVar.f12183b.b(lVar.c, 0L);
                                                this.c.c(kVar);
                                            }
                                            r rVar5 = this.d;
                                            i call6 = this.c;
                                            rVar5.getClass();
                                            kotlin.jvm.internal.j.g(call6, "call");
                                        }
                                    }
                                }
                            }
                            kVar.c(i9, i10, i11, i12, z10, this.c, this.d);
                            this.c.f12167w = null;
                            routeDatabase = this.c.f12153a.getRouteDatabase();
                            synchronized (routeDatabase) {
                                routeDatabase.f12184a.remove(n0Var);
                                if (this.f12141a.a(this.f12142b, this.c, arrayList, true)) {
                                    k kVar3 = this.c.f12160j;
                                    kotlin.jvm.internal.j.d(kVar3);
                                    this.f12148j = n0Var;
                                    Socket socket2 = kVar.d;
                                    kotlin.jvm.internal.j.d(socket2);
                                    cg.b.e(socket2);
                                    r rVar6 = this.d;
                                    i call7 = this.c;
                                    rVar6.getClass();
                                    kotlin.jvm.internal.j.g(call7, "call");
                                    kVar = kVar3;
                                } else {
                                    synchronized (kVar) {
                                        l lVar2 = this.f12141a;
                                        lVar2.getClass();
                                        byte[] bArr3 = cg.b.f2947a;
                                        lVar2.d.add(kVar);
                                        lVar2.f12183b.b(lVar2.c, 0L);
                                        this.c.c(kVar);
                                        r rVar7 = this.d;
                                        i call8 = this.c;
                                        rVar7.getClass();
                                        kotlin.jvm.internal.j.g(call8, "call");
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            this.c.f12167w = null;
                            throw th2;
                        }
                        arrayList = null;
                        kVar = new k(this.f12141a, n0Var);
                        this.c.f12167w = kVar;
                    }
                } else if (socketL != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.f12145g = 0;
                this.f12146h = 0;
                this.f12147i = 0;
                if (this.f12141a.a(this.f12142b, this.c, null, false)) {
                    kVar = this.c.f12160j;
                    kotlin.jvm.internal.j.d(kVar);
                    r rVar8 = this.d;
                    i call9 = this.c;
                    rVar8.getClass();
                    kotlin.jvm.internal.j.g(call9, "call");
                } else {
                    n0Var = this.f12148j;
                    if (n0Var != null) {
                        this.f12148j = null;
                    } else {
                        iVar = this.f12143e;
                        if (iVar == null) {
                        }
                        gVar = this.f12144f;
                        if (gVar == null) {
                            gVar = new hd.g(this.f12142b, this.c.f12153a.getRouteDatabase(), this.c, this.d);
                            this.f12144f = gVar;
                        }
                        if (gVar.l()) {
                            throw new NoSuchElementException();
                        }
                        arrayList = new ArrayList();
                        while (gVar.f9664b < ((List) gVar.f9667g).size()) {
                            if (gVar.f9664b < ((List) gVar.f9667g).size()) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            aVar = (okhttp3.a) gVar.c;
                            if (z12) {
                                throw new SocketException("No route to " + aVar.f12075i.d + "; exhausted proxy configurations: " + ((List) gVar.f9667g));
                            }
                            List list2 = (List) gVar.f9667g;
                            int i16 = gVar.f9664b;
                            gVar.f9664b = i16 + 1;
                            proxy = (Proxy) list2.get(i16);
                            ArrayList arrayList3 = new ArrayList();
                            gVar.f9668h = arrayList3;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                x xVar2 = aVar.f12075i;
                                hostName = xVar2.d;
                                port = xVar2.f12254e;
                            } else {
                                x xVar3 = aVar.f12075i;
                                hostName = xVar3.d;
                                port = xVar3.f12254e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            t.w0(arrayList, (ArrayList) gVar.f9669i);
                            ((ArrayList) gVar.f9669i).clear();
                        }
                        iVar2 = new androidx.appcompat.app.i();
                        iVar2.f477b = arrayList;
                        this.f12143e = iVar2;
                        if (!this.c.f12165u) {
                            throw new IOException("Canceled");
                        }
                        if (this.f12141a.a(this.f12142b, this.c, arrayList, false)) {
                            kVar = this.c.f12160j;
                            kotlin.jvm.internal.j.d(kVar);
                            r rVar9 = this.d;
                            i call10 = this.c;
                            rVar9.getClass();
                            kotlin.jvm.internal.j.g(call10, "call");
                        } else {
                            if (iVar2.c()) {
                                throw new NoSuchElementException();
                            }
                            int i17 = iVar2.f476a;
                            iVar2.f476a = i17 + 1;
                            n0Var = (n0) arrayList.get(i17);
                            kVar = new k(this.f12141a, n0Var);
                            this.c.f12167w = kVar;
                            kVar.c(i9, i10, i11, i12, z10, this.c, this.d);
                            this.c.f12167w = null;
                            routeDatabase = this.c.f12153a.getRouteDatabase();
                            synchronized (routeDatabase) {
                                routeDatabase.f12184a.remove(n0Var);
                                if (this.f12141a.a(this.f12142b, this.c, arrayList, true)) {
                                    k kVar4 = this.c.f12160j;
                                    kotlin.jvm.internal.j.d(kVar4);
                                    this.f12148j = n0Var;
                                    Socket socket3 = kVar.d;
                                    kotlin.jvm.internal.j.d(socket3);
                                    cg.b.e(socket3);
                                    r rVar10 = this.d;
                                    i call11 = this.c;
                                    rVar10.getClass();
                                    kotlin.jvm.internal.j.g(call11, "call");
                                    kVar = kVar4;
                                } else {
                                    synchronized (kVar) {
                                        l lVar3 = this.f12141a;
                                        lVar3.getClass();
                                        byte[] bArr4 = cg.b.f2947a;
                                        lVar3.d.add(kVar);
                                        lVar3.f12183b.b(lVar3.c, 0L);
                                        this.c.c(kVar);
                                        r rVar11 = this.d;
                                        i call12 = this.c;
                                        rVar11.getClass();
                                        kotlin.jvm.internal.j.g(call12, "call");
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    kVar = new k(this.f12141a, n0Var);
                    this.c.f12167w = kVar;
                    kVar.c(i9, i10, i11, i12, z10, this.c, this.d);
                    this.c.f12167w = null;
                    routeDatabase = this.c.f12153a.getRouteDatabase();
                    synchronized (routeDatabase) {
                        routeDatabase.f12184a.remove(n0Var);
                        if (this.f12141a.a(this.f12142b, this.c, arrayList, true)) {
                            k kVar5 = this.c.f12160j;
                            kotlin.jvm.internal.j.d(kVar5);
                            this.f12148j = n0Var;
                            Socket socket4 = kVar.d;
                            kotlin.jvm.internal.j.d(socket4);
                            cg.b.e(socket4);
                            r rVar12 = this.d;
                            i call13 = this.c;
                            rVar12.getClass();
                            kotlin.jvm.internal.j.g(call13, "call");
                            kVar = kVar5;
                        } else {
                            synchronized (kVar) {
                                l lVar4 = this.f12141a;
                                lVar4.getClass();
                                byte[] bArr5 = cg.b.f2947a;
                                lVar4.d.add(kVar);
                                lVar4.f12183b.b(lVar4.c, 0L);
                                this.c.c(kVar);
                                r rVar13 = this.d;
                                i call14 = this.c;
                                rVar13.getClass();
                                kotlin.jvm.internal.j.g(call14, "call");
                            }
                        }
                    }
                }
            }
            if (kVar.i(z11)) {
                return kVar;
            }
            kVar.k();
            if (this.f12148j == null) {
                androidx.appcompat.app.i iVar4 = this.f12143e;
                if (iVar4 != null ? iVar4.c() : true) {
                    continue;
                } else {
                    hd.g gVar2 = this.f12144f;
                    if (!(gVar2 != null ? gVar2.l() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(x url) {
        kotlin.jvm.internal.j.g(url, "url");
        x xVar = this.f12142b.f12075i;
        return url.f12254e == xVar.f12254e && kotlin.jvm.internal.j.b(url.d, xVar.d);
    }

    public final void c(IOException e3) {
        kotlin.jvm.internal.j.g(e3, "e");
        this.f12148j = null;
        if ((e3 instanceof StreamResetException) && ((StreamResetException) e3).errorCode == ErrorCode.REFUSED_STREAM) {
            this.f12145g++;
        } else if (e3 instanceof ConnectionShutdownException) {
            this.f12146h++;
        } else {
            this.f12147i++;
        }
    }
}
