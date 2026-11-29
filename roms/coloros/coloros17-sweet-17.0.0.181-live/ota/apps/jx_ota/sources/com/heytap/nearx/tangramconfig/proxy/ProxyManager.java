package com.heytap.nearx.tangramconfig.proxy;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.common.Logger;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.Env;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.anotation.AnnotationParser;
import com.heytap.nearx.tangramconfig.api.ConfigParser;
import com.heytap.nearx.tangramconfig.api.FileService;
import com.heytap.nearx.tangramconfig.api.IConfigParserRegister;
import com.heytap.nearx.tangramconfig.impl.FileServiceImpl;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014JE\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u001a\u0010\u001c\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\r0\u001b\"\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010 \u001a\u00020\u001d2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110\"2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b#\u0010$JI\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010,\"\u0004\b\u0000\u0010%2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001b2\u0006\u0010+\u001a\u00020)¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u001d2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u001d¢\u0006\u0004\b3\u00104R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00105R&\u00108\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\t068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020/0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010=\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00109R0\u0010>\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110\"068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00109R\u001b\u0010D\u001a\u00020?8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/heytap/nearx/tangramconfig/proxy/ProxyManager;", "Lcom/heytap/nearx/tangramconfig/api/ConfigParser;", "Lcom/heytap/nearx/tangramconfig/api/IConfigParserRegister;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfigCtrl", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "Ljava/lang/reflect/Method;", Constants.MessagerConstants.METHOD_KEY, "Lcom/heytap/nearx/tangramconfig/proxy/ServiceMethod;", "loadServiceMethod", "(Ljava/lang/reflect/Method;)Lcom/heytap/nearx/tangramconfig/proxy/ServiceMethod;", "T", "Ljava/lang/Class;", "service", "", "configId", "", "configType", "newProxy$com_heytap_nearx_tangramconfig", "(Ljava/lang/Class;Ljava/lang/String;I)Ljava/lang/Object;", "newProxy", "configParser", "Lcom/heytap/nearx/tangramconfig/Env;", "apiEnv", "Lcom/heytap/common/Logger;", "logger", "", "clazz", "Lkotlin/n;", "registerConfigParser", "(Lcom/heytap/nearx/tangramconfig/api/ConfigParser;Lcom/heytap/nearx/tangramconfig/Env;Lcom/heytap/common/Logger;[Ljava/lang/Class;)V", "registerConfigInfo", "(Ljava/lang/Class;Ljava/lang/String;I)V", "Lkotlin/Pair;", "configInfo", "(Ljava/lang/Class;)Lkotlin/Pair;", "H", "p", "Ljava/lang/reflect/Type;", Message.TYPE, "", "annotations", "annotation", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "parseParamsHandler", "(Ljava/lang/reflect/Method;ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "Lcom/heytap/nearx/tangramconfig/anotation/AnnotationParser;", "annotationParser", "registerAnnotationParser", "(Lcom/heytap/nearx/tangramconfig/anotation/AnnotationParser;)V", "clear", "()V", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "serviceMethodCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "parameterAnnotationHandlers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "configParserMap", "configServiceCache", "Lcom/heytap/nearx/tangramconfig/impl/FileServiceImpl;", "fileService$delegate", "Lkotlin/Lazy;", "getFileService$com_heytap_nearx_tangramconfig", "()Lcom/heytap/nearx/tangramconfig/impl/FileServiceImpl;", "fileService", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProxyManager implements ConfigParser, IConfigParserRegister {
    private final TangramConfigCtrl cloudConfigCtrl;
    private final ConcurrentHashMap<Class<?>, ConfigParser> configParserMap;
    private final ConcurrentHashMap<Class<?>, Pair<String, Integer>> configServiceCache;

    /* JADX INFO: renamed from: fileService$delegate, reason: from kotlin metadata */
    private final Lazy fileService;
    private final CopyOnWriteArrayList<AnnotationParser> parameterAnnotationHandlers;
    private final ConcurrentHashMap<Method, ServiceMethod<Object>> serviceMethodCache;

    public ProxyManager(TangramConfigCtrl cloudConfigCtrl) {
        j.g(cloudConfigCtrl, "cloudConfigCtrl");
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.serviceMethodCache = new ConcurrentHashMap<>();
        this.parameterAnnotationHandlers = new CopyOnWriteArrayList<>();
        this.configParserMap = new ConcurrentHashMap<>();
        this.configServiceCache = new ConcurrentHashMap<>();
        this.fileService = LazyKt.lazy(new a() { // from class: com.heytap.nearx.tangramconfig.proxy.ProxyManager$fileService$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final FileServiceImpl mo43invoke() {
                return new FileServiceImpl(this.this$0.cloudConfigCtrl, this.this$0.cloudConfigCtrl.getLogger());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized ServiceMethod<?> loadServiceMethod(Method method) {
        ServiceMethod<?> annotations;
        annotations = this.serviceMethodCache.get(method);
        if (annotations == null) {
            annotations = ServiceMethod.INSTANCE.parseAnnotations(this.cloudConfigCtrl, method);
            this.serviceMethodCache.put(method, annotations);
        }
        return annotations;
    }

    public static /* synthetic */ Object newProxy$com_heytap_nearx_tangramconfig$default(ProxyManager proxyManager, Class cls, String str, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            i9 = 1;
        }
        return proxyManager.newProxy$com_heytap_nearx_tangramconfig(cls, str, i9);
    }

    public static /* synthetic */ void registerConfigInfo$default(ProxyManager proxyManager, Class cls, String str, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        proxyManager.registerConfigInfo(cls, str, i9);
    }

    public final void clear() {
        this.serviceMethodCache.clear();
        this.parameterAnnotationHandlers.clear();
        this.configParserMap.clear();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ConfigParser
    public Pair<String, Integer> configInfo(Class<?> service) {
        j.g(service, "service");
        if (this.configServiceCache.containsKey(service)) {
            Pair<String, Integer> pair = this.configServiceCache.get(service);
            j.d(pair);
            return pair;
        }
        ConfigParser configParser = this.configParserMap.get(service);
        if (configParser == null) {
            configParser = ConfigParser.INSTANCE.getDEFAULT();
        }
        Pair<String, Integer> pairConfigInfo = configParser.configInfo(service);
        this.configServiceCache.put(service, pairConfigInfo);
        return pairConfigInfo;
    }

    public final FileServiceImpl getFileService$com_heytap_nearx_tangramconfig() {
        return (FileServiceImpl) this.fileService.getValue();
    }

    public final <T> T newProxy$com_heytap_nearx_tangramconfig(Class<T> service, final String configId, int configType) {
        j.g(service, "service");
        UtilsKt.validateServiceInterface(service);
        return FileService.class.isAssignableFrom(service) ? (T) getFileService$com_heytap_nearx_tangramconfig() : (T) Proxy.newProxyInstance(service.getClassLoader(), new Class[]{service}, new InvocationHandler() { // from class: com.heytap.nearx.tangramconfig.proxy.ProxyManager$newProxy$1
            private final Object[] emptyArgs = new Object[0];

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                j.g(proxy, "proxy");
                j.g(method, "method");
                if (j.b(method.getDeclaringClass(), Object.class)) {
                    j.d(args);
                    return method.invoke(this, Arrays.copyOf(args, args.length));
                }
                ServiceMethod serviceMethodLoadServiceMethod = this.this$0.loadServiceMethod(method);
                String str = configId;
                if (args == null) {
                    args = this.emptyArgs;
                    j.e(args, "null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
                }
                return serviceMethodLoadServiceMethod.invoke$com_heytap_nearx_tangramconfig(str, args);
            }
        });
    }

    public final <H> ParameterHandler<H> parseParamsHandler(Method method, int p6, Type type, Annotation[] annotations, Annotation annotation) {
        Object next;
        j.g(method, "method");
        j.g(type, "type");
        j.g(annotations, "annotations");
        j.g(annotation, "annotation");
        Iterator<T> it = this.parameterAnnotationHandlers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((AnnotationParser) next).isSupport(annotation));
        AnnotationParser annotationParser = (AnnotationParser) next;
        if (annotationParser != null) {
            return annotationParser.parseParamAnnotationHandler(this.cloudConfigCtrl, method, p6, type, annotations, annotation);
        }
        return null;
    }

    public final void registerAnnotationParser(AnnotationParser annotationParser) {
        j.g(annotationParser, "annotationParser");
        if (this.parameterAnnotationHandlers.contains(annotationParser)) {
            return;
        }
        this.parameterAnnotationHandlers.add(annotationParser);
    }

    public final void registerConfigInfo(Class<?> service, String configId, int configType) {
        j.g(service, "service");
        j.g(configId, "configId");
        if (!this.configServiceCache.containsKey(service)) {
            this.configServiceCache.put(service, new Pair<>(configId, Integer.valueOf(configType)));
            return;
        }
        Logger.w$default(this.cloudConfigCtrl.getLogger(), "ProxyManager", "you have already registered " + service + ", " + this.configServiceCache.get(service), null, null, 12, null);
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigParserRegister
    public void registerConfigParser(ConfigParser configParser, Env apiEnv, Logger logger, Class<?>... clazz) {
        j.g(apiEnv, "apiEnv");
        j.g(logger, "logger");
        j.g(clazz, "clazz");
        if (configParser != null) {
            for (Class<?> cls : clazz) {
                String first = configParser.configInfo(cls).getFirst();
                if (first == null || first.length() == 0) {
                    UtilsKt.configError("custom configParser " + cls.getName() + " configCode must not be null or empty !!!", apiEnv, logger);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls2 : clazz) {
            if (!this.configParserMap.containsKey(cls2)) {
                arrayList.add(cls2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.configParserMap.put((Class) it.next(), configParser == null ? ConfigParser.INSTANCE.getDEFAULT() : configParser);
        }
    }
}
