package org.apache.commons.compress.archivers;

import a8.m;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import com.coui.component.responsiveui.ResponsiveUIFeature;
import com.coui.component.responsiveui.status.WindowFeature;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import java.util.function.Function;
import ka.i;
import org.apache.commons.compress.archivers.dump.DumpArchiveEntry;
import org.apache.commons.compress.archivers.dump.DumpArchiveInputStream;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.harmony.pack200.CPMethodOrField;
import org.apache.commons.compress.harmony.pack200.CPSignature;
import org.apache.commons.compress.harmony.pack200.CpBands;
import org.apache.commons.io.filefilter.AndFileFilter;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.OrFileFilter;
import org.apache.commons.io.monitor.FileAlterationMonitor;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.lang3.ArchUtils;
import org.apache.commons.lang3.CharSet;
import org.apache.commons.lang3.EnumUtils;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.arch.Processor;
import org.apache.commons.lang3.concurrent.BackgroundInitializer;
import org.apache.commons.lang3.concurrent.MultiBackgroundInitializer;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableConsumer;
import org.apache.commons.lang3.text.StrBuilder;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7608b;

    public /* synthetic */ d(int i7, Object obj) {
        this.f7607a = i7;
        this.f7608b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z10;
        switch (this.f7607a) {
            case 0:
                ((Lister) this.f7608b).println((TarArchiveEntry) obj);
                return;
            case 1:
                ((DumpArchiveInputStream) this.f7608b).lambda$readDirectoryEntry$1((DumpArchiveEntry) obj);
                return;
            case 2:
                ((ZipFile) this.f7608b).lambda$fillNameMap$2((ZipArchiveEntry) obj);
                return;
            case 3:
                ((CpBands) this.f7608b).lambda$removeSignaturesFromCpUTF8$2((CPSignature) obj);
                return;
            case 4:
                CpBands.lambda$addIndices$0((HashMap) this.f7608b, (CPMethodOrField) obj);
                return;
            case 5:
                ((Exception) this.f7608b).addSuppressed((IOException) obj);
                return;
            case 6:
                ((IOException) this.f7608b).addSuppressed((IOException) obj);
                return;
            case 7:
                ((AndFileFilter) this.f7608b).addFileFilter((IOFileFilter) obj);
                return;
            case 8:
                ((OrFileFilter) this.f7608b).addFileFilter((IOFileFilter) obj);
                return;
            case 9:
                ((FileAlterationMonitor) this.f7608b).addObserver((FileAlterationObserver) obj);
                return;
            case 10:
                ArchUtils.addProcessor((String) obj, (Processor) this.f7608b);
                return;
            case 11:
                ((CharSet) this.f7608b).add((String) obj);
                return;
            case 12:
                EnumUtils.lambda$generateBitVectors$0((EnumSet) this.f7608b, (Enum) obj);
                return;
            case 13:
                Functions.accept((Functions.FailableConsumer) this.f7608b, obj);
                return;
            case 14:
                MultiBackgroundInitializer.lambda$initialize$0((ExecutorService) this.f7608b, (BackgroundInitializer) obj);
                return;
            case 15:
                ((PrintStream) this.f7608b).println((String) obj);
                return;
            case 16:
                ((PrintWriter) this.f7608b).println((String) obj);
                return;
            case 17:
                ((Function) this.f7608b).apply(obj);
                return;
            case 18:
                Failable.accept((FailableConsumer<Object, E>) this.f7608b, obj);
                return;
            case 19:
                ((StrBuilder) this.f7608b).append(obj);
                return;
            case 20:
                Boolean bool = (Boolean) obj;
                v5.c cVar = (v5.c) this.f7608b;
                if (cVar.f9839u != bool.booleanValue()) {
                    cVar.f9839u = bool.booleanValue();
                    cVar.f("CrossWindowBlurEnabledListener");
                    cVar.i();
                    return;
                }
                return;
            default:
                ResponsiveUIFeature responsiveUIFeature = (ResponsiveUIFeature) this.f7608b;
                WindowFeature windowFeature = (WindowFeature) obj;
                ResponsiveUIFeature.Companion companion = ResponsiveUIFeature.Companion;
                i.e(windowFeature, "windowFeature");
                b0 b0Var = responsiveUIFeature.f4127b;
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    b0Var.e(windowFeature);
                    return;
                }
                synchronized (b0Var.f1676a) {
                    z10 = b0Var.f1680f == a0.f1675k;
                    b0Var.f1680f = windowFeature;
                    break;
                }
                if (z10) {
                    h.a aVarQ = h.a.q();
                    m mVar = b0Var.j;
                    h.c cVar2 = aVarQ.f6111a;
                    if (cVar2.f6114b == null) {
                        synchronized (cVar2.f6113a) {
                            try {
                                if (cVar2.f6114b == null) {
                                    cVar2.f6114b = Handler.createAsync(Looper.getMainLooper());
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    cVar2.f6114b.post(mVar);
                    return;
                }
                return;
        }
    }
}
