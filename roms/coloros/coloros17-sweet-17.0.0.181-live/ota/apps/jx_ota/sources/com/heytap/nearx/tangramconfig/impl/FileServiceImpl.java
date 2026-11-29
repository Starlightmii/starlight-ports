package com.heytap.nearx.tangramconfig.impl;

import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.EntityProvider;
import com.heytap.nearx.tangramconfig.api.FileService;
import com.heytap.nearx.tangramconfig.observable.Observable;
import com.heytap.nearx.tangramconfig.observable.OnSubscribe;
import com.heytap.nearx.tangramconfig.stat.Const;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.j;
import sf.b;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b*\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0012\u001a\u00020\u000b2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!¨\u0006#"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/FileServiceImpl;", "Lcom/heytap/nearx/tangramconfig/api/FileService;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", Const.PACKAGE_NAME, "Lcom/heytap/common/Logger;", "logger", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Lcom/heytap/common/Logger;)V", "", "", "tag", "Lkotlin/n;", "print", "(Ljava/lang/Object;Ljava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "provider", "watch$com_heytap_nearx_tangramconfig", "(Lcom/heytap/nearx/tangramconfig/api/EntityProvider;)V", "watch", "configId", "Lcom/heytap/nearx/tangramconfig/observable/Observable;", "Ljava/io/File;", "observeFile", "(Ljava/lang/String;)Lcom/heytap/nearx/tangramconfig/observable/Observable;", "file", "(Ljava/lang/String;)Ljava/io/File;", "", "listFiles", "()Ljava/util/List;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Lcom/heytap/common/Logger;", "Ljava/util/concurrent/ConcurrentHashMap;", "fileMap", "Ljava/util/concurrent/ConcurrentHashMap;", "configObservableMap", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FileServiceImpl implements FileService {
    private final TangramConfigCtrl cloudconfig;
    private final ConcurrentHashMap<String, Observable<File>> configObservableMap;
    private final ConcurrentHashMap<String, File> fileMap;
    private final Logger logger;

    public FileServiceImpl(TangramConfigCtrl cloudconfig, Logger logger) {
        j.g(cloudconfig, "cloudconfig");
        j.g(logger, "logger");
        this.cloudconfig = cloudconfig;
        this.logger = logger;
        this.fileMap = new ConcurrentHashMap<>();
        this.configObservableMap = new ConcurrentHashMap<>();
    }

    private final void print(Object obj, String str) {
        Logger.d$default(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void print$default(FileServiceImpl fileServiceImpl, Object obj, String str, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = "FileService";
        }
        fileServiceImpl.print(obj, str);
    }

    @Override // com.heytap.nearx.tangramconfig.api.FileService
    public File file(String configId) {
        j.g(configId, "configId");
        File file = this.fileMap.get(configId);
        if (file != null) {
            return file;
        }
        this.cloudconfig.preloadIfConfigUnExists$com_heytap_nearx_tangramconfig(configId);
        print$default(this, "config【" + configId + "】 is uncached, check file online .. ", null, 1, null);
        return null;
    }

    @Override // com.heytap.nearx.tangramconfig.api.FileService
    public List<File> listFiles() {
        Collection<File> collectionValues = this.fileMap.values();
        j.f(collectionValues, "fileMap.values");
        return n.K0(collectionValues);
    }

    @Override // com.heytap.nearx.tangramconfig.api.FileService
    public Observable<File> observeFile(final String configId) {
        j.g(configId, "configId");
        ConcurrentHashMap<String, Observable<File>> concurrentHashMap = this.configObservableMap;
        Observable<File> observable = concurrentHashMap.get(configId);
        if (observable == null) {
            TangramConfigCtrl.newEntityProvider$com_heytap_nearx_tangramconfig$default(this.cloudconfig, configId, 2, false, 4, null);
            Observable<File> observableCreate = Observable.INSTANCE.create(new OnSubscribe<File>() { // from class: com.heytap.nearx.tangramconfig.impl.FileServiceImpl$observeFile$1$1
                @Override // com.heytap.nearx.tangramconfig.observable.OnSubscribe
                public void call(b subscriber) {
                    j.g(subscriber, "subscriber");
                    File file = this.this$0.file(configId);
                    if (file != null) {
                        subscriber.invoke(file);
                    }
                }
            }, new sf.a() { // from class: com.heytap.nearx.tangramconfig.impl.FileServiceImpl$observeFile$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Object mo43invoke() {
                    m18invoke();
                    return kotlin.n.f10928a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m18invoke() {
                    this.this$0.configObservableMap.remove(configId);
                }
            });
            Observable<File> observablePutIfAbsent = concurrentHashMap.putIfAbsent(configId, observableCreate);
            observable = observablePutIfAbsent == null ? observableCreate : observablePutIfAbsent;
        }
        j.f(observable, "configObservableMap.getO…)\n            }\n        }");
        return observable;
    }

    public final void watch$com_heytap_nearx_tangramconfig(EntityProvider<?> provider) {
        j.g(provider, "provider");
        if (provider instanceof EntityFileProvider) {
            ((EntityFileProvider) provider).observeFileChanged(new c() { // from class: com.heytap.nearx.tangramconfig.impl.FileServiceImpl$watch$1
                {
                    super(2);
                }

                @Override // sf.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (File) obj2);
                    return kotlin.n.f10928a;
                }

                public final void invoke(String configId, File file) {
                    j.g(configId, "configId");
                    j.g(file, "file");
                    if (j.b(this.this$0.fileMap.get(configId), file)) {
                        return;
                    }
                    this.this$0.fileMap.put(configId, file);
                    ConcurrentHashMap concurrentHashMap = this.this$0.configObservableMap;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        if (j.b(entry.getKey(), configId)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        ((Observable) ((Map.Entry) it.next()).getValue()).invoke$com_heytap_nearx_tangramconfig(file);
                    }
                    FileServiceImpl.print$default(this.this$0, "on File configChanged: " + configId + " -> " + file + " ..", null, 1, null);
                }
            });
        }
        if (provider instanceof EntityPluginFileProvider) {
            ((EntityPluginFileProvider) provider).observeFileChanged(new c() { // from class: com.heytap.nearx.tangramconfig.impl.FileServiceImpl$watch$2
                {
                    super(2);
                }

                @Override // sf.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (File) obj2);
                    return kotlin.n.f10928a;
                }

                public final void invoke(String configId, File file) {
                    j.g(configId, "configId");
                    j.g(file, "file");
                    if (j.b(this.this$0.fileMap.get(configId), file)) {
                        return;
                    }
                    this.this$0.fileMap.put(configId, file);
                    ConcurrentHashMap concurrentHashMap = this.this$0.configObservableMap;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        if (j.b(entry.getKey(), configId)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        ((Observable) ((Map.Entry) it.next()).getValue()).invoke$com_heytap_nearx_tangramconfig(file);
                    }
                    FileServiceImpl.print$default(this.this$0, "on File configChanged: " + configId + " -> " + file + " ..", null, 1, null);
                }
            });
        }
    }
}
