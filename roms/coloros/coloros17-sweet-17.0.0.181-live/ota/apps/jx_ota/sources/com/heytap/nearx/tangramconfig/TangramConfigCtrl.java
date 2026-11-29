package com.heytap.nearx.tangramconfig;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import androidx.view.e;
import com.allawn.cryptography.entity.ExceptionCode;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.common.LogLevel;
import com.heytap.common.Logger;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.v2.result.BaseAppError;
import com.heytap.nearx.tangramconfig.anotation.AnnotationParser;
import com.heytap.nearx.tangramconfig.api.AreaCode;
import com.heytap.nearx.tangramconfig.api.AreaHost;
import com.heytap.nearx.tangramconfig.api.CheckUpdateStatus;
import com.heytap.nearx.tangramconfig.api.ConfigParser;
import com.heytap.nearx.tangramconfig.api.DefaultStatisticHandler;
import com.heytap.nearx.tangramconfig.api.EntityAdapter;
import com.heytap.nearx.tangramconfig.api.EntityConverter;
import com.heytap.nearx.tangramconfig.api.EntityProvider;
import com.heytap.nearx.tangramconfig.api.ExceptionHandler;
import com.heytap.nearx.tangramconfig.api.ICloudConfig;
import com.heytap.nearx.tangramconfig.api.ICloudConfigCtrl;
import com.heytap.nearx.tangramconfig.api.IConfigStateListener;
import com.heytap.nearx.tangramconfig.api.IConfigUpdateListener;
import com.heytap.nearx.tangramconfig.api.IHardcodeSources;
import com.heytap.nearx.tangramconfig.api.IIdProvider;
import com.heytap.nearx.tangramconfig.api.StatisticHandler;
import com.heytap.nearx.tangramconfig.bean.CheckupdateInfo;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.bean.ConfigTraceKt;
import com.heytap.nearx.tangramconfig.bean.ConfigVersionInfo;
import com.heytap.nearx.tangramconfig.bean.CoreEntity;
import com.heytap.nearx.tangramconfig.bean.QueryBuilder;
import com.heytap.nearx.tangramconfig.business.AbsJSonCallBack;
import com.heytap.nearx.tangramconfig.business.ConfigResult;
import com.heytap.nearx.tangramconfig.business.ErrorHelper;
import com.heytap.nearx.tangramconfig.business.IFileCallBack;
import com.heytap.nearx.tangramconfig.business.IFileService;
import com.heytap.nearx.tangramconfig.business.IJSonCallBack;
import com.heytap.nearx.tangramconfig.business.IJSonFileService;
import com.heytap.nearx.tangramconfig.datasource.DataSourceManager;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.heytap.nearx.tangramconfig.datasource.DiscreteTimeManager;
import com.heytap.nearx.tangramconfig.device.ApkBuildInfo;
import com.heytap.nearx.tangramconfig.device.BuildKey;
import com.heytap.nearx.tangramconfig.device.CommonConditions;
import com.heytap.nearx.tangramconfig.device.DeviceInfo;
import com.heytap.nearx.tangramconfig.device.MatchConditions;
import com.heytap.nearx.tangramconfig.impl.EntitiesAdapterImpl;
import com.heytap.nearx.tangramconfig.impl.EntityConverterImpl;
import com.heytap.nearx.tangramconfig.impl.EntityDBProvider;
import com.heytap.nearx.tangramconfig.impl.EntityFileProvider;
import com.heytap.nearx.tangramconfig.impl.EntityPluginFileProvider;
import com.heytap.nearx.tangramconfig.impl.FileServiceImpl;
import com.heytap.nearx.tangramconfig.impl.FixedAreaCodeHost;
import com.heytap.nearx.tangramconfig.impl.InnerConfigUpdateListener;
import com.heytap.nearx.tangramconfig.kit.DataCallback;
import com.heytap.nearx.tangramconfig.net.ICloudHttpClient;
import com.heytap.nearx.tangramconfig.net.INetworkCallback;
import com.heytap.nearx.tangramconfig.observable.Disposable;
import com.heytap.nearx.tangramconfig.observable.Scheduler;
import com.heytap.nearx.tangramconfig.proxy.ParameterHandler;
import com.heytap.nearx.tangramconfig.proxy.ProxyManager;
import com.heytap.nearx.tangramconfig.receiver.NetStateChangeReceiver;
import com.heytap.nearx.tangramconfig.retry.DefaultRetryPolicy;
import com.heytap.nearx.tangramconfig.retry.IRetryPolicy;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.stat.TrackExceptionState;
import com.heytap.nearx.tangramconfig.statistic.Statistics;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.strategy.KitHelper;
import com.heytap.nearx.tangramconfig.util.AppInfoUtil;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import com.heytap.nearx.tangramconfig.util.ProcessProperties;
import com.heytap.nearx.tangramconfig.util.SPUtils;
import com.heytap.nearx.tangramconfig.util.ScreenUtil;
import com.heytap.nearx.tangramconfig.util.SystemProperty;
import com.heytap.nearx.tangramconfig.util.UnzipUtils;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.k;
import kotlin.collections.n;
import kotlin.collections.p;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.io.b;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.o;
import okio.Segment;
import sf.a;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0003\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 Á\u00022\u00020\u00012\u00020\u0002:\u0006Â\u0002Á\u0002Ã\u0002BÙ\u0001\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\u0010\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u0016\u0012\b\b\u0002\u0010 \u001a\u00020\u001c\u0012\b\b\u0002\u0010!\u001a\u00020\u001c\u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010$\u001a\u00020\u0016\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f¢\u0006\u0004\b&\u0010'J%\u0010+\u001a\u00020*2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\b\b\u0002\u0010)\u001a\u00020\u001c¢\u0006\u0004\b+\u0010,J\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160-¢\u0006\u0004\b.\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102J\u001b\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t03H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001603¢\u0006\u0004\b6\u00105J#\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t032\u0006\u00107\u001a\u00020\u0016H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020*2\u0006\u0010:\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020*2\u0006\u0010=\u001a\u00020\tH\u0016¢\u0006\u0004\b>\u0010<J\u0015\u0010@\u001a\u00020*2\u0006\u0010?\u001a\u00020\u001c¢\u0006\u0004\b@\u0010AJ\u000f\u0010D\u001a\u00020\u001cH\u0000¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020\u001cH\u0016¢\u0006\u0004\bE\u0010CJ\u0015\u0010F\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0016¢\u0006\u0004\bF\u0010GJ+\u0010K\u001a\u00020*\"\u0004\b\u0000\u0010H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010J\u001a\u00028\u0000H\u0016¢\u0006\u0004\bK\u0010LJ%\u0010M\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\bM\u0010NJ#\u0010P\u001a\u00028\u0000\"\u0004\b\u0000\u0010H2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\bP\u0010NJ\u0015\u0010R\u001a\u00020Q2\u0006\u00107\u001a\u00020\u0016¢\u0006\u0004\bR\u0010SJ3\u0010P\u001a\u00028\u0000\"\u0004\b\u0000\u0010H2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010T\u001a\u00020\u00162\b\b\u0002\u0010U\u001a\u00020\t¢\u0006\u0004\bP\u0010VJ\u001d\u0010Z\u001a\u00020*2\u0006\u0010W\u001a\u00020\u00162\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\u001d\u0010\\\u001a\u00020*2\u0006\u0010W\u001a\u00020\u00162\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\b\\\u0010[J7\u0010_\u001a\u00020*\"\u0004\b\u0000\u0010]2\u0006\u0010W\u001a\u00020\u00162\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000^¢\u0006\u0004\b_\u0010`J7\u0010a\u001a\u00020*\"\u0004\b\u0000\u0010]2\u0006\u0010W\u001a\u00020\u00162\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000^¢\u0006\u0004\ba\u0010`J5\u0010c\u001a\u00020*\"\u0004\b\u0000\u0010]2\u0006\u0010W\u001a\u00020\u00162\n\u0010b\u001a\u0006\u0012\u0002\b\u00030\u00142\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000^¢\u0006\u0004\bc\u0010`J5\u0010d\u001a\u00020*\"\u0004\b\u0000\u0010]2\u0006\u0010W\u001a\u00020\u00162\n\u0010b\u001a\u0006\u0012\u0002\b\u00030\u00142\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000^¢\u0006\u0004\bd\u0010`J\u000f\u0010e\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH\u0017¢\u0006\u0004\bh\u0010iJ\u001b\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160jH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010p\u001a\u00020\u001c2\u0006\u0010m\u001a\u00020\u001cH\u0000¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\u001cH\u0016¢\u0006\u0004\bp\u0010CJ\u0019\u0010q\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160j¢\u0006\u0004\bq\u0010lJ\r\u0010r\u001a\u00020\u0016¢\u0006\u0004\br\u0010fJ\u0015\u0010t\u001a\u00020*2\u0006\u0010s\u001a\u00020\u0016¢\u0006\u0004\bt\u0010uJ\u001d\u0010w\u001a\u00020\u001c2\u000e\b\u0002\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00160-¢\u0006\u0004\bw\u0010xJ'\u0010{\u001a\u00020\u001c2\u0006\u0010m\u001a\u00020\u001c2\u000e\b\u0002\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00160-H\u0007¢\u0006\u0004\by\u0010zJ\u0015\u0010}\u001a\u00020*2\u0006\u0010|\u001a\u00020\t¢\u0006\u0004\b}\u0010<J;\u0010\u0085\u0001\u001a\u0010\u0012\t\b\u0001\u0012\u0005\u0018\u00010\u0082\u0001\u0018\u00010\u0081\u00012\u0006\u0010~\u001a\u00020\u00162\u0006\u0010\u007f\u001a\u00020\t2\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u001cH\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001JB\u0010\u008e\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u008b\u0001\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u008a\u0001\"\u0004\b\u0000\u0010H2\u0007\u0010\u007f\u001a\u00030\u0086\u00012\u000f\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u0001H\u0000¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001JY\u0010\u0097\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0094\u0001\"\u0005\b\u0000\u0010\u008f\u00012\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u0092\u0001\u001a\u00020\t2\u0007\u0010\u007f\u001a\u00030\u0086\u00012\u000f\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00012\b\u0010\u0093\u0001\u001a\u00030\u0088\u0001H\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001a\u0010\u009a\u0001\u001a\u00020*2\b\u0010\u0099\u0001\u001a\u00030\u0098\u0001¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\"\u0010\u009e\u0001\u001a\u00020*2\u0007\u0010\u009c\u0001\u001a\u00020\t2\u0007\u0010\u009d\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001JA\u0010¤\u0001\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u008a\u0001\"\u0005\b\u0000\u0010 \u0001\"\u0005\b\u0001\u0010¡\u00012\b\u0010¢\u0001\u001a\u00030\u0086\u00012\b\u0010£\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001J4\u0010¨\u0001\u001a\u000b\u0012\u0002\b\u0003\u0012\u0002\b\u00030§\u00012\b\u0010¦\u0001\u001a\u00030\u0086\u00012\u000f\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u0001¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010«\u0001\u001a\u00030ª\u00012\u0006\u0010T\u001a\u00020\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0011\u0010®\u0001\u001a\u00030\u00ad\u0001¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u000f\u0010°\u0001\u001a\u00020\u001c¢\u0006\u0005\b°\u0001\u0010CJ;\u0010³\u0001\u001a\u00020*2\f\b\u0002\u0010²\u0001\u001a\u0005\u0018\u00010±\u00012\u001b\u0010I\u001a\u000f\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00140\u0087\u0001\"\u0006\u0012\u0002\b\u00030\u0014¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0019\u0010¶\u0001\u001a\u00020\u00002\u0007\u0010µ\u0001\u001a\u00020\u0012¢\u0006\u0006\b¶\u0001\u0010·\u0001J=\u0010¸\u0001\u001a\u00020*2\f\b\u0002\u0010²\u0001\u001a\u0005\u0018\u00010±\u00012\u001b\u0010I\u001a\u000f\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00140\u0087\u0001\"\u0006\u0012\u0002\b\u00030\u0014H\u0007¢\u0006\u0006\b¸\u0001\u0010´\u0001J*\u0010»\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t032\n\u0010O\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0001¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001e\u0010¼\u0001\u001a\u00020\u001c2\n\u0010O\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0007¢\u0006\u0006\b¼\u0001\u0010½\u0001J*\u0010¾\u0001\u001a\u00020*2\u0006\u0010U\u001a\u00020\t2\u0006\u0010T\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\tH\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0019\u0010Á\u0001\u001a\u00020*2\u0006\u0010T\u001a\u00020\u0016H\u0000¢\u0006\u0005\bÀ\u0001\u0010uJA\u0010Å\u0001\u001a\u00020*2\u0006\u0010\u0004\u001a\u00020\u00032\u0007\u0010Â\u0001\u001a\u00020\u00162\u0007\u0010Ã\u0001\u001a\u00020\u00162\u0013\u0010Ä\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160jH\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J%\u0010Ê\u0001\u001a\u00020*2\u0007\u0010Ç\u0001\u001a\u00020\u00162\b\u0010É\u0001\u001a\u00030È\u0001H\u0016¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0012\u0010Ì\u0001\u001a\u00020*H\u0016¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0012\u0010Î\u0001\u001a\u00020*H\u0002¢\u0006\u0006\bÎ\u0001\u0010Í\u0001J\u0012\u0010Ï\u0001\u001a\u00020*H\u0002¢\u0006\u0006\bÏ\u0001\u0010Í\u0001J\u0011\u0010Ð\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0005\bÐ\u0001\u0010CJ\u0019\u0010Ñ\u0001\u001a\u00020\u001c2\u0006\u0010m\u001a\u00020\u001cH\u0002¢\u0006\u0005\bÑ\u0001\u0010oJ\u0011\u0010Ò\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0005\bÒ\u0001\u0010CJR\u0010Õ\u0001\u001a\u00020*\"\u0004\b\u0000\u0010]2\u0006\u0010W\u001a\u00020\u00162\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000^2\t\b\u0002\u0010Ó\u0001\u001a\u00020\u001c2\t\b\u0002\u0010Ô\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001JP\u0010×\u0001\u001a\u00020*\"\u0004\b\u0000\u0010]2\u0006\u0010W\u001a\u00020\u00162\n\u0010b\u001a\u0006\u0012\u0002\b\u00030\u00142\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000^2\t\b\u0002\u0010Ó\u0001\u001a\u00020\u001c2\t\b\u0002\u0010Ô\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\b×\u0001\u0010Ö\u0001J\u001a\u0010Ù\u0001\u001a\u00020\u001c2\u0007\u0010Ø\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0005\bÙ\u0001\u0010oJ\u001f\u0010Ù\u0001\u001a\u00020\u001c2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00160-H\u0002¢\u0006\u0005\bÙ\u0001\u0010xJO\u0010Ü\u0001\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u008a\u0001\"\u0005\b\u0000\u0010 \u0001\"\u0005\b\u0001\u0010¡\u00012\n\u0010Û\u0001\u001a\u0005\u0018\u00010Ú\u00012\b\u0010¢\u0001\u001a\u00030\u0086\u00012\b\u0010£\u0001\u001a\u00030\u0086\u0001H\u0002¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001JA\u0010Þ\u0001\u001a\u000b\u0012\u0002\b\u0003\u0012\u0002\b\u00030§\u00012\t\u0010Û\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010¦\u0001\u001a\u00030\u0086\u00012\u000f\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u0001H\u0002¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J)\u0010à\u0001\u001a\u00020*2\u0015\u0010(\u001a\u0011\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u0014\u0018\u00010\u0087\u0001H\u0002¢\u0006\u0006\bà\u0001\u0010á\u0001J\"\u0010ã\u0001\u001a\u00020**\u00030\u0082\u00012\t\b\u0002\u0010â\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0006\bã\u0001\u0010ä\u0001J\"\u0010å\u0001\u001a\u00020**\u00030\u0082\u00012\t\b\u0002\u0010â\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0006\bå\u0001\u0010ä\u0001J\u001a\u0010å\u0001\u001a\u00020*2\u0007\u0010æ\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bå\u0001\u0010uR\u001a\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\u000f\n\u0005\b\u0004\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001R\u001a\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\u000f\n\u0005\b\u0006\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R\u001a\u0010\b\u001a\u00020\u00078\u0006¢\u0006\u000f\n\u0005\b\b\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R\u0019\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010ð\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010ñ\u0001R\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010ò\u0001R\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010ò\u0001R\u001f\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010ò\u0001R\u0019\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0017\u0010ó\u0001\u001a\u0005\bô\u0001\u0010fR\u0017\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001a\u0010õ\u0001R\u0015\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010õ\u0001R\u0019\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\u000e\n\u0005\b\u001d\u0010ö\u0001\u001a\u0005\b÷\u0001\u0010CR\u0019\u0010\u001e\u001a\u00020\u001c8\u0006¢\u0006\u000e\n\u0005\b\u001e\u0010ö\u0001\u001a\u0005\bø\u0001\u0010CR$\u0010 \u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b \u0010ö\u0001\u001a\u0004\b \u0010C\"\u0005\bù\u0001\u0010AR%\u0010!\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b!\u0010ö\u0001\u001a\u0005\bú\u0001\u0010C\"\u0005\bû\u0001\u0010AR\u0019\u0010$\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b$\u0010ó\u0001\u001a\u0005\bü\u0001\u0010fR \u0010ý\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ú\u0001\u0018\u00010-8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010ò\u0001R\u0018\u0010ÿ\u0001\u001a\u00030þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u0018\u0010\u0082\u0002\u001a\u00030\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R)\u0010\u0085\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0081\u00010\u0084\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R$\u0010\u0087\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t0\u0084\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0086\u0002R\u0018\u0010\u0089\u0002\u001a\u00030\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R\u001b\u0010\u008b\u0002\u001a\u0002008\u0006¢\u0006\u000f\n\u0006\b\u008b\u0002\u0010\u008c\u0002\u001a\u0005\b\u008d\u0002\u00102R\u001a\u0010\u008f\u0002\u001a\u00030\u008e\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R\u001c\u0010\u0092\u0002\u001a\u0005\u0018\u00010\u0091\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0016\u0010D\u001a\u00030\u0094\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bD\u0010\u0095\u0002R\u0019\u0010\u0096\u0002\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010ö\u0001R\u0018\u0010\u0098\u0002\u001a\u00030\u0097\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u001c\u0010\u009b\u0002\u001a\u0005\u0018\u00010\u009a\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009c\u0002R\u001c\u0010\u009e\u0002\u001a\u0005\u0018\u00010\u009d\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R\u0017\u0010 \u0002\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0002\u0010ó\u0001R\u0017\u0010¡\u0002\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0002\u0010ó\u0001R\u001c\u0010¢\u0002\u001a\u00020\"8\u0006¢\u0006\u0010\n\u0006\b¢\u0002\u0010£\u0002\u001a\u0006\b¤\u0002\u0010¥\u0002R \u0010§\u0002\u001a\u00030¦\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b§\u0002\u0010¨\u0002\u001a\u0006\b©\u0002\u0010ª\u0002R*\u0010«\u0002\u001a\u00030\u0094\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b«\u0002\u0010\u0095\u0002\u001a\u0006\b¬\u0002\u0010\u00ad\u0002\"\u0006\b®\u0002\u0010¯\u0002R\u001d\u0010°\u0002\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0002\u0010ò\u0001R\u001d\u0010±\u0002\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010ò\u0001R\u001d\u0010³\u0002\u001a\u00030²\u00028\u0006¢\u0006\u0010\n\u0006\b³\u0002\u0010´\u0002\u001a\u0006\bµ\u0002\u0010¶\u0002R\u001d\u0010¸\u0002\u001a\u00030·\u00028\u0006¢\u0006\u0010\n\u0006\b¸\u0002\u0010¹\u0002\u001a\u0006\bº\u0002\u0010»\u0002R\u001d\u0010½\u0002\u001a\u00030¼\u00028\u0006¢\u0006\u0010\n\u0006\b½\u0002\u0010¾\u0002\u001a\u0006\b¿\u0002\u0010À\u0002¨\u0006Ä\u0002"}, d2 = {"Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Lcom/heytap/nearx/tangramconfig/api/ICloudConfigCtrl;", "Lcom/heytap/nearx/tangramconfig/api/ICloudConfig;", "Landroid/content/Context;", "context", "Lcom/heytap/nearx/tangramconfig/Env;", "apiEnv", "Lcom/heytap/common/Logger;", "logger", "", "statisticRatio", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider$Factory;", "providerFactory", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter$Factory;", "entityConverterFactory", "", "Lcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;", "adapterFactories", "Lcom/heytap/nearx/tangramconfig/api/IHardcodeSources;", "localConfigs", "Ljava/lang/Class;", "defaultConfigs", "", Fields.PRODUCT_ID, "configRootDir", "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "matchConditions", "matchConditiones", "", "fireUntilFetched", "networkChangeUpdateSwitch", Fields.PROCESS_NAME_FIELD, "isGatewayUpdate", "enableRandomTimeRequest", "Lcom/heytap/nearx/tangramconfig/api/IIdProvider;", "provider", "defaultIntervalParams", "defaultConfigcodes", "<init>", "(Landroid/content/Context;Lcom/heytap/nearx/tangramconfig/Env;Lcom/heytap/common/Logger;ILcom/heytap/nearx/tangramconfig/api/EntityProvider$Factory;Lcom/heytap/nearx/tangramconfig/api/EntityConverter$Factory;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/device/MatchConditions;Lcom/heytap/nearx/tangramconfig/device/MatchConditions;ZZLjava/lang/String;ZZLcom/heytap/nearx/tangramconfig/api/IIdProvider;Ljava/lang/String;Ljava/util/List;)V", "configs", "syncUpdate", "Lkotlin/n;", "mergeConfigs", "(Ljava/util/List;Z)V", "", "getExtConfigs", "()Ljava/util/List;", "Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;", "getDataMgr", "()Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;", "Lkotlin/Pair;", "productVersion", "()Lkotlin/Pair;", "productGatewayHeader", Fields.CONFIG_CODE, "configCodeVersion", "(Ljava/lang/String;)Lkotlin/Pair;", BRPluginConfig.VERSION, "notifyProductUpdated", "(I)V", "dimen", "notifyConditionDimenChanged", "disable", "disableIntervalTime", "(Z)V", "isInitialized$com_heytap_nearx_tangramconfig", "()Z", "isInitialized", "debuggable", "getConfigsCodeType", "(Ljava/lang/String;)I", "T", "clazz", "impl", "regComponent", "(Ljava/lang/Class;Ljava/lang/Object;)V", "getComponent", "(Ljava/lang/Class;)Ljava/lang/Object;", "service", "create", "Lcom/heytap/nearx/tangramconfig/bean/QueryBuilder;", "from", "(Ljava/lang/String;)Lcom/heytap/nearx/tangramconfig/bean/QueryBuilder;", "configId", "configType", "(Ljava/lang/Class;Ljava/lang/String;I)Ljava/lang/Object;", "configCodes", "Lcom/heytap/nearx/tangramconfig/business/IFileCallBack;", "callback", "getFile", "(Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/business/IFileCallBack;)V", "subscribeFile", "E", "Lcom/heytap/nearx/tangramconfig/business/AbsJSonCallBack;", "getDataList", "(Ljava/lang/String;Ljava/lang/Class;Lcom/heytap/nearx/tangramconfig/business/AbsJSonCallBack;)V", "subscribeDataList", "clsName", "getData", "subcribeData", "getOSVersion", "()Ljava/lang/String;", "Lcom/heytap/nearx/tangramconfig/impl/FileServiceImpl;", "fileService", "()Lcom/heytap/nearx/tangramconfig/impl/FileServiceImpl;", "", "conditions", "()Ljava/util/Map;", "retryState", "checkUpdate$com_heytap_nearx_tangramconfig", "(Z)Z", "checkUpdate", "getStatisticMap", Fields.REGION_CODE_FIELD, AreaHostServiceKt.COUNTRY_CODE, "updateRegionCode", "(Ljava/lang/String;)V", "keyList", "syncKitConfigs", "(Ljava/util/List;)Z", "innerForceUpdate", "(ZLjava/util/List;)Z", "forceUpdate", "progress", "updateProgress", "moduleId", Message.TYPE, "newEntity", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "", "newEntityProvider$com_heytap_nearx_tangramconfig", "(Ljava/lang/String;IZ)Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "newEntityProvider", "Ljava/lang/reflect/Type;", "", "", "annotations", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter;", "Lcom/heytap/nearx/tangramconfig/bean/CoreEntity;", "newEntityConverter$com_heytap_nearx_tangramconfig", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/tangramconfig/api/EntityConverter;", "newEntityConverter", "H", "Ljava/lang/reflect/Method;", Constants.MessagerConstants.METHOD_KEY, "p", "annotation", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "parseParamsHandler$com_heytap_nearx_tangramconfig", "(Ljava/lang/reflect/Method;ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "parseParamsHandler", "Lcom/heytap/nearx/tangramconfig/anotation/AnnotationParser;", "annotationParser", "registerAnnotationParser", "(Lcom/heytap/nearx/tangramconfig/anotation/AnnotationParser;)V", "index", "entityAdapterFactory", "appendEntityAdapter", "(ILcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;)V", "In", "Out", "inType", "outType", "entityConverter", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;)Lcom/heytap/nearx/tangramconfig/api/EntityConverter;", "returnType", "Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;", "entityAdapter", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "trace", "(Ljava/lang/String;)Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "configStateListener", "()Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "isNetworkAvailable", "Lcom/heytap/nearx/tangramconfig/api/ConfigParser;", "configParser", "registerConfigParser", "(Lcom/heytap/nearx/tangramconfig/api/ConfigParser;[Ljava/lang/Class;)V", "iSource", "appendHardcodeSource", "(Lcom/heytap/nearx/tangramconfig/api/IHardcodeSources;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "registerModuleParser", "innerConfigInfo", "(Ljava/lang/Class;)Lkotlin/Pair;", "configInfo", "isModuleInitialized", "(Ljava/lang/Class;)Z", "onConfigItemChecked", "(ILjava/lang/String;I)V", "preloadIfConfigUnExists$com_heytap_nearx_tangramconfig", "preloadIfConfigUnExists", "categoryId", DcsCompatEventConverter.EVT_EVENT_ID, "map", "recordCustomEvent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "msg", "", "throwable", "onUnexpectedException", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "destroy", "()V", "init", "cloudInit", "isMinGatewayRequestInterval", "isMinCheckUpdateInterval", "isConfigNotExistMinInterval", "isSub", "isZip", "innerDataList", "(Ljava/lang/String;Ljava/lang/Class;Lcom/heytap/nearx/tangramconfig/business/AbsJSonCallBack;ZZ)V", "innerGetData", "sync", "dataCheckUpdate", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter$ConverterFactory;", "skipPast", "nextEntityConverter", "(Lcom/heytap/nearx/tangramconfig/api/EntityConverter$ConverterFactory;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;)Lcom/heytap/nearx/tangramconfig/api/EntityConverter;", "nextEntityAdapter", "(Lcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/tangramconfig/api/EntityAdapter;", "appendDefaultConfigs", "([Ljava/lang/Class;)V", "tag", "print", "(Ljava/lang/Object;Ljava/lang/String;)V", "error", Message.MESSAGE, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/heytap/nearx/tangramconfig/Env;", "getApiEnv", "()Lcom/heytap/nearx/tangramconfig/Env;", "Lcom/heytap/common/Logger;", "getLogger", "()Lcom/heytap/common/Logger;", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider$Factory;", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter$Factory;", "Ljava/util/List;", "Ljava/lang/String;", "getProductId", "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "Z", "getFireUntilFetched", "getNetworkChangeUpdateSwitch", "setGatewayUpdate", "getEnableRandomTimeRequest", "setEnableRandomTimeRequest", "getDefaultIntervalParams", "converterFactories", "Lcom/heytap/nearx/tangramconfig/proxy/ProxyManager;", "proxyManager", "Lcom/heytap/nearx/tangramconfig/proxy/ProxyManager;", "Lcom/heytap/nearx/tangramconfig/NearXServiceManager;", "runtimeComponents", "Lcom/heytap/nearx/tangramconfig/NearXServiceManager;", "Ljava/util/concurrent/ConcurrentHashMap;", "configsCache", "Ljava/util/concurrent/ConcurrentHashMap;", "configsCodeTypeCache", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dataSourceManager", "Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;", "getDataSourceManager", "", "lastCheckUpdateTime", "J", "Lcom/heytap/nearx/tangramconfig/receiver/NetStateChangeReceiver;", "mNetStateChangeReceiver", "Lcom/heytap/nearx/tangramconfig/receiver/NetStateChangeReceiver;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "disableInterval", "Ljava/lang/Object;", "lock", "Ljava/lang/Object;", "Landroid/os/Handler;", "mDelayHandler", "Landroid/os/Handler;", "Landroid/os/HandlerThread;", "discreteDelayThread", "Landroid/os/HandlerThread;", "intervalParamsKey", "lastCheckUpdateTimeKey", "idProvider", "Lcom/heytap/nearx/tangramconfig/api/IIdProvider;", "getIdProvider", "()Lcom/heytap/nearx/tangramconfig/api/IIdProvider;", "Lcom/heytap/nearx/tangramconfig/datasource/DiscreteTimeManager;", "discreteTimeManager", "Lcom/heytap/nearx/tangramconfig/datasource/DiscreteTimeManager;", "getDiscreteTimeManager$com_heytap_nearx_tangramconfig", "()Lcom/heytap/nearx/tangramconfig/datasource/DiscreteTimeManager;", "isTaskRunning", "isTaskRunning$com_heytap_nearx_tangramconfig", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setTaskRunning$com_heytap_nearx_tangramconfig", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "aggConfigcodes", "extConfigcodes", "Lcom/heytap/nearx/tangramconfig/strategy/KitHelper;", "kitHelper", "Lcom/heytap/nearx/tangramconfig/strategy/KitHelper;", "getKitHelper", "()Lcom/heytap/nearx/tangramconfig/strategy/KitHelper;", "Lcom/heytap/nearx/tangramconfig/business/ErrorHelper;", "errorHelper", "Lcom/heytap/nearx/tangramconfig/business/ErrorHelper;", "getErrorHelper", "()Lcom/heytap/nearx/tangramconfig/business/ErrorHelper;", "Lcom/heytap/nearx/tangramconfig/impl/InnerConfigUpdateListener;", "innerConfigUpdateListener", "Lcom/heytap/nearx/tangramconfig/impl/InnerConfigUpdateListener;", "getInnerConfigUpdateListener", "()Lcom/heytap/nearx/tangramconfig/impl/InnerConfigUpdateListener;", "Companion", "Builder", "DispatchCallBack", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TangramConfigCtrl implements ICloudConfigCtrl, ICloudConfig {
    public static final String CLOUD_CONFIG_VER = "TAP-APP-CONF-VER";
    public static final int CLOUD_HANDLER_WHAT_TAG = 1;
    public static final int CONFIGID_NOT_EXIST_INTERVAL = 15000;
    public static final int MIN_UPDATE_INTERVAL = 120000;
    private final List<EntityAdapter.Factory> adapterFactories;
    private final List<String> aggConfigcodes;
    private final Env apiEnv;
    private final ConcurrentHashMap<String, EntityProvider<?>> configsCache;
    private final ConcurrentHashMap<String, Integer> configsCodeTypeCache;
    private final Context context;
    private final List<EntityConverter.ConverterFactory> converterFactories;
    private final DataSourceManager dataSourceManager;
    private final List<Class<?>> defaultConfigs;
    private final String defaultIntervalParams;
    private final DirConfig dirConfig;
    private boolean disableInterval;
    private HandlerThread discreteDelayThread;
    private final DiscreteTimeManager discreteTimeManager;
    private boolean enableRandomTimeRequest;
    private final EntityConverter.Factory entityConverterFactory;
    private final ErrorHelper errorHelper;
    private final List<String> extConfigcodes;
    private final boolean fireUntilFetched;
    private final IIdProvider idProvider;
    private final InnerConfigUpdateListener innerConfigUpdateListener;
    private final String intervalParamsKey;
    private boolean isGatewayUpdate;
    private final AtomicBoolean isInitialized;
    private AtomicBoolean isTaskRunning;
    private final KitHelper kitHelper;
    private long lastCheckUpdateTime;
    private final String lastCheckUpdateTimeKey;
    private final List<IHardcodeSources> localConfigs;
    private final Object lock;
    private final Logger logger;
    private Handler mDelayHandler;
    private NetStateChangeReceiver mNetStateChangeReceiver;
    private final MatchConditions matchConditiones;
    private MatchConditions matchConditions;
    private final boolean networkChangeUpdateSwitch;
    private final String productId;
    private final EntityProvider.Factory<?> providerFactory;
    private final ProxyManager proxyManager;
    private final NearXServiceManager runtimeComponents;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int MIN_REQUEST_INTERVAL_GATEWAY = 90000;
    private static final Lazy<ConcurrentHashMap<BuildKey, WeakReference<TangramConfigCtrl>>> ccMap$delegate = LazyKt.lazy(new a() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl$Companion$ccMap$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final ConcurrentHashMap<BuildKey, WeakReference<TangramConfigCtrl>> mo43invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    @Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u000bJ\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b#\u0010\u000bJ!\u0010&\u001a\u00020\u00002\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050$\"\u00020\u0005¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00002\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0$\"\u00020(¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u0005¢\u0006\u0004\b2\u0010\u000bJ\u000f\u00103\u001a\u00020\u0000H\u0007¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u00002\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u0005¢\u0006\u0004\b:\u0010\u000bJ\u0015\u0010<\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u0005¢\u0006\u0004\b<\u0010\u000bJ\u0015\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0000¢\u0006\u0004\b@\u00104J\u0015\u0010B\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u0012¢\u0006\u0004\bB\u0010\u0015J)\u0010E\u001a\u00020\u00002\u001a\u0010D\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030C0$\"\u0006\u0012\u0002\b\u00030C¢\u0006\u0004\bE\u0010FJ5\u0010E\u001a\u00020\u00002\n\b\u0002\u0010H\u001a\u0004\u0018\u00010G2\u001a\u0010D\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030C0$\"\u0006\u0012\u0002\b\u00030C¢\u0006\u0004\bE\u0010IJ\u0019\u0010L\u001a\u00020\u00002\n\u0010K\u001a\u0006\u0012\u0002\b\u00030J¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\u00002\u0006\u0010K\u001a\u00020N¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020\u00002\u0006\u0010K\u001a\u00020Q¢\u0006\u0004\bR\u0010SJ\u0015\u0010U\u001a\u00020\u00002\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bU\u0010VJ!\u0010X\u001a\u00020\u00002\u0006\u0010X\u001a\u00020W2\b\b\u0002\u0010Y\u001a\u00020\u0012H\u0007¢\u0006\u0004\bX\u0010ZJ\u0015\u0010\\\u001a\u00020\u00002\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b\\\u0010]J\u0015\u0010`\u001a\u00020\u00002\u0006\u0010_\u001a\u00020^¢\u0006\u0004\b`\u0010aJ\u0015\u0010c\u001a\u00020\u00002\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bc\u0010dJ\u0015\u0010g\u001a\u00020\u00002\u0006\u0010f\u001a\u00020e¢\u0006\u0004\bg\u0010hJ\r\u0010i\u001a\u00020\u0000¢\u0006\u0004\bi\u00104J\u0015\u0010m\u001a\u00020l2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bm\u0010nJ\u001b\u0010q\u001a\u00020p*\u0002052\u0006\u0010o\u001a\u00020jH\u0002¢\u0006\u0004\bq\u0010rJ\u001b\u0010s\u001a\u00020p*\u0002052\u0006\u0010o\u001a\u00020jH\u0002¢\u0006\u0004\bs\u0010rJ\u0017\u0010v\u001a\u00020u2\u0006\u0010t\u001a\u00020lH\u0002¢\u0006\u0004\bv\u0010wR\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010xR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010yR\u0018\u0010z\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010|R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010}R\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010~R\u0016\u0010#\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010~R!\u0010\u007f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b%\u0010\u0081\u0001R'\u0010\u0082\u0001\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030C\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010\u0084\u0001R\u0019\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010\u0085\u0001R\u0019\u0010\u0086\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010H\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bH\u0010\u0088\u0001R\u001d\u0010\u0089\u0001\u001a\u0006\u0012\u0002\b\u00030J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008b\u0001\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001f\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020Q0\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0081\u0001R\u0019\u0010\u008e\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0017\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\\\u0010\u0093\u0001R\u0019\u0010\u0094\u0001\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0017\u00103\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010\u0096\u0001R\u0019\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bf\u0010\u0097\u0001R\u0019\u0010\u0098\u0001\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0096\u0001R\u0018\u0010\u0099\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010~R\u0018\u0010\u009a\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010~R\u0019\u0010\u009b\u0001\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0096\u0001R\u0017\u0010>\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b>\u0010\u0096\u0001R\u0017\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010\u0087\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010\u009e\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010~R\u0018\u0010\u009f\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010~R\u001f\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u0081\u0001¨\u0006¡\u0001"}, d2 = {"Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "", "<init>", "()V", "", "", "configs", "setDefaultConfigs", "(Ljava/util/List;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "defaultParams", "setDefaultIntervalParams", "(Ljava/lang/String;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "verName", "setVersionName", "Lcom/heytap/nearx/tangramconfig/api/IIdProvider;", "provider", "setProvider", "(Lcom/heytap/nearx/tangramconfig/api/IIdProvider;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "", BRPluginConfig.VERSION, "setVersion", "(I)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/Env;", "env", "apiEnv", "(Lcom/heytap/nearx/tangramconfig/Env;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/common/LogLevel;", "logLevel", "(Lcom/heytap/common/LogLevel;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/common/Logger$ILogHook;", "hook", "logHook", "(Lcom/heytap/common/Logger$ILogHook;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", Fields.PRODUCT_ID, "dir", "configDir", "", "localConfigs", "localAssetConfigs", "([Ljava/lang/String;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/IHardcodeSources;", "hardcodeConfigs", "([Lcom/heytap/nearx/tangramconfig/api/IHardcodeSources;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/AreaCode;", "areaCode", "(Lcom/heytap/nearx/tangramconfig/api/AreaCode;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/AreaHost;", AreaHostServiceKt.AREA_HOST, "(Lcom/heytap/nearx/tangramconfig/api/AreaHost;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "url", "configUpdateUrl", "fireUntilFetched", "()Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/device/ApkBuildInfo;", "params", "setBuildInfo", "(Lcom/heytap/nearx/tangramconfig/device/ApkBuildInfo;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", Fields.PROCESS_NAME_FIELD, "setProcessName", DcsCompatEventConverter.KEY_APP_NAME, "setAppName", "", "enableRandomTimeRequest", "(Z)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "setGatewayUpdate", "time", "setIntervalTime", "Ljava/lang/Class;", "clazz", "defaultConfigs", "([Ljava/lang/Class;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/ConfigParser;", "configParser", "(Lcom/heytap/nearx/tangramconfig/api/ConfigParser;[Ljava/lang/Class;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider$Factory;", "factory", "entityProviderFactory", "(Lcom/heytap/nearx/tangramconfig/api/EntityProvider$Factory;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter$Factory;", "convertFactory", "(Lcom/heytap/nearx/tangramconfig/api/EntityConverter$Factory;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;", "addAdapterFactory", "(Lcom/heytap/nearx/tangramconfig/api/EntityAdapter$Factory;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;", "exceptionHandler", "(Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/StatisticHandler;", "statisticHandler", "sampleRatio", "(Lcom/heytap/nearx/tangramconfig/api/StatisticHandler;I)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/net/INetworkCallback;", "networkCallback", "(Lcom/heytap/nearx/tangramconfig/net/INetworkCallback;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;", "updateListener", "updateCallback", "(Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Ljava/util/concurrent/ExecutorService;", "executorService", "(Ljava/util/concurrent/ExecutorService;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "Lcom/heytap/nearx/tangramconfig/retry/IRetryPolicy;", "mIRetryPolicy", "setRetryPolicy", "(Lcom/heytap/nearx/tangramconfig/retry/IRetryPolicy;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Builder;", "setNetWorkChangeUpdate", "Landroid/content/Context;", "ctx", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "build", "(Landroid/content/Context;)Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "context", "Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "buildCustomParams", "(Lcom/heytap/nearx/tangramconfig/device/ApkBuildInfo;Landroid/content/Context;)Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "buildCustomParames", "ccfit", "Lkotlin/n;", "mergeInstance", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "Lcom/heytap/nearx/tangramconfig/Env;", "Lcom/heytap/common/LogLevel;", "logHooker", "Lcom/heytap/common/Logger$ILogHook;", "Lcom/heytap/nearx/tangramconfig/api/AreaHost;", "Lcom/heytap/nearx/tangramconfig/api/AreaCode;", "Ljava/lang/String;", "assetConfigs", "[Ljava/lang/String;", "Ljava/util/List;", "defaultModule", "[Ljava/lang/Class;", "Lcom/heytap/nearx/tangramconfig/api/ExceptionHandler;", "Lcom/heytap/nearx/tangramconfig/api/StatisticHandler;", "statisticRatio", "I", "Lcom/heytap/nearx/tangramconfig/api/ConfigParser;", "dataProviderFactory", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider$Factory;", "entityConverterFactory", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter$Factory;", "entityAdaptFactories", "apkBuildInfo", "Lcom/heytap/nearx/tangramconfig/device/ApkBuildInfo;", "Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "httpClient", "Lcom/heytap/nearx/tangramconfig/net/ICloudHttpClient;", "Lcom/heytap/nearx/tangramconfig/net/INetworkCallback;", "configUpdateListener", "Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;", "Z", "Lcom/heytap/nearx/tangramconfig/retry/IRetryPolicy;", "switch", "mProcessName", "mAppName", "isGatewayUpdate", "idProvider", "Lcom/heytap/nearx/tangramconfig/api/IIdProvider;", Fields.VERSION_NAME_FIELD, "defaultIntervalParams", "defaultConfigCodes", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private ApkBuildInfo apkBuildInfo;
        private AreaHost areaHost;
        private String[] assetConfigs;
        private IConfigUpdateListener configUpdateListener;
        private List<String> defaultConfigCodes;
        private String defaultIntervalParams;
        private Class<?>[] defaultModule;
        private boolean enableRandomTimeRequest;
        private List<EntityAdapter.Factory> entityAdaptFactories;
        private ExceptionHandler exceptionHandler;
        private boolean fireUntilFetched;
        private ICloudHttpClient httpClient;
        private IIdProvider idProvider;
        private boolean isGatewayUpdate;
        private Logger.ILogHook logHooker;
        private String mAppName;
        private IRetryPolicy mIRetryPolicy;
        private String mProcessName;
        private INetworkCallback networkCallback;
        private StatisticHandler statisticHandler;
        private boolean switch;
        private int version;
        private String versionName;
        private Env apiEnv = Env.RELEASE;
        private LogLevel logLevel = LogLevel.LEVEL_ERROR;
        private AreaCode areaCode = AreaCode.CN;
        private String productId = "";
        private String configDir = "";
        private List<IHardcodeSources> localConfigs = new CopyOnWriteArrayList();
        private int statisticRatio = 100;
        private ConfigParser configParser = ConfigParser.INSTANCE.getDEFAULT();
        private EntityProvider.Factory<?> dataProviderFactory = EntityProvider.INSTANCE.getDEFALUT();
        private EntityConverter.Factory entityConverterFactory = EntityConverterImpl.INSTANCE.getDEFAULT();

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.add(EntitiesAdapterImpl.INSTANCE.getFACTORY());
            this.entityAdaptFactories = copyOnWriteArrayList;
            this.apkBuildInfo = new ApkBuildInfo((String) null, 1, (f) (0 == true ? 1 : 0));
            this.httpClient = ICloudHttpClient.INSTANCE.getDEFAULT();
            this.networkCallback = INetworkCallback.INSTANCE.getDEFAULT();
            this.configUpdateListener = IConfigUpdateListener.INSTANCE.getDEFAULT();
            this.mProcessName = "";
            this.mAppName = "";
            this.idProvider = IIdProvider.INSTANCE.getDEFAULT();
            this.versionName = "";
            this.defaultIntervalParams = "";
            this.defaultConfigCodes = new CopyOnWriteArrayList();
        }

        private final MatchConditions buildCustomParames(ApkBuildInfo apkBuildInfo, Context context) {
            String processName;
            DeviceInfo deviceInfo = new DeviceInfo(context);
            int versionCode = deviceInfo.getVersionCode();
            int i9 = this.version;
            int i10 = i9 > 0 ? i9 : versionCode;
            String str = this.versionName;
            if (str == null || str.length() == 0) {
                this.versionName = deviceInfo.getVersionName();
            }
            CommonConditions exResolution = ScreenUtil.INSTANCE.getExResolution(context);
            if (this.mProcessName.length() > 0) {
                processName = this.mProcessName;
            } else {
                processName = ProcessProperties.INSTANCE.getProcessName(context);
                if (processName == null) {
                    processName = "";
                }
            }
            String str2 = processName;
            String appName = deviceInfo.getAppName();
            String romVersion = deviceInfo.getRomVersion();
            String upperCase = o.w0(apkBuildInfo.getRegion()).toString().toUpperCase();
            j.f(upperCase, "this as java.lang.String).toUpperCase()");
            String channelId = apkBuildInfo.getChannelId();
            String brand = apkBuildInfo.getBrand().length() == 0 ? Build.BRAND : apkBuildInfo.getBrand();
            String buildNo = apkBuildInfo.getBuildNo();
            int adg = apkBuildInfo.getAdg() % ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR;
            LinkedHashMap linkedHashMapV0 = x.v0(apkBuildInfo.getCustomParams());
            String str3 = this.versionName;
            int resolutionWidth = exResolution.getResolutionWidth();
            int resolutionHeight = exResolution.getResolutionHeight();
            j.f(brand, "if (brand.isEmpty()) Build.BRAND else brand");
            return new MatchConditions(str2, upperCase, appName, i10, buildNo, channelId, brand, 0, romVersion, null, adg, 0, linkedHashMapV0, str3, resolutionWidth, resolutionHeight, 2688, null);
        }

        private final MatchConditions buildCustomParams(ApkBuildInfo apkBuildInfo, Context context) {
            String processName;
            DeviceInfo deviceInfo = new DeviceInfo(context);
            int versionCode = deviceInfo.getVersionCode();
            int i9 = this.version;
            int i10 = i9 > 0 ? i9 : versionCode;
            String str = this.versionName;
            if (str == null || str.length() == 0) {
                this.versionName = deviceInfo.getVersionName();
            }
            CommonConditions exResolution = ScreenUtil.INSTANCE.getExResolution(context);
            if (this.mProcessName.length() > 0) {
                processName = this.mProcessName;
            } else {
                processName = ProcessProperties.INSTANCE.getProcessName(context);
                if (processName == null) {
                    processName = "";
                }
            }
            String str2 = processName;
            String packageName = this.mAppName.length() > 0 ? this.mAppName : deviceInfo.getPackageName();
            String romVersion = deviceInfo.getRomVersion();
            String upperCase = o.w0(apkBuildInfo.getRegion()).toString().toUpperCase();
            j.f(upperCase, "this as java.lang.String).toUpperCase()");
            String channelId = apkBuildInfo.getChannelId();
            String brand = apkBuildInfo.getBrand().length() == 0 ? Build.BRAND : apkBuildInfo.getBrand();
            String buildNo = apkBuildInfo.getBuildNo();
            int adg = apkBuildInfo.getAdg() % ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR;
            LinkedHashMap linkedHashMapV0 = x.v0(apkBuildInfo.getCustomParams());
            String str3 = this.versionName;
            int resolutionWidth = exResolution.getResolutionWidth();
            int resolutionHeight = exResolution.getResolutionHeight();
            j.f(brand, "if (brand.isEmpty()) Build.BRAND else brand");
            return new MatchConditions(str2, upperCase, packageName, i10, buildNo, channelId, brand, 0, romVersion, null, adg, 0, linkedHashMapV0, str3, resolutionWidth, resolutionHeight, 2688, null);
        }

        public static /* synthetic */ Builder defaultConfigs$default(Builder builder, ConfigParser configParser, Class[] clsArr, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                configParser = null;
            }
            return builder.defaultConfigs(configParser, clsArr);
        }

        private final void mergeInstance(TangramConfigCtrl ccfit) {
            Class<?>[] clsArr;
            if (this.apiEnv.ordinal() != ccfit.getApiEnv().ordinal()) {
                ccfit.error("you have set different apiEnv with same cloudInstance[" + this.productId + "], current env is " + ccfit.getApiEnv());
            }
            if (!j.b(this.httpClient, ccfit.getComponent(ICloudHttpClient.class))) {
                ccfit.error("you have reset httpClient with cloudInstance[" + this.productId + ']');
            }
            ExceptionHandler exceptionHandler = this.exceptionHandler;
            if (exceptionHandler != null && !j.b(exceptionHandler, ccfit.getComponent(ExceptionHandler.class))) {
                ccfit.error("you have reset ExceptionHandler with cloudInstance[" + this.productId + ']');
            }
            StatisticHandler statisticHandler = this.statisticHandler;
            if (statisticHandler != null && !j.b(statisticHandler, ccfit.getComponent(StatisticHandler.class))) {
                ccfit.error("you have reset StatisticHandler with cloudInstance[" + this.productId + ']');
            }
            IRetryPolicy iRetryPolicy = this.mIRetryPolicy;
            if (iRetryPolicy != null && !j.b(iRetryPolicy, ccfit.getComponent(IRetryPolicy.class))) {
                ccfit.error("you have reset IRetryPolicy with cloudInstance[" + this.productId + ']');
            }
            INetworkCallback iNetworkCallback = this.networkCallback;
            if (iNetworkCallback != null && !j.b(iNetworkCallback, ccfit.getComponent(INetworkCallback.class))) {
                ccfit.error("you have reset INetworkCallback with cloudInstance[" + this.productId + ']');
            }
            if (!j.b(this.dataProviderFactory, ccfit.entityConverterFactory)) {
                ccfit.error("you have set different dataProviderFactory with same cloudInstance[" + this.productId + "]..");
            }
            if (!j.b(this.entityConverterFactory, ccfit.entityConverterFactory)) {
                ccfit.error("you have set different entityConverterFactory with same cloudInstance[" + this.productId + "]..");
            }
            if (!j.b(this.entityAdaptFactories, ccfit.adapterFactories)) {
                ccfit.error("you have set different entityAdaptFactories with same cloudInstance[" + this.productId + "]..");
            }
            if (this.logHooker != null) {
                Logger logger = ccfit.getLogger();
                Logger.ILogHook iLogHook = this.logHooker;
                j.d(iLogHook);
                logger.setLogHook(iLogHook);
            }
            if (!j.b(this.configParser, ConfigParser.INSTANCE.getDEFAULT()) && (clsArr = this.defaultModule) != null) {
                if (!(clsArr.length == 0)) {
                    ConfigParser configParser = this.configParser;
                    j.e(clsArr, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
                    ccfit.registerConfigParser(configParser, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                }
            }
            ccfit.appendDefaultConfigs(this.defaultModule);
            Logger.i$default(ccfit.getLogger(), "CloudConfig", "use cached cloudConfig Instance...", null, null, 12, null);
        }

        public static /* synthetic */ Builder statisticHandler$default(Builder builder, StatisticHandler statisticHandler, int i9, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                i9 = 100;
            }
            return builder.statisticHandler(statisticHandler, i9);
        }

        public final Builder addAdapterFactory(EntityAdapter.Factory factory) {
            j.g(factory, "factory");
            this.entityAdaptFactories.add(factory);
            return this;
        }

        public final Builder apiEnv(Env env) {
            j.g(env, "env");
            this.apiEnv = env;
            if (env.isDebug()) {
                logLevel(LogLevel.LEVEL_VERBOSE);
            }
            return this;
        }

        public final Builder areaCode(AreaCode areaCode) {
            j.g(areaCode, "areaCode");
            this.areaCode = areaCode;
            return this;
        }

        public final Builder areaHost(AreaHost areaHost) {
            j.g(areaHost, "areaHost");
            this.areaHost = areaHost;
            return this;
        }

        public final synchronized TangramConfigCtrl build(Context ctx) {
            Context context;
            j.g(ctx, "ctx");
            if (o.h0(this.productId)) {
                throw new IllegalArgumentException("ensure you have set correct product id before use configs!");
            }
            final Context storageContext = UtilsKt.getStorageContext(ctx);
            if (storageContext == null) {
                storageContext = ctx;
            }
            BuildKey buildKeyBuildKey$com_heytap_nearx_tangramconfig = this.apkBuildInfo.buildKey$com_heytap_nearx_tangramconfig(this.productId);
            Companion companion = TangramConfigCtrl.INSTANCE;
            if (companion.getCcMap$com_heytap_nearx_tangramconfig().get(buildKeyBuildKey$com_heytap_nearx_tangramconfig) != null) {
                WeakReference<TangramConfigCtrl> weakReference = companion.getCcMap$com_heytap_nearx_tangramconfig().get(buildKeyBuildKey$com_heytap_nearx_tangramconfig);
                j.d(weakReference);
                if (weakReference.get() != null) {
                    WeakReference<TangramConfigCtrl> weakReference2 = companion.getCcMap$com_heytap_nearx_tangramconfig().get(buildKeyBuildKey$com_heytap_nearx_tangramconfig);
                    j.d(weakReference2);
                    TangramConfigCtrl tangramConfigCtrl = weakReference2.get();
                    j.d(tangramConfigCtrl);
                    mergeInstance(tangramConfigCtrl);
                    return tangramConfigCtrl;
                }
            }
            if (this.areaHost == null) {
                this.areaHost = this.apiEnv.isDebug() ? new FixedAreaCodeHost(this.apiEnv.testUpdateUrl()) : this.areaCode.areaHost$com_heytap_nearx_tangramconfig();
            }
            String[] strArr = this.assetConfigs;
            if (strArr != null) {
                List<IHardcodeSources> list = this.localConfigs;
                ArrayList arrayList = new ArrayList(strArr.length);
                for (final String str : strArr) {
                    arrayList.add(new IHardcodeSources() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl$Builder$build$3$1
                        @Override // com.heytap.nearx.tangramconfig.api.IHardcodeSources
                        public byte[] sourceBytes() throws IOException {
                            InputStream it = storageContext.getAssets().open(str);
                            j.f(it, "it");
                            byte[] bArrD = b.d(it);
                            it.close();
                            return bArrD;
                        }
                    });
                }
                list.addAll(n.L0(arrayList));
            }
            if (AppInfoUtil.INSTANCE.getLogEnable()) {
                this.logLevel = LogLevel.LEVEL_VERBOSE;
            }
            Logger logger = new Logger(this.logLevel, "NearX.CloudConfig(" + this.productId + ')');
            Logger.ILogHook iLogHook = this.logHooker;
            if (iLogHook != null) {
                logger.setLogHook(iLogHook);
            }
            LogUtils.INSTANCE.attach(logger);
            Context storageContext2 = UtilsKt.getStorageContext(storageContext);
            Context context2 = storageContext2 == null ? storageContext : storageContext2;
            Env env = this.apiEnv;
            int i9 = this.statisticRatio;
            EntityProvider.Factory<?> factory = this.dataProviderFactory;
            EntityConverter.Factory factory2 = this.entityConverterFactory;
            List<EntityAdapter.Factory> list2 = this.entityAdaptFactories;
            List<IHardcodeSources> list3 = this.localConfigs;
            Class<?>[] clsArr = this.defaultModule;
            Context context3 = storageContext;
            TangramConfigCtrl tangramConfigCtrl2 = new TangramConfigCtrl(context2, env, logger, i9, factory, factory2, list2, list3, clsArr != null ? k.S(clsArr) : new CopyOnWriteArrayList(), this.productId, this.configDir, buildCustomParams(this.apkBuildInfo, storageContext), buildCustomParames(this.apkBuildInfo, storageContext), this.fireUntilFetched, this.switch, this.mProcessName, this.isGatewayUpdate, this.enableRandomTimeRequest, this.idProvider, this.defaultIntervalParams, this.defaultConfigCodes, null);
            Object defaultStatisticHandler = this.statisticHandler;
            if (defaultStatisticHandler != null) {
                context = context3;
            } else {
                context = context3;
                defaultStatisticHandler = new DefaultStatisticHandler(context, logger);
            }
            tangramConfigCtrl2.regComponent(StatisticHandler.class, defaultStatisticHandler);
            ExceptionHandler exceptionHandler = this.exceptionHandler;
            if (exceptionHandler != null) {
                tangramConfigCtrl2.regComponent(ExceptionHandler.class, exceptionHandler);
            }
            tangramConfigCtrl2.regComponent(ICloudHttpClient.class, this.httpClient);
            AreaHost areaHost = this.areaHost;
            j.d(areaHost);
            tangramConfigCtrl2.regComponent(AreaHost.class, areaHost);
            Object defaultRetryPolicy = this.mIRetryPolicy;
            if (defaultRetryPolicy == null) {
                defaultRetryPolicy = new DefaultRetryPolicy();
            }
            tangramConfigCtrl2.regComponent(IRetryPolicy.class, defaultRetryPolicy);
            tangramConfigCtrl2.regComponent(INetworkCallback.class, this.networkCallback);
            tangramConfigCtrl2.regComponent(IConfigUpdateListener.class, this.configUpdateListener);
            Class<?>[] clsArr2 = this.defaultModule;
            if (clsArr2 != null && clsArr2.length != 0) {
                tangramConfigCtrl2.registerConfigParser(this.configParser, (Class[]) Arrays.copyOf(clsArr2, clsArr2.length));
            }
            Statistics.INSTANCE.init(context);
            tangramConfigCtrl2.init();
            TangramConfigCtrl.INSTANCE.getCcMap$com_heytap_nearx_tangramconfig().put(buildKeyBuildKey$com_heytap_nearx_tangramconfig, new WeakReference<>(tangramConfigCtrl2));
            return tangramConfigCtrl2;
        }

        public final Builder configDir(String dir) {
            j.g(dir, "dir");
            this.configDir = dir;
            return this;
        }

        public final Builder configUpdateUrl(String url) {
            j.g(url, "url");
            this.areaHost = new FixedAreaCodeHost(url);
            return this;
        }

        public final Builder convertFactory(EntityConverter.Factory factory) {
            j.g(factory, "factory");
            this.entityConverterFactory = factory;
            return this;
        }

        public final Builder defaultConfigs(Class<?>... clazz) {
            j.g(clazz, "clazz");
            this.defaultModule = clazz;
            return this;
        }

        public final Builder enableRandomTimeRequest(boolean enableRandomTimeRequest) {
            this.enableRandomTimeRequest = enableRandomTimeRequest;
            return this;
        }

        public final Builder entityProviderFactory(EntityProvider.Factory<?> factory) {
            j.g(factory, "factory");
            this.dataProviderFactory = factory;
            return this;
        }

        public final Builder exceptionHandler(ExceptionHandler exceptionHandler) {
            j.g(exceptionHandler, "exceptionHandler");
            this.exceptionHandler = exceptionHandler;
            return this;
        }

        public final Builder executorService(ExecutorService executorService) {
            j.g(executorService, "executorService");
            Scheduler.INSTANCE.ioExecutor$com_heytap_nearx_tangramconfig(executorService);
            return this;
        }

        public final Builder fireUntilFetched() {
            this.fireUntilFetched = true;
            return this;
        }

        public final Builder hardcodeConfigs(IHardcodeSources... configs) {
            j.g(configs, "configs");
            List<IHardcodeSources> list = this.localConfigs;
            j.g(list, "<this>");
            list.addAll(k.I(configs));
            return this;
        }

        public final Builder localAssetConfigs(String... localConfigs) {
            j.g(localConfigs, "localConfigs");
            this.assetConfigs = localConfigs;
            return this;
        }

        public final Builder logHook(Logger.ILogHook hook) {
            j.g(hook, "hook");
            this.logHooker = hook;
            return this;
        }

        public final Builder logLevel(LogLevel logLevel) {
            j.g(logLevel, "logLevel");
            this.logLevel = logLevel;
            return this;
        }

        public final Builder networkCallback(INetworkCallback networkCallback) {
            j.g(networkCallback, "networkCallback");
            this.networkCallback = networkCallback;
            return this;
        }

        public final Builder productId(String productId) {
            j.g(productId, "productId");
            this.productId = productId;
            return this;
        }

        public final Builder setAppName(String appName) {
            j.g(appName, "appName");
            this.mAppName = appName;
            return this;
        }

        public final Builder setBuildInfo(ApkBuildInfo params) {
            j.g(params, "params");
            this.apkBuildInfo = params;
            return this;
        }

        public final Builder setDefaultConfigs(List<String> configs) {
            j.g(configs, "configs");
            this.defaultConfigCodes = configs;
            return this;
        }

        public final Builder setDefaultIntervalParams(String defaultParams) {
            j.g(defaultParams, "defaultParams");
            this.defaultIntervalParams = defaultParams;
            return this;
        }

        public final Builder setGatewayUpdate() {
            this.isGatewayUpdate = true;
            return this;
        }

        public final Builder setIntervalTime(int time) {
            Companion companion = TangramConfigCtrl.INSTANCE;
            companion.setMIN_REQUEST_INTERVAL_GATEWAY(time * 1000);
            LogUtils.d$default(LogUtils.INSTANCE, "CloudConfigCtrl", "MIN_REQUEST_INTERVAL_GATEWAY is " + (companion.getMIN_REQUEST_INTERVAL_GATEWAY() / 1000) + " seconds", null, new Object[0], 4, null);
            return this;
        }

        public final Builder setNetWorkChangeUpdate() {
            this.switch = true;
            return this;
        }

        public final Builder setProcessName(String processName) {
            j.g(processName, "processName");
            this.mProcessName = processName;
            return this;
        }

        public final Builder setProvider(IIdProvider provider) {
            j.g(provider, "provider");
            this.idProvider = provider;
            return this;
        }

        public final Builder setRetryPolicy(IRetryPolicy mIRetryPolicy) {
            j.g(mIRetryPolicy, "mIRetryPolicy");
            this.mIRetryPolicy = mIRetryPolicy;
            return this;
        }

        public final Builder setVersion(int version) {
            this.version = version;
            return this;
        }

        public final Builder setVersionName(String verName) {
            j.g(verName, "verName");
            this.versionName = verName;
            return this;
        }

        public final Builder statisticHandler(StatisticHandler statisticHandler) {
            j.g(statisticHandler, "statisticHandler");
            return statisticHandler$default(this, statisticHandler, 0, 2, null);
        }

        public final Builder updateCallback(IConfigUpdateListener updateListener) {
            j.g(updateListener, "updateListener");
            this.configUpdateListener = updateListener;
            return this;
        }

        public final Builder defaultConfigs(ConfigParser configParser, Class<?>... clazz) {
            j.g(clazz, "clazz");
            this.defaultModule = clazz;
            if (configParser != null) {
                this.configParser = configParser;
            }
            return this;
        }

        public final Builder statisticHandler(StatisticHandler statisticHandler, int sampleRatio) {
            j.g(statisticHandler, "statisticHandler");
            return this;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R-\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000f8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$Companion;", "", "()V", "CLOUD_CONFIG_VER", "", "CLOUD_HANDLER_WHAT_TAG", "", "CONFIGID_NOT_EXIST_INTERVAL", "MIN_REQUEST_INTERVAL_GATEWAY", "getMIN_REQUEST_INTERVAL_GATEWAY", "()I", "setMIN_REQUEST_INTERVAL_GATEWAY", "(I)V", "MIN_UPDATE_INTERVAL", "ccMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/heytap/nearx/tangramconfig/device/BuildKey;", "Ljava/lang/ref/WeakReference;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "getCcMap$com_heytap_nearx_tangramconfig", "()Ljava/util/concurrent/ConcurrentHashMap;", "ccMap$delegate", "Lkotlin/Lazy;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final ConcurrentHashMap<BuildKey, WeakReference<TangramConfigCtrl>> getCcMap$com_heytap_nearx_tangramconfig() {
            return (ConcurrentHashMap) TangramConfigCtrl.ccMap$delegate.getValue();
        }

        public final int getMIN_REQUEST_INTERVAL_GATEWAY() {
            return TangramConfigCtrl.MIN_REQUEST_INTERVAL_GATEWAY;
        }

        public final void setMIN_REQUEST_INTERVAL_GATEWAY(int i9) {
            TangramConfigCtrl.MIN_REQUEST_INTERVAL_GATEWAY = i9;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl$DispatchCallBack;", "Landroid/os/Handler$Callback;", "configCtrl", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "handleMessage", "", "msg", "Landroid/os/Message;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class DispatchCallBack implements Handler.Callback {
        private final TangramConfigCtrl configCtrl;

        public DispatchCallBack(TangramConfigCtrl configCtrl) {
            j.g(configCtrl, "configCtrl");
            this.configCtrl = configCtrl;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(android.os.Message msg) {
            j.g(msg, "msg");
            if (msg.what == 1) {
                this.configCtrl.getDiscreteTimeManager().clearDiscreteTimes();
                Object obj = msg.obj;
                TangramConfigCtrl tangramConfigCtrl = this.configCtrl;
                j.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                if (!tangramConfigCtrl.dataCheckUpdate((List<String>) obj)) {
                    this.configCtrl.getIsTaskRunning().set(false);
                }
            }
            return true;
        }
    }

    public /* synthetic */ TangramConfigCtrl(Context context, Env env, Logger logger, int i9, EntityProvider.Factory factory, EntityConverter.Factory factory2, List list, List list2, List list3, String str, String str2, MatchConditions matchConditions, MatchConditions matchConditions2, boolean z10, boolean z11, String str3, boolean z12, boolean z13, IIdProvider iIdProvider, String str4, List list4, f fVar) {
        this(context, env, logger, i9, factory, factory2, list, list2, list3, str, str2, matchConditions, matchConditions2, z10, z11, str3, z12, z13, iIdProvider, str4, list4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void appendDefaultConfigs(Class<?>[] configs) {
        if (configs == null || configs.length == 0) {
            return;
        }
        DataSourceManager dataSourceManager = this.dataSourceManager;
        ArrayList arrayList = new ArrayList(configs.length);
        for (Class<?> cls : configs) {
            arrayList.add(innerConfigInfo(cls).getFirst());
        }
        dataSourceManager.onConfigBuild$com_heytap_nearx_tangramconfig(arrayList);
        if (!this.isGatewayUpdate || this.dirConfig.productVersion() == 0) {
            innerForceUpdate$default(this, false, null, 2, null);
        } else {
            Logger.d$default(this.logger, "appendDefaultConfigs", "使用内存已有tangram，初始化不进行请求更新", null, null, 12, null);
        }
    }

    private final void cloudInit() {
        Log.d("NearX.CloudConfig", "cloudInit sdk version : unspecified app name : " + this.matchConditions.getPackage_name());
        SPUtils.INSTANCE.init(this.context, this.matchConditions.getProcessName());
        this.discreteTimeManager.initProductTimeParams(this.enableRandomTimeRequest, this.intervalParamsKey, this.lastCheckUpdateTimeKey, this.defaultIntervalParams);
        this.kitHelper.init();
        AreaHost areaHost = (AreaHost) getComponent(AreaHost.class);
        if (areaHost != null) {
            areaHost.onAttach(this);
        }
        TrackExceptionState.INSTANCE.registerExceptionCollector(this.context, "unspecified");
        IRetryPolicy iRetryPolicy = (IRetryPolicy) getComponent(IRetryPolicy.class);
        if (iRetryPolicy != null) {
            iRetryPolicy.attach(this, this.context, this.matchConditions.toMap());
        }
        IConfigUpdateListener iConfigUpdateListener = (IConfigUpdateListener) getComponent(IConfigUpdateListener.class);
        if (iConfigUpdateListener != null) {
            this.innerConfigUpdateListener.addConfigUpdateListener(iConfigUpdateListener);
        }
        List<Class<?>> list = this.defaultConfigs;
        ArrayList arrayList = new ArrayList(p.u0(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(innerConfigInfo((Class) it.next()).getFirst());
        }
        this.dataSourceManager.validateLocalConfigs$com_heytap_nearx_tangramconfig(this.context, this.localConfigs, arrayList, new c() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.cloudInit.2
            {
                super(2);
            }

            @Override // sf.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((List<ConfigData>) obj, (a) obj2);
                return kotlin.n.f10928a;
            }

            public final void invoke(List<ConfigData> list2, a stateListener) {
                j.g(list2, "<anonymous parameter 0>");
                j.g(stateListener, "stateListener");
                if (!TangramConfigCtrl.this.getFireUntilFetched()) {
                    TangramConfigCtrl.this.isInitialized.set(true);
                }
                stateListener.mo43invoke();
                if (!TangramConfigCtrl.this.isNetworkAvailable()) {
                    TangramConfigCtrl.this.isInitialized.compareAndSet(false, true);
                    if (TangramConfigCtrl.this.getKitHelper().canUseKitMode()) {
                        TangramConfigCtrl.this.dataCheckUpdate(false);
                        return;
                    } else {
                        TangramConfigCtrl.this.getDataSourceManager().callOnCheckFailed$com_heytap_nearx_tangramconfig();
                        return;
                    }
                }
                if (TangramConfigCtrl.this.getIsGatewayUpdate() && TangramConfigCtrl.this.dirConfig.productVersion() != 0) {
                    Logger.d$default(TangramConfigCtrl.this.getLogger(), "InitCheckUpdate", "本地存在配置并且已有网关，初始化不进行请求更新", null, null, 12, null);
                    if (TangramConfigCtrl.this.getKitHelper().canUseKitMode()) {
                        TangramConfigCtrl.this.dataCheckUpdate(false);
                        return;
                    }
                    return;
                }
                Logger.d$default(TangramConfigCtrl.this.getLogger(), "InitCheckUpdate", "初始化进行请求更新", null, null, 12, null);
                if (TangramConfigCtrl.this.dirConfig.productVersion() == 0) {
                    Logger.d$default(TangramConfigCtrl.this.getLogger(), "InitCheckUpdate", "本地无缓存，初始化进行请求更新", null, null, 12, null);
                    TangramConfigCtrl.this.dataCheckUpdate(false);
                    return;
                }
                boolean zInnerForceUpdate$default = TangramConfigCtrl.innerForceUpdate$default(TangramConfigCtrl.this, false, null, 2, null);
                TangramConfigCtrl tangramConfigCtrl = TangramConfigCtrl.this;
                tangramConfigCtrl.isInitialized.compareAndSet(false, true);
                if (!zInnerForceUpdate$default) {
                    tangramConfigCtrl.getIsTaskRunning().set(false);
                }
                StringBuilder sb2 = new StringBuilder("on ConfigInstance initialized , net checkUpdating ");
                sb2.append(zInnerForceUpdate$default ? BaseAppError.CODE_SUCCESS_INFO : "failed");
                sb2.append(", and fireUntilFetched[");
                sb2.append(tangramConfigCtrl.getFireUntilFetched());
                sb2.append("]\n");
                TangramConfigCtrl.print$default(tangramConfigCtrl, sb2.toString(), null, 1, null);
                if (zInnerForceUpdate$default) {
                    return;
                }
                tangramConfigCtrl.getDataSourceManager().callOnCheckFailed$com_heytap_nearx_tangramconfig();
            }
        });
    }

    public static /* synthetic */ Object create$default(TangramConfigCtrl tangramConfigCtrl, Class cls, String str, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return tangramConfigCtrl.create(cls, str, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean dataCheckUpdate(boolean sync) {
        boolean zCheckUpdate$default = DataSourceManager.checkUpdate$default(this.dataSourceManager, this.context, new CopyOnWriteArrayList(), false, 4, null);
        if (zCheckUpdate$default) {
            this.lastCheckUpdateTime = System.currentTimeMillis();
        }
        return zCheckUpdate$default;
    }

    private final void error(Object obj, String str) {
        Logger.w$default(this.logger, String.valueOf(str), String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void error$default(TangramConfigCtrl tangramConfigCtrl, Object obj, String str, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = "CloudConfig";
        }
        tangramConfigCtrl.error(obj, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void init() {
        if (UtilsKt.isMainThread()) {
            Scheduler.INSTANCE.executeIO(new androidx.view.b(this, 10));
            return;
        }
        this.dirConfig.needCompatibles();
        LogUtils.d$default(LogUtils.INSTANCE, "CloudConfigCtrl", "running IO Thread", null, new Object[0], 4, null);
        cloudInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(TangramConfigCtrl this$0) {
        j.g(this$0, "this$0");
        this$0.dirConfig.needCompatibles();
        LogUtils.d$default(LogUtils.INSTANCE, "CloudConfigCtrl", " running Main Thread", null, new Object[0], 4, null);
        this$0.cloudInit();
    }

    private final <E> void innerDataList(final String configCodes, final Class<E> clazz, final AbsJSonCallBack<E> callback, boolean isSub, final boolean isZip) {
        if (configCodes == null || o.h0(configCodes)) {
            Logger.e$default(this.logger, "Create", "getJSonConfig方法中配置项config_code参数没有设置，请检查设置...", null, null, 12, null);
            return;
        }
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        Disposable disposableSubscribe = ((IJSonFileService) create(IJSonFileService.class, configCodes, 2)).getJSonFile().subscribe(new sf.b() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.innerDataList.1
            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((File) obj);
                return kotlin.n.f10928a;
            }

            /* JADX WARN: Code duplicated, block: B:22:0x0059 A[Catch: all -> 0x005e, TRY_ENTER, TryCatch #5 {all -> 0x005e, blocks: (B:12:0x0026, B:14:0x002b, B:22:0x0059, B:25:0x0061, B:44:0x0120, B:54:0x0148, B:64:0x015e, B:65:0x0161, B:61:0x015b, B:26:0x009d, B:27:0x00a4, B:29:0x00aa, B:34:0x00b4, B:36:0x00ca, B:40:0x00d3, B:41:0x00d6, B:43:0x011d, B:51:0x0133, B:53:0x0145), top: B:95:0x0026, inners: #3, #4 }] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v2, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r11v3 */
            /* JADX WARN: Type inference failed for: r11v4 */
            /* JADX WARN: Type inference failed for: r11v9 */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public void invoke(File tmpFile) {
                ?? line;
                ?? r11;
                String str = "";
                File tmpFile2 = tmpFile;
                j.g(tmpFile2, "tmpFile");
                try {
                    if (tmpFile.length() == 0) {
                        IJSonCallBack iJSonCallBack = callback;
                        if (iJSonCallBack != null) {
                            iJSonCallBack.onError(-1, null);
                            return;
                        }
                        return;
                    }
                    try {
                        if (isZip) {
                            File fileUnAFileZip = UnzipUtils.unAFileZip(tmpFile);
                            if (fileUnAFileZip != null) {
                                try {
                                    if (fileUnAFileZip.exists()) {
                                        Logger.e$default(this.getLogger(), "Create", "解压后的文件:" + fileUnAFileZip, null, null, 12, null);
                                        tmpFile2 = fileUnAFileZip;
                                    } else {
                                        ref$BooleanRef.element = false;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    tmpFile2 = fileUnAFileZip;
                                }
                            } else {
                                ref$BooleanRef.element = false;
                            }
                        }
                        ConfigVersionInfo configVersionInfo = new ConfigVersionInfo(configCodes, 2, DirConfig.configVersion$default(this.dirConfig, configCodes, 0, 2, null), DirConfig.configMaxVersion$default(this.dirConfig, configCodes, 0, 2, null), this.dirConfig.productVersion());
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(tmpFile2));
                        TangramConfigCtrl tangramConfigCtrl = this;
                        AbsJSonCallBack absJSonCallBack = callback;
                        Type type = clazz;
                        try {
                            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                            ref$ObjectRef.element = "";
                            while (true) {
                                line = bufferedReader.readLine();
                                if (line != 0) {
                                    ref$ObjectRef.element = line;
                                } else {
                                    r11 = 0;
                                }
                                if (r11 == 0) {
                                    break;
                                }
                                r11 = line;
                                str = str + ((String) ref$ObjectRef.element);
                            }
                            if (str != null) {
                                if (str.length() != 0) {
                                    if (absJSonCallBack != null) {
                                        absJSonCallBack.onOriginData(str, configVersionInfo);
                                    }
                                    com.google.gson.b bVar = new com.google.gson.b();
                                    Type type2 = r7.a.a(type).f12770b;
                                    j.f(type2, "getParameterized(\n      …              ).getType()");
                                    Logger.d$default(tangramConfigCtrl.getLogger(), "CloudConfig", "getJSonConfig E : " + type2, null, null, 12, null);
                                    Object objE = bVar.e(str, new r7.a(type2));
                                    j.f(objE, "gson.fromJson<List<E>>(result, listTypes)");
                                    List list = (List) objE;
                                    if (absJSonCallBack != null) {
                                        absJSonCallBack.onConfigDataList((List<E>) list, configVersionInfo);
                                    }
                                    b.a(bufferedReader, null);
                                    if (tmpFile2.exists() && ref$BooleanRef.element) {
                                        tmpFile2.delete();
                                        return;
                                    }
                                    return;
                                }
                                r11 = line;
                            }
                            r11 = line;
                            Logger.d$default(tangramConfigCtrl.getLogger(), "CloudConfig", "getJSonConfig方法中未获取有效数据，请检查设置...", null, null, 12, null);
                            if (absJSonCallBack != null) {
                                absJSonCallBack.onOriginData(str, configVersionInfo);
                            }
                            b.a(bufferedReader, null);
                            if (tmpFile2.exists() && ref$BooleanRef.element) {
                                tmpFile2.delete();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                b.a(bufferedReader, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    tmpFile2 = null;
                }
                try {
                    Logger.e$default(this.getLogger(), "CloudConfig", "CloudConfig 解析数据 " + th.getLocalizedMessage() + ' ' + th.getMessage() + th.getStackTrace(), null, null, 12, null);
                    IJSonCallBack iJSonCallBack2 = callback;
                    if (iJSonCallBack2 != null) {
                        iJSonCallBack2.onError(-1, th);
                    }
                } finally {
                    if (tmpFile2 != null && tmpFile2.exists() && ref$BooleanRef.element) {
                        tmpFile2.delete();
                    }
                }
            }
        }, new sf.b() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.innerDataList.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.n.f10928a;
            }

            public final void invoke(Throwable throwable) {
                j.g(throwable, "throwable");
                Logger.e$default(TangramConfigCtrl.this.getLogger(), "CloudConfig", "CloudConfig JSon 获取数据 " + throwable.getLocalizedMessage() + ' ' + throwable.getMessage() + throwable.getStackTrace(), null, null, 12, null);
                IJSonCallBack iJSonCallBack = callback;
                if (iJSonCallBack != null) {
                    iJSonCallBack.onError(-1, throwable);
                }
            }
        });
        if (isSub) {
            return;
        }
        disposableSubscribe.dispose();
    }

    public static /* synthetic */ void innerDataList$default(TangramConfigCtrl tangramConfigCtrl, String str, Class cls, AbsJSonCallBack absJSonCallBack, boolean z10, boolean z11, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            z10 = false;
        }
        boolean z12 = z10;
        if ((i9 & 16) != 0) {
            z11 = true;
        }
        tangramConfigCtrl.innerDataList(str, cls, absJSonCallBack, z12, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean innerForceUpdate$default(TangramConfigCtrl tangramConfigCtrl, boolean z10, List list, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            list = new CopyOnWriteArrayList();
        }
        return tangramConfigCtrl.innerForceUpdate(z10, list);
    }

    private final <E> void innerGetData(final String configCodes, final Class<?> clsName, final AbsJSonCallBack<E> callback, boolean isSub, final boolean isZip) {
        if (configCodes == null || o.h0(configCodes)) {
            Logger.e$default(this.logger, "Create", "getJSonConfig方法中配置项config_code参数没有设置，请检查设置...", null, null, 12, null);
            return;
        }
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        Disposable disposableSubscribe = ((IJSonFileService) create(IJSonFileService.class, configCodes, 2)).getJSonFile().subscribe(new sf.b() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.innerGetData.1
            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((File) obj);
                return kotlin.n.f10928a;
            }

            /* JADX WARN: Code duplicated, block: B:21:0x0056 A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:16:0x002f, B:18:0x0035, B:21:0x0056), top: B:86:0x002f }] */
            /* JADX WARN: Instruction removed from duplicated block: B:21:0x0056, please report this as an issue */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r9v10 */
            /* JADX WARN: Type inference failed for: r9v2, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r9v3 */
            /* JADX WARN: Type inference failed for: r9v4 */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public void invoke(File tmpFile) {
                File fileUnAFileZip;
                ?? line;
                ?? r10;
                String str = "";
                j.g(tmpFile, "tmpFile");
                try {
                    if (tmpFile.length() == 0) {
                        IJSonCallBack iJSonCallBack = callback;
                        if (iJSonCallBack != null) {
                            iJSonCallBack.onError(-1, null);
                            return;
                        }
                        return;
                    }
                    try {
                        if (isZip) {
                            fileUnAFileZip = UnzipUtils.unAFileZip(tmpFile);
                            if (fileUnAFileZip != null) {
                                try {
                                    if (fileUnAFileZip.exists()) {
                                        Logger.d$default(this.getLogger(), "Create", "解压后的文件:" + fileUnAFileZip, null, null, 12, null);
                                        tmpFile = fileUnAFileZip;
                                    } else {
                                        Logger.d$default(this.getLogger(), "Create", "文件名:" + fileUnAFileZip.getName() + " 文件大小:" + fileUnAFileZip.length(), null, null, 12, null);
                                        ref$BooleanRef.element = false;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } else {
                                Logger.d$default(this.getLogger(), "Create", "文件名:" + fileUnAFileZip.getName() + " 文件大小:" + fileUnAFileZip.length(), null, null, 12, null);
                                ref$BooleanRef.element = false;
                            }
                        }
                        ConfigVersionInfo configVersionInfo = new ConfigVersionInfo(configCodes, 2, DirConfig.configVersion$default(this.dirConfig, configCodes, 0, 2, null), DirConfig.configMaxVersion$default(this.dirConfig, configCodes, 0, 2, null), this.dirConfig.productVersion());
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(tmpFile));
                        TangramConfigCtrl tangramConfigCtrl = this;
                        AbsJSonCallBack absJSonCallBack = callback;
                        Class<?> cls = clsName;
                        try {
                            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                            ref$ObjectRef.element = "";
                            while (true) {
                                line = bufferedReader.readLine();
                                if (line != 0) {
                                    ref$ObjectRef.element = line;
                                } else {
                                    r10 = 0;
                                }
                                if (r10 == 0) {
                                    break;
                                }
                                r10 = line;
                                str = str + ((String) ref$ObjectRef.element);
                            }
                            if (str != null) {
                                if (str.length() != 0) {
                                    if (absJSonCallBack != null) {
                                        absJSonCallBack.onOriginData(str, configVersionInfo);
                                    }
                                    Object objC = new com.google.gson.b().c(str, cls);
                                    if (absJSonCallBack != null) {
                                        absJSonCallBack.onConfigData((E) objC, configVersionInfo);
                                    }
                                    b.a(bufferedReader, null);
                                    if (tmpFile.exists() && ref$BooleanRef.element) {
                                        tmpFile.delete();
                                        return;
                                    }
                                    return;
                                }
                                r10 = line;
                            }
                            r10 = line;
                            Logger.e$default(tangramConfigCtrl.getLogger(), "Create", "getJSonConfig方法中未获取有效数据，请检查设置...", null, null, 12, null);
                            if (absJSonCallBack != null) {
                                absJSonCallBack.onOriginData(str, configVersionInfo);
                            }
                            b.a(bufferedReader, null);
                            if (tmpFile.exists() && ref$BooleanRef.element) {
                                tmpFile.delete();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                b.a(bufferedReader, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        fileUnAFileZip = tmpFile;
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    fileUnAFileZip = null;
                }
                try {
                    Logger.e$default(this.getLogger(), "CloudConfig", "CloudConfig 解析数据 " + th.getLocalizedMessage() + ' ' + th.getMessage() + th.getStackTrace(), null, null, 12, null);
                    IJSonCallBack iJSonCallBack2 = callback;
                    if (iJSonCallBack2 != null) {
                        iJSonCallBack2.onError(-1, th);
                    }
                } finally {
                    if (fileUnAFileZip != null && fileUnAFileZip.exists() && ref$BooleanRef.element) {
                        fileUnAFileZip.delete();
                    }
                }
            }
        }, new sf.b() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.innerGetData.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.n.f10928a;
            }

            public final void invoke(Throwable throwable) {
                j.g(throwable, "throwable");
                Logger.e$default(TangramConfigCtrl.this.getLogger(), "CloudConfig", "CloudConfig JSon 获取数据 " + throwable.getLocalizedMessage() + ' ' + throwable.getMessage() + throwable.getStackTrace(), null, null, 12, null);
                IJSonCallBack iJSonCallBack = callback;
                if (iJSonCallBack != null) {
                    iJSonCallBack.onError(-1, throwable);
                }
            }
        });
        if (isSub) {
            return;
        }
        disposableSubscribe.dispose();
    }

    public static /* synthetic */ void innerGetData$default(TangramConfigCtrl tangramConfigCtrl, String str, Class cls, AbsJSonCallBack absJSonCallBack, boolean z10, boolean z11, int i9, Object obj) {
        tangramConfigCtrl.innerGetData(str, cls, absJSonCallBack, (i9 & 8) != 0 ? false : z10, (i9 & 16) != 0 ? false : z11);
    }

    private final boolean isConfigNotExistMinInterval() {
        if (System.currentTimeMillis() - this.lastCheckUpdateTime > 15000) {
            print("over 15 seconds, if some configs not exist in local ,will checkupdate .", e.o(new StringBuilder("Update("), this.productId, ')'));
            return true;
        }
        error("you has already requested in last 15 seconds from CheckUpdate", e.o(new StringBuilder("Update("), this.productId, ')'));
        return false;
    }

    private final boolean isMinCheckUpdateInterval(boolean retryState) {
        if (System.currentTimeMillis() - this.lastCheckUpdateTime > 120000 || retryState) {
            return true;
        }
        error("you has already requested in last 120 seconds from CheckUpdate", e.o(new StringBuilder("Update("), this.productId, ')'));
        return false;
    }

    private final boolean isMinGatewayRequestInterval() {
        if (System.currentTimeMillis() - this.lastCheckUpdateTime > MIN_REQUEST_INTERVAL_GATEWAY) {
            return true;
        }
        error("you has already requested in last " + (MIN_REQUEST_INTERVAL_GATEWAY / 1000) + " seconds [Gateway version checker] form Gateway", e.o(new StringBuilder("Update("), this.productId, ')'));
        return false;
    }

    public static /* synthetic */ void mergeConfigs$default(TangramConfigCtrl tangramConfigCtrl, List list, boolean z10, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z10 = false;
        }
        tangramConfigCtrl.mergeConfigs(list, z10);
    }

    public static /* synthetic */ EntityProvider newEntityProvider$com_heytap_nearx_tangramconfig$default(TangramConfigCtrl tangramConfigCtrl, String str, int i9, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return tangramConfigCtrl.newEntityProvider$com_heytap_nearx_tangramconfig(str, i9, z10);
    }

    private final EntityAdapter<?, ?> nextEntityAdapter(EntityAdapter.Factory skipPast, Type returnType, Annotation[] annotations) {
        if (returnType == null) {
            throw new IllegalArgumentException("returnType == null");
        }
        if (annotations == null) {
            throw new IllegalArgumentException("annotations == null");
        }
        List<EntityAdapter.Factory> list = this.adapterFactories;
        j.g(list, "<this>");
        int iIndexOf = list.indexOf(skipPast) + 1;
        int size = this.adapterFactories.size();
        for (int i9 = iIndexOf; i9 < size; i9++) {
            EntityAdapter<?, ?> entityAdapter = this.adapterFactories.get(i9).get(returnType, annotations, this);
            if (entityAdapter != null) {
                return entityAdapter;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(returnType);
        sb2.append(".\n");
        if (skipPast != null) {
            sb2.append("  Skipped:");
            for (int i10 = 0; i10 < iIndexOf; i10++) {
                sb2.append("\n   * ");
                sb2.append(this.adapterFactories.get(i10).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.adapterFactories.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.adapterFactories.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    private final <In, Out> EntityConverter<In, Out> nextEntityConverter(EntityConverter.ConverterFactory skipPast, Type inType, Type outType) {
        List<EntityConverter.ConverterFactory> list = this.converterFactories;
        j.d(list);
        int iIndexOf = list.indexOf(skipPast) + 1;
        List<EntityConverter.ConverterFactory> list2 = this.converterFactories;
        j.d(list2);
        int size = list2.size();
        for (int i9 = iIndexOf; i9 < size; i9++) {
            EntityConverter<In, Out> entityConverterCreateConverter = this.converterFactories.get(i9).createConverter(this, inType, outType);
            if (entityConverterCreateConverter != null) {
                return entityConverterCreateConverter;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate converter from ");
        sb2.append(inType);
        sb2.append(" to ");
        sb2.append(outType);
        sb2.append(".\n");
        if (skipPast != null) {
            sb2.append("  Skipped:");
            for (int i10 = 0; i10 < iIndexOf; i10++) {
                sb2.append("\n   * ");
                sb2.append(this.converterFactories.get(i10).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.converterFactories.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.converterFactories.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    private final void print(Object obj, String str) {
        Logger.d$default(this.logger, String.valueOf(str), String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void print$default(TangramConfigCtrl tangramConfigCtrl, Object obj, String str, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = "CloudConfig";
        }
        tangramConfigCtrl.print(obj, str);
    }

    public static /* synthetic */ void registerConfigParser$default(TangramConfigCtrl tangramConfigCtrl, ConfigParser configParser, Class[] clsArr, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            configParser = null;
        }
        tangramConfigCtrl.registerConfigParser(configParser, clsArr);
    }

    public static /* synthetic */ void registerModuleParser$default(TangramConfigCtrl tangramConfigCtrl, ConfigParser configParser, Class[] clsArr, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            configParser = null;
        }
        tangramConfigCtrl.registerModuleParser(configParser, clsArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean syncKitConfigs$default(TangramConfigCtrl tangramConfigCtrl, List list, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = new CopyOnWriteArrayList();
        }
        return tangramConfigCtrl.syncKitConfigs(list);
    }

    public final void appendEntityAdapter(int index, EntityAdapter.Factory entityAdapterFactory) {
        j.g(entityAdapterFactory, "entityAdapterFactory");
        if (this.adapterFactories.contains(entityAdapterFactory)) {
            return;
        }
        if (index >= this.adapterFactories.size()) {
            this.adapterFactories.add(entityAdapterFactory);
        } else {
            this.adapterFactories.add(Math.max(0, index), entityAdapterFactory);
        }
    }

    public final TangramConfigCtrl appendHardcodeSource(IHardcodeSources iSource) {
        j.g(iSource, "iSource");
        this.localConfigs.add(iSource);
        return this;
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfig
    public boolean checkUpdate() {
        return checkUpdate$com_heytap_nearx_tangramconfig(false);
    }

    public final boolean checkUpdate$com_heytap_nearx_tangramconfig(boolean retryState) {
        updateProgress(1);
        if (((isNetworkAvailable() || this.kitHelper.canUseKitMode()) && isMinCheckUpdateInterval(retryState)) || this.disableInterval || (isConfigNotExistMinInterval() && this.dataSourceManager.configIsNotAllExist())) {
            return innerForceUpdate$default(this, retryState, null, 2, null);
        }
        updateProgress(100);
        return false;
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfig
    public Map<String, String> conditions() {
        return this.dataSourceManager.matchConditionsMap$com_heytap_nearx_tangramconfig();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfig
    public Pair<String, Integer> configCodeVersion(String configCode) {
        j.g(configCode, "configCode");
        return new Pair<>(this.productId + '_' + configCode, Integer.valueOf(DirConfig.configVersion$default(this.dirConfig, configCode, 0, 2, null)));
    }

    public final IConfigStateListener configStateListener() {
        return this.dataSourceManager.getStateListener$com_heytap_nearx_tangramconfig();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfig
    public <T> T create(Class<T> service) {
        j.g(service, "service");
        return (T) ProxyManager.newProxy$com_heytap_nearx_tangramconfig$default(this.proxyManager, service, null, 0, 6, null);
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfigCtrl
    public boolean debuggable() {
        return this.apiEnv.isDebug();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfig
    public synchronized void destroy() {
        NetStateChangeReceiver netStateChangeReceiver;
        try {
            Handler handler = this.mDelayHandler;
            if (handler != null) {
                if (handler != null) {
                    handler.removeMessages(1);
                }
                HandlerThread handlerThread = this.discreteDelayThread;
                if (handlerThread != null && handlerThread.isAlive()) {
                    HandlerThread handlerThread2 = this.discreteDelayThread;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                    }
                    this.discreteDelayThread = null;
                    this.mDelayHandler = null;
                }
            }
            this.configsCache.clear();
            this.proxyManager.clear();
            this.dataSourceManager.destroy$com_heytap_nearx_tangramconfig();
            if (this.networkChangeUpdateSwitch && (netStateChangeReceiver = this.mNetStateChangeReceiver) != null) {
                this.context.unregisterReceiver(netStateChangeReceiver);
                this.mNetStateChangeReceiver = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void disableIntervalTime(boolean disable) {
        this.disableInterval = disable;
    }

    public final EntityAdapter<?, ?> entityAdapter(Type returnType, Annotation[] annotations) {
        j.g(returnType, "returnType");
        j.g(annotations, "annotations");
        return nextEntityAdapter(null, returnType, annotations);
    }

    public final <In, Out> EntityConverter<In, Out> entityConverter(Type inType, Type outType) {
        j.g(inType, "inType");
        j.g(outType, "outType");
        return nextEntityConverter(null, inType, outType);
    }

    public final QueryBuilder from(String configCode) {
        j.g(configCode, "configCode");
        Logger.d$default(this.logger, "from", "from方法中配置项config_code : ".concat(configCode), null, null, 12, null);
        return QueryBuilder.INSTANCE.from$com_heytap_nearx_tangramconfig(this, configCode);
    }

    public final Env getApiEnv() {
        return this.apiEnv;
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfigCtrl
    public <T> T getComponent(Class<T> clazz) {
        j.g(clazz, "clazz");
        return (T) this.runtimeComponents.getService(clazz);
    }

    public final int getConfigsCodeType(String configCode) {
        j.g(configCode, "configCode");
        if (!this.configsCodeTypeCache.containsKey(configCode)) {
            return 0;
        }
        Integer num = this.configsCodeTypeCache.get(configCode);
        j.d(num);
        return num.intValue();
    }

    public final Context getContext() {
        return this.context;
    }

    public final <E> void getData(String configCodes, Class<?> clsName, AbsJSonCallBack<E> callback) {
        j.g(configCodes, "configCodes");
        j.g(clsName, "clsName");
        j.g(callback, "callback");
        innerGetData$default(this, configCodes, clsName, callback, false, true, 8, null);
    }

    public final <E> void getDataList(String configCodes, Class<E> clazz, AbsJSonCallBack<E> callback) {
        j.g(configCodes, "configCodes");
        j.g(clazz, "clazz");
        j.g(callback, "callback");
        innerDataList$default(this, configCodes, clazz, callback, false, true, 8, null);
    }

    /* JADX INFO: renamed from: getDataMgr, reason: from getter */
    public final DataSourceManager getDataSourceManager() {
        return this.dataSourceManager;
    }

    public final DataSourceManager getDataSourceManager() {
        return this.dataSourceManager;
    }

    public final String getDefaultIntervalParams() {
        return this.defaultIntervalParams;
    }

    /* JADX INFO: renamed from: getDiscreteTimeManager$com_heytap_nearx_tangramconfig, reason: from getter */
    public final DiscreteTimeManager getDiscreteTimeManager() {
        return this.discreteTimeManager;
    }

    public final boolean getEnableRandomTimeRequest() {
        return this.enableRandomTimeRequest;
    }

    public final ErrorHelper getErrorHelper() {
        return this.errorHelper;
    }

    public final List<String> getExtConfigs() {
        return n.y0(this.extConfigcodes);
    }

    public final void getFile(final String configCodes, final IFileCallBack callback) {
        j.g(configCodes, "configCodes");
        j.g(callback, "callback");
        if (o.h0(configCodes)) {
            Logger.e$default(this.logger, "Create", "getJSonConfig方法中配置项config_code参数没有设置，请检查设置...", null, null, 12, null);
        } else {
            ((IFileService) create(IFileService.class, configCodes, 2)).getFile().subscribe(new sf.b() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.getFile.1
                @Override // sf.b
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((File) obj);
                    return kotlin.n.f10928a;
                }

                public void invoke(File file) {
                    j.g(file, "file");
                    ErrorHelper errorHelper = TangramConfigCtrl.this.getErrorHelper();
                    IFileCallBack iFileCallBack = callback;
                    String str = configCodes;
                    if (iFileCallBack != null) {
                        ConfigResult configResultErrorCode = errorHelper.errorCode(str, file);
                        j.f(configResultErrorCode, "it.errorCode(configCodes, file)");
                        iFileCallBack.onFile(configResultErrorCode);
                    }
                }
            }, new sf.b() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.getFile.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // sf.b
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.n.f10928a;
                }

                public final void invoke(Throwable throwable) {
                    j.g(throwable, "throwable");
                    ErrorHelper errorHelper = TangramConfigCtrl.this.getErrorHelper();
                    IFileCallBack iFileCallBack = callback;
                    String str = configCodes;
                    if (iFileCallBack != null) {
                        ConfigResult configResultErrorCode = errorHelper.errorCode(str, null);
                        j.f(configResultErrorCode, "it.errorCode(configCodes, null)");
                        iFileCallBack.onFile(configResultErrorCode);
                    }
                }
            }).dispose();
        }
    }

    public final boolean getFireUntilFetched() {
        return this.fireUntilFetched;
    }

    public final IIdProvider getIdProvider() {
        return this.idProvider;
    }

    public final InnerConfigUpdateListener getInnerConfigUpdateListener() {
        return this.innerConfigUpdateListener;
    }

    public final KitHelper getKitHelper() {
        return this.kitHelper;
    }

    public final Logger getLogger() {
        return this.logger;
    }

    public final boolean getNetworkChangeUpdateSwitch() {
        return this.networkChangeUpdateSwitch;
    }

    public final String getOSVersion() {
        SystemProperty systemProperty = SystemProperty.INSTANCE;
        String str = systemProperty.get("ro.build.version.oplusrom");
        if (str == null || str.length() == 0) {
            str = systemProperty.get("ro.build.version.opporom");
        }
        return str == null ? "" : str;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Map<String, String> getStatisticMap() {
        return this.matchConditions.toMap();
    }

    public final Pair<String, Integer> innerConfigInfo(Class<?> service) {
        j.g(service, "service");
        return this.proxyManager.configInfo(service);
    }

    public final boolean innerForceUpdate(boolean retryState, List<String> keyList) {
        boolean z10;
        j.g(keyList, "keyList");
        try {
            List<String> list = this.extConfigcodes;
            List<String> listF0 = (list == null || list.isEmpty()) ? keyList : n.F0(keyList, n.y0(this.extConfigcodes));
            List<String> list2 = this.aggConfigcodes;
            if (list2 != null && !list2.isEmpty()) {
                listF0 = n.F0(listF0, n.y0(this.aggConfigcodes));
            }
            if (!listF0.isEmpty()) {
                Iterator<String> it = listF0.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String next = it.next();
                        if (!TextUtils.isEmpty(next) && this.dirConfig.configMaxVersion(next, Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                            Logger.d$default(this.logger, "CloudConfig", "说明存在未拉取过的配置,不需要离散", null, null, 12, null);
                            z10 = false;
                            break;
                        }
                    }
                }
                if (!retryState || this.disableInterval || this.kitHelper.canUseKitMode() || !z10) {
                    this.innerConfigUpdateListener.onCheckUpdateStatus(CheckUpdateStatus.StartImmediately);
                    return dataCheckUpdate(keyList);
                }
                if (!this.discreteTimeManager.enableRandomTimeRequest()) {
                    this.innerConfigUpdateListener.onCheckUpdateStatus(CheckUpdateStatus.StartImmediately);
                    return dataCheckUpdate(keyList);
                }
                if (this.discreteTimeManager.isAllowRequestWithLimit()) {
                    try {
                        synchronized (this.lock) {
                            try {
                                if (this.mDelayHandler == null) {
                                    if (this.discreteDelayThread == null) {
                                        this.discreteDelayThread = new HandlerThread(this.productId + "_dd_" + System.currentTimeMillis());
                                        Logger logger = this.logger;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("state : ");
                                        HandlerThread handlerThread = this.discreteDelayThread;
                                        j.d(handlerThread);
                                        sb2.append(handlerThread.getState());
                                        Logger.d$default(logger, "Delay", sb2.toString(), null, null, 12, null);
                                        HandlerThread handlerThread2 = this.discreteDelayThread;
                                        j.d(handlerThread2);
                                        handlerThread2.start();
                                    }
                                    Logger logger2 = this.logger;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("state : ");
                                    HandlerThread handlerThread3 = this.discreteDelayThread;
                                    j.d(handlerThread3);
                                    sb3.append(handlerThread3.getState());
                                    Logger.d$default(logger2, "Delay", sb3.toString(), null, null, 12, null);
                                    Logger logger3 = this.logger;
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("live : ");
                                    HandlerThread handlerThread4 = this.discreteDelayThread;
                                    j.d(handlerThread4);
                                    sb4.append(handlerThread4.isAlive());
                                    Logger.d$default(logger3, "Delay", sb4.toString(), null, null, 12, null);
                                    Logger logger4 = this.logger;
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append("looper : ");
                                    HandlerThread handlerThread5 = this.discreteDelayThread;
                                    j.d(handlerThread5);
                                    sb5.append(handlerThread5.getLooper());
                                    Logger.d$default(logger4, "Delay", sb5.toString(), null, null, 12, null);
                                    HandlerThread handlerThread6 = this.discreteDelayThread;
                                    j.d(handlerThread6);
                                    if (handlerThread6.isAlive()) {
                                        HandlerThread handlerThread7 = this.discreteDelayThread;
                                        j.d(handlerThread7);
                                        if (handlerThread7.getLooper() != null) {
                                            HandlerThread handlerThread8 = this.discreteDelayThread;
                                            j.d(handlerThread8);
                                            this.mDelayHandler = new Handler(handlerThread8.getLooper(), new DispatchCallBack(this));
                                        }
                                    }
                                    Logger.d$default(this.logger, "Delay", "创建离散线程不成功", null, null, 12, null);
                                    this.innerConfigUpdateListener.onCheckUpdateStatus(CheckUpdateStatus.StartImmediately);
                                    boolean zDataCheckUpdate = dataCheckUpdate(keyList);
                                    HandlerThread handlerThread9 = this.discreteDelayThread;
                                    if (handlerThread9 != null) {
                                        handlerThread9.quitSafely();
                                        this.discreteDelayThread = null;
                                    }
                                    if (this.mDelayHandler != null) {
                                        this.mDelayHandler = null;
                                    }
                                    return zDataCheckUpdate;
                                }
                                if (this.mDelayHandler == null) {
                                    Logger.d$default(this.logger, "Delay", "没有准备好离散，直接发送请求", null, null, 12, null);
                                    this.innerConfigUpdateListener.onCheckUpdateStatus(CheckUpdateStatus.StartImmediately);
                                    boolean zDataCheckUpdate2 = dataCheckUpdate(keyList);
                                    HandlerThread handlerThread10 = this.discreteDelayThread;
                                    if (handlerThread10 != null) {
                                        handlerThread10.quitSafely();
                                        this.discreteDelayThread = null;
                                    }
                                    return zDataCheckUpdate2;
                                }
                                Handler handler = this.mDelayHandler;
                                j.d(handler);
                                if (handler.hasMessages(1)) {
                                    Logger.d$default(this.logger, "Delay", "正在延迟期间，请稍后重试。", null, null, 12, null);
                                } else {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (this.isTaskRunning.compareAndSet(false, true) || jCurrentTimeMillis - this.lastCheckUpdateTime > 120000) {
                                        Handler handler2 = this.mDelayHandler;
                                        android.os.Message messageObtainMessage = handler2 != null ? handler2.obtainMessage() : null;
                                        if (messageObtainMessage != null) {
                                            messageObtainMessage.what = 1;
                                            messageObtainMessage.obj = keyList;
                                            long discreteTime = this.discreteTimeManager.getDiscreteTime();
                                            Handler handler3 = this.mDelayHandler;
                                            if (handler3 != null) {
                                                handler3.sendMessageDelayed(messageObtainMessage, discreteTime);
                                            }
                                        }
                                        this.innerConfigUpdateListener.onCheckUpdateStatus(CheckUpdateStatus.StartDiscretely);
                                        return true;
                                    }
                                    Logger.d$default(this.logger, "Delay", "当前有任务尚未完成，请稍后重试。", null, null, 12, null);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        Logger.e$default(this.logger, "Delay", "离散线程异常", th2, null, 8, null);
                    }
                }
                updateProgress(100);
                return false;
            }
        } catch (Throwable unused) {
        }
        z10 = true;
        if (retryState) {
        }
        this.innerConfigUpdateListener.onCheckUpdateStatus(CheckUpdateStatus.StartImmediately);
        return dataCheckUpdate(keyList);
    }

    /* JADX INFO: renamed from: isGatewayUpdate, reason: from getter */
    public final boolean getIsGatewayUpdate() {
        return this.isGatewayUpdate;
    }

    public final boolean isInitialized$com_heytap_nearx_tangramconfig() {
        return this.isInitialized.get();
    }

    public final boolean isModuleInitialized(Class<?> service) {
        j.g(service, "service");
        EntityProvider<?> entityProvider = this.configsCache.get(innerConfigInfo(service).getFirst());
        if (entityProvider != null) {
            return entityProvider.hasInit();
        }
        return false;
    }

    public final boolean isNetworkAvailable() {
        INetworkCallback iNetworkCallback = (INetworkCallback) getComponent(INetworkCallback.class);
        return iNetworkCallback != null && iNetworkCallback.isNetworkAvailable();
    }

    /* JADX INFO: renamed from: isTaskRunning$com_heytap_nearx_tangramconfig, reason: from getter */
    public final AtomicBoolean getIsTaskRunning() {
        return this.isTaskRunning;
    }

    public final void mergeConfigs(List<String> configs, boolean syncUpdate) {
        j.g(configs, "configs");
        List<String> list = configs;
        if (list.isEmpty()) {
            return;
        }
        print$default(this, "mergeConfigs list : " + configs, null, 1, null);
        if (!this.aggConfigcodes.containsAll(list)) {
            t.w0(this.aggConfigcodes, configs);
            this.dataSourceManager.mergeConfigList(this.aggConfigcodes);
        }
        if (syncUpdate) {
            innerForceUpdate$default(this, syncUpdate, null, 2, null);
        }
    }

    public final <T> EntityConverter<CoreEntity, T> newEntityConverter$com_heytap_nearx_tangramconfig(Type type, Annotation[] annotations) {
        j.g(type, "type");
        j.g(annotations, "annotations");
        return this.entityConverterFactory.entityConverter(type, annotations, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EntityProvider<? extends Object> newEntityProvider$com_heytap_nearx_tangramconfig(String moduleId, int type, boolean newEntity) {
        j.g(moduleId, "moduleId");
        if (!newEntity) {
            this.configsCache.containsKey(moduleId);
        }
        final ConfigTrace configTraceTrace = trace(moduleId);
        if (configTraceTrace.getConfigType() == 0) {
            configTraceTrace.setConfigType(type);
        }
        if (this.isInitialized.get() && configTraceTrace.needPreload()) {
            preloadIfConfigUnExists$com_heytap_nearx_tangramconfig(moduleId);
        }
        if (this.configsCodeTypeCache.containsKey(moduleId)) {
            Integer num = this.configsCodeTypeCache.get(moduleId);
            j.d(num);
            configTraceTrace.setConfigType(num.intValue());
        }
        Logger.d$default(this.logger, "CloudConfig", "configTrace.configType : " + configTraceTrace.getConfigType(), null, null, 12, null);
        Logger.d$default(this.logger, "CloudConfig", "configTrace.configTrace : " + configTraceTrace, null, null, 12, null);
        final EntityProvider entityProviderNewEntityProvider = this.providerFactory.newEntityProvider(this.context, configTraceTrace);
        configTraceTrace.registerObserver(new sf.b() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl$newEntityProvider$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return kotlin.n.f10928a;
            }

            public final void invoke(int i9) {
                if (ConfigTraceKt.isExist(configTraceTrace.getState()) || ConfigTraceKt.isSuccess(configTraceTrace.getState())) {
                    entityProviderNewEntityProvider.onConfigChanged(configTraceTrace.getConfigId(), configTraceTrace.getConfigVersion(), configTraceTrace.getConfigPath());
                }
            }
        });
        this.proxyManager.getFileService$com_heytap_nearx_tangramconfig().watch$com_heytap_nearx_tangramconfig(entityProviderNewEntityProvider);
        this.configsCache.put(moduleId, (EntityProvider<?>) entityProviderNewEntityProvider);
        return entityProviderNewEntityProvider;
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfig
    public synchronized void notifyConditionDimenChanged(int dimen) {
        this.dataSourceManager.changeConditions$com_heytap_nearx_tangramconfig(dimen);
        checkUpdate();
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfig
    public synchronized void notifyProductUpdated(int version) {
        try {
            print$default(this, "notify Update :productId " + this.productId + ", new version " + version, null, 1, null);
            if (!isNetworkAvailable() || !isMinGatewayRequestInterval()) {
                if (!this.kitHelper.canUseKitMode()) {
                    return;
                }
            }
            if (version > this.dirConfig.productVersion()) {
                if (this.kitHelper.canUseKitMode()) {
                    this.lastCheckUpdateTime = System.currentTimeMillis();
                    this.kitHelper.notifyProductUpdated(version, new DataCallback<String>() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.notifyProductUpdated.1
                        @Override // com.heytap.nearx.tangramconfig.kit.DataCallback
                        public void callback(String result) {
                            if (result == null || result.length() == 0) {
                                return;
                            }
                            TangramConfigCtrl.print$default(TangramConfigCtrl.this, e.D("notify Update 有新的数据 : ", result), null, 1, null);
                            TangramConfigCtrl.innerForceUpdate$default(TangramConfigCtrl.this, false, null, 2, null);
                        }
                    });
                } else {
                    innerForceUpdate$default(this, false, null, 2, null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfigCtrl
    public void onConfigItemChecked(int configType, String configId, int version) {
        j.g(configId, "configId");
        print("onConfigChecked: NetWork configType:" + configType + ", configId:" + configId + ", version:" + version, "ConfigState");
        if (configType == 1) {
            if (this.configsCache.get(configId) instanceof EntityDBProvider) {
                return;
            }
            newEntityProvider$com_heytap_nearx_tangramconfig(configId, 1, true);
            return;
        }
        if (configType == 2) {
            if (this.configsCache.get(configId) instanceof EntityFileProvider) {
                return;
            }
            newEntityProvider$com_heytap_nearx_tangramconfig(configId, 2, true);
        } else {
            if (configType == 3) {
                if (this.configsCache.get(configId) instanceof EntityPluginFileProvider) {
                    return;
                }
                newEntityProvider$com_heytap_nearx_tangramconfig(configId, 3, true);
                return;
            }
            print("NewWork excation configType：" + configType + ",configId:" + configId + ",version:" + version, "ConfigCheck");
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.ExceptionHandler
    public void onUnexpectedException(String msg, Throwable throwable) {
        j.g(msg, "msg");
        j.g(throwable, "throwable");
        ExceptionHandler exceptionHandler = (ExceptionHandler) getComponent(ExceptionHandler.class);
        if (exceptionHandler != null) {
            exceptionHandler.onUnexpectedException(msg, throwable);
        }
    }

    public final <H> ParameterHandler<H> parseParamsHandler$com_heytap_nearx_tangramconfig(Method method, int p6, Type type, Annotation[] annotations, Annotation annotation) {
        j.g(method, "method");
        j.g(type, "type");
        j.g(annotations, "annotations");
        j.g(annotation, "annotation");
        return this.proxyManager.parseParamsHandler(method, p6, type, annotations, annotation);
    }

    public final void preloadIfConfigUnExists$com_heytap_nearx_tangramconfig(String configId) {
        j.g(configId, "configId");
        if (this.isInitialized.get()) {
            this.dataSourceManager.preloadIfConfigUnExists$com_heytap_nearx_tangramconfig(this.context, configId, isNetworkAvailable() || this.kitHelper.canUseKitMode());
        }
    }

    public final Pair<String, String> productGatewayHeader() {
        return new Pair<>(CLOUD_CONFIG_VER, this.productId + ':' + this.dirConfig.productVersion());
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfig
    public Pair<String, Integer> productVersion() {
        return new Pair<>(this.productId, Integer.valueOf(this.dirConfig.productVersion()));
    }

    @Override // com.heytap.nearx.tangramconfig.api.StatHandler
    public void recordCustomEvent(Context context, String categoryId, String eventId, Map<String, String> map) {
        j.g(context, "context");
        j.g(categoryId, "categoryId");
        j.g(eventId, "eventId");
        j.g(map, "map");
        StatisticHandler statisticHandler = (StatisticHandler) getComponent(StatisticHandler.class);
        if (statisticHandler != null) {
            statisticHandler.recordCustomEvent(context, Const.APP_ID, categoryId, eventId, map);
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfigCtrl
    public <T> void regComponent(Class<T> clazz, T impl) {
        j.g(clazz, "clazz");
        this.runtimeComponents.registerService(clazz, impl);
    }

    public final String regionCode() {
        return this.matchConditions.getRegionCode();
    }

    public final void registerAnnotationParser(AnnotationParser annotationParser) {
        j.g(annotationParser, "annotationParser");
        this.proxyManager.registerAnnotationParser(annotationParser);
    }

    public final void registerConfigParser(ConfigParser configParser, Class<?>... clazz) {
        j.g(clazz, "clazz");
        if (configParser == null || configParser.equals(ConfigParser.INSTANCE.getDEFAULT())) {
            return;
        }
        this.proxyManager.registerConfigParser(configParser, this.apiEnv, this.logger, (Class[]) Arrays.copyOf(clazz, clazz.length));
    }

    public final void registerModuleParser(ConfigParser configParser, Class<?>... clazz) {
        j.g(clazz, "clazz");
        registerConfigParser(configParser, (Class[]) Arrays.copyOf(clazz, clazz.length));
    }

    public final void setEnableRandomTimeRequest(boolean z10) {
        this.enableRandomTimeRequest = z10;
    }

    public final void setGatewayUpdate(boolean z10) {
        this.isGatewayUpdate = z10;
    }

    public final void setTaskRunning$com_heytap_nearx_tangramconfig(AtomicBoolean atomicBoolean) {
        j.g(atomicBoolean, "<set-?>");
        this.isTaskRunning = atomicBoolean;
    }

    public final <E> void subcribeData(String configCodes, Class<?> clsName, AbsJSonCallBack<E> callback) {
        j.g(configCodes, "configCodes");
        j.g(clsName, "clsName");
        j.g(callback, "callback");
        innerGetData(configCodes, clsName, callback, true, true);
    }

    public final <E> void subscribeDataList(String configCodes, Class<E> clazz, AbsJSonCallBack<E> callback) {
        j.g(configCodes, "configCodes");
        j.g(clazz, "clazz");
        j.g(callback, "callback");
        innerDataList(configCodes, clazz, callback, true, true);
    }

    public final void subscribeFile(final String configCodes, final IFileCallBack callback) {
        j.g(configCodes, "configCodes");
        j.g(callback, "callback");
        if (o.h0(configCodes)) {
            Logger.e$default(this.logger, "Create", "getJSonConfig方法中配置项config_code参数没有设置，请检查设置...", null, null, 12, null);
        } else {
            ((IFileService) create(IFileService.class, configCodes, 2)).getFile().subscribe(new sf.b() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.subscribeFile.1
                @Override // sf.b
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((File) obj);
                    return kotlin.n.f10928a;
                }

                public void invoke(File file) {
                    j.g(file, "file");
                    ErrorHelper errorHelper = TangramConfigCtrl.this.getErrorHelper();
                    IFileCallBack iFileCallBack = callback;
                    String str = configCodes;
                    if (iFileCallBack != null) {
                        ConfigResult configResultErrorCode = errorHelper.errorCode(str, file);
                        j.f(configResultErrorCode, "it.errorCode(configCodes, file)");
                        iFileCallBack.onFile(configResultErrorCode);
                    }
                }
            }, new sf.b() { // from class: com.heytap.nearx.tangramconfig.TangramConfigCtrl.subscribeFile.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // sf.b
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.n.f10928a;
                }

                public final void invoke(Throwable throwable) {
                    j.g(throwable, "throwable");
                    ErrorHelper errorHelper = TangramConfigCtrl.this.getErrorHelper();
                    IFileCallBack iFileCallBack = callback;
                    String str = configCodes;
                    if (iFileCallBack != null) {
                        ConfigResult configResultErrorCode = errorHelper.errorCode(str, null);
                        j.f(configResultErrorCode, "it.errorCode(configCodes, null)");
                        iFileCallBack.onFile(configResultErrorCode);
                    }
                }
            });
        }
    }

    public final boolean syncKitConfigs(List<String> keyList) {
        j.g(keyList, "keyList");
        return DataSourceManager.syncKitConfigs$default(this.dataSourceManager, this.context, keyList, false, 4, null);
    }

    public final ConfigTrace trace(String configId) {
        j.g(configId, "configId");
        ConfigTrace configTraceTrace = this.dataSourceManager.getStateListener$com_heytap_nearx_tangramconfig().trace(configId);
        j.f(configTraceTrace, "dataSourceManager.stateListener.trace(configId)");
        return configTraceTrace;
    }

    public final void updateProgress(int progress) {
        InnerConfigUpdateListener innerConfigUpdateListener = this.innerConfigUpdateListener;
        if (innerConfigUpdateListener != null) {
            innerConfigUpdateListener.onConfigUpdateProgress(new CheckupdateInfo(progress), new ConfigVersionInfo("noneedupdate", -1, 0, 0, 0));
        }
    }

    public final void updateRegionCode(String countryCode) {
        j.g(countryCode, "countryCode");
        this.matchConditions.setRegionCode(countryCode);
    }

    private TangramConfigCtrl(Context context, Env env, Logger logger, int i9, EntityProvider.Factory<?> factory, EntityConverter.Factory factory2, List<EntityAdapter.Factory> list, List<IHardcodeSources> list2, List<Class<?>> list3, String str, String str2, MatchConditions matchConditions, MatchConditions matchConditions2, boolean z10, boolean z11, String str3, boolean z12, boolean z13, IIdProvider iIdProvider, String str4, List<String> list4) {
        this.context = context;
        this.apiEnv = env;
        this.logger = logger;
        this.providerFactory = factory;
        this.entityConverterFactory = factory2;
        this.adapterFactories = list;
        this.localConfigs = list2;
        this.defaultConfigs = list3;
        this.productId = str;
        this.matchConditions = matchConditions;
        this.matchConditiones = matchConditions2;
        this.fireUntilFetched = z10;
        this.networkChangeUpdateSwitch = z11;
        this.isGatewayUpdate = z12;
        this.enableRandomTimeRequest = z13;
        this.defaultIntervalParams = str4;
        this.converterFactories = o9.e.E(EntityConverterImpl.INSTANCE.getCoreEntityFactory());
        this.proxyManager = new ProxyManager(this);
        this.runtimeComponents = new NearXServiceManager();
        this.configsCache = new ConcurrentHashMap<>();
        this.configsCodeTypeCache = new ConcurrentHashMap<>();
        DirConfig dirConfig = new DirConfig(context, env, str, str2, this.matchConditions, logger, z11, str3, matchConditions2);
        this.dirConfig = dirConfig;
        this.dataSourceManager = DataSourceManager.INSTANCE.create$com_heytap_nearx_tangramconfig(this, str, i9, dirConfig, this.matchConditions, list4);
        this.isInitialized = new AtomicBoolean(false);
        this.lock = new Object();
        this.intervalParamsKey = e.l(str, "-intervalParameter");
        this.lastCheckUpdateTimeKey = e.l(str, "-lastCheckUpdateTime");
        this.idProvider = iIdProvider;
        this.discreteTimeManager = new DiscreteTimeManager(this);
        this.isTaskRunning = new AtomicBoolean(false);
        this.aggConfigcodes = new CopyOnWriteArrayList();
        this.extConfigcodes = new CopyOnWriteArrayList();
        this.kitHelper = new KitHelper(this, dirConfig);
        this.errorHelper = new ErrorHelper(this, dirConfig);
        this.innerConfigUpdateListener = new InnerConfigUpdateListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void error(String message) {
        Logger.w$default(this.logger, "CloudConfig", message, null, null, 12, null);
    }

    public final <T> T create(Class<T> service, String configId, int configType) {
        j.g(service, "service");
        j.g(configId, "configId");
        if (configId.length() > 0) {
            Logger.d$default(this.logger, "Create", "create方法中配置项config_code : ".concat(configId), null, null, 12, null);
            if (!this.extConfigcodes.contains(configId)) {
                this.extConfigcodes.add(configId);
            }
            this.proxyManager.registerConfigInfo(service, configId, configType);
        } else {
            Logger.e$default(this.logger, "Create", "create方法中配置项config_code 参数没有设置，请检查设置...", null, null, 12, null);
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.configsCodeTypeCache;
        if (concurrentHashMap != null && !concurrentHashMap.contains(configId)) {
            this.configsCodeTypeCache.put(configId, Integer.valueOf(configType));
        }
        return (T) this.proxyManager.newProxy$com_heytap_nearx_tangramconfig(service, configId, configType);
    }

    @Override // com.heytap.nearx.tangramconfig.api.ICloudConfig
    public FileServiceImpl fileService() {
        return this.proxyManager.getFileService$com_heytap_nearx_tangramconfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean dataCheckUpdate(List<String> keyList) {
        boolean zCheckUpdate$default = DataSourceManager.checkUpdate$default(this.dataSourceManager, this.context, keyList, false, 4, null);
        if (zCheckUpdate$default) {
            this.lastCheckUpdateTime = System.currentTimeMillis();
        }
        return zCheckUpdate$default;
    }

    public /* synthetic */ TangramConfigCtrl(Context context, Env env, Logger logger, int i9, EntityProvider.Factory factory, EntityConverter.Factory factory2, List list, List list2, List list3, String str, String str2, MatchConditions matchConditions, MatchConditions matchConditions2, boolean z10, boolean z11, String str3, boolean z12, boolean z13, IIdProvider iIdProvider, String str4, List list4, int i10, f fVar) {
        this(context, env, logger, i9, factory, factory2, list, list2, list3, str, str2, matchConditions, matchConditions2, (i10 & Segment.SIZE) != 0 ? false : z10, (i10 & 16384) != 0 ? false : z11, str3, (65536 & i10) != 0 ? false : z12, (i10 & 131072) != 0 ? false : z13, iIdProvider, str4, list4);
    }
}
