package com.oplus.drs.track.init;

import com.oplus.drs.track.ITrackApi;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f7839b;

    public /* synthetic */ k(long j2, int i9) {
        this.f7838a = i9;
        this.f7839b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final long j2 = this.f7839b;
        switch (this.f7838a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = f.f7828a;
                f.a(j2, new sf.a() { // from class: com.oplus.drs.track.init.TrackApiBootstrapper$rescueFlushStateIfRacedToReady$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // sf.a
                    /* JADX INFO: renamed from: invoke */
                    public final ITrackApi mo43invoke() {
                        AtomicReference atomicReference = m.f7840a;
                        return m.g(j2);
                    }
                });
                break;
            case 1:
                ConcurrentLinkedDeque concurrentLinkedDeque = g.f7829a;
                g.a(j2, new sf.b() { // from class: com.oplus.drs.track.init.TrackApiBootstrapper$rescueDrainIfRacedToReady$1$1
                    public final void invoke(h ev) {
                        kotlin.jvm.internal.j.g(ev, "ev");
                        m.a(ev);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((h) obj);
                        return n.f10928a;
                    }
                });
                break;
            default:
                sf.a aVar = new sf.a() { // from class: com.oplus.drs.track.init.TrackApiBootstrapper$onAppInitialized$1$resolver$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // sf.a
                    /* JADX INFO: renamed from: invoke */
                    public final ITrackApi mo43invoke() {
                        AtomicReference atomicReference = m.f7840a;
                        return m.g(j2);
                    }
                };
                f.a(j2, aVar);
                boolean zAdd = m.f7843f.add(Long.valueOf(j2));
                f.a(j2, aVar);
                ConcurrentLinkedDeque concurrentLinkedDeque2 = g.f7829a;
                g.a(j2, new sf.b() { // from class: com.oplus.drs.track.init.TrackApiBootstrapper$onAppInitialized$1$1
                    public final void invoke(h ev) {
                        kotlin.jvm.internal.j.g(ev, "ev");
                        m.a(ev);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((h) obj);
                        return n.f10928a;
                    }
                });
                try {
                    nb.c.b();
                    Result.m48constructorimpl(n.f10928a);
                } catch (Throwable th) {
                    Result.m48constructorimpl(kotlin.d.a(th));
                }
                if (zAdd) {
                    com.oplus.drs.rom.sdk.comm.log.c.e("TrackApiBootstrapper", "onAppInitialized appId=%s, flush done", Long.valueOf(j2));
                }
                break;
        }
    }
}
