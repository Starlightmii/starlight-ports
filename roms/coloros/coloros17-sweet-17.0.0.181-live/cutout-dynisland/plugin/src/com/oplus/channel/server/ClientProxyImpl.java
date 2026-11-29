package com.oplus.channel.server;

import com.oplus.channel.server.ClientProxyImpl;
import com.oplus.channel.server.data.Command;
import com.oplus.channel.server.data.CommandDataManager;
import com.oplus.channel.server.statistics.PullDataManager;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.channel.server.utils.WorkHandler;
import com.oplus.systemui.livealert.classic.origin.d;
import com.oplus.systemui.plugins.r8.B6;
import com.oplus.systemui.plugins.r8.C6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class ClientProxyImpl implements ClientProxy {
    public static final Companion Companion = new Companion(null);
    private static final int MAX_LENGTH_BUSINESS_NAME = 40;
    private static final long TIMEOUT_OPERATION = 2;
    private final String businessName;
    private final ClientConfig clientConfig;
    private final IClientPuller clientPuller;
    private final LinkedBlockingQueue<String> commandBlockingQueue;
    private final ICommandHandler commandHandler;
    private final List<Command> commandList;
    private final Condition condition;
    private final ReentrantLock lock;
    private final ConcurrentHashMap<String, Function1<byte[], Unit>> observeMap;
    private final ConcurrentHashMap<String, Function1<byte[], Unit>> requestOnceCallbackMap;
    private final ConcurrentHashMap<Function1<byte[], Unit>, String> researchObserveMap;
    private String tag;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ClientProxyImpl(String businessName, IClientPuller clientPuller, ClientConfig clientConfig, ICommandHandler iCommandHandler) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(clientPuller, "clientPuller");
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.businessName = businessName;
        this.clientPuller = clientPuller;
        this.clientConfig = clientConfig;
        this.commandHandler = iCommandHandler;
        this.tag = "";
        this.commandList = new ArrayList();
        this.observeMap = new ConcurrentHashMap<>();
        this.researchObserveMap = new ConcurrentHashMap<>();
        this.requestOnceCallbackMap = new ConcurrentHashMap<>();
        this.tag = "ClientProxyImpl(" + (businessName.length() > 40 ? StringsKt___StringsKt.takeLast(businessName, 40) : businessName) + ')';
        this.commandBlockingQueue = new LinkedBlockingQueue<>(100);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
    }

    private final void cacheCommandData() {
        List<Command> listPullCommand = pullCommand(false);
        if (listPullCommand.isEmpty()) {
            LogUtil.w(this.tag, "cacheCommandData, commands is empty");
        } else {
            CommandDataManager.INSTANCE.cacheCommandData(this.clientPuller.getClientName(), listPullCommand);
        }
    }

    private static /* synthetic */ void getCommandBlockingQueue$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: pullCommand$lambda-9, reason: not valid java name */
    public static final boolean m0pullCommand$lambda9(Command it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it.getMethodType() == 2 || it.getMethodType() == 3) ? false : true;
    }

    private final void pushCommand(Command command) {
        Object next;
        this.lock.lock();
        while (!this.commandBlockingQueue.isEmpty()) {
            try {
                LogUtil.i(this.tag, "pushCommand: await, commandBlockingQueue.size=" + this.commandBlockingQueue.size() + ", cmd=" + command + ", this=" + hashCode());
                boolean zAwait = this.condition.await(TIMEOUT_OPERATION, TimeUnit.SECONDS);
                this.commandBlockingQueue.clear();
                if (!zAwait) {
                    break;
                }
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        if (command.getMethodType() == 2 || command.getMethodType() == 3) {
            Iterator<T> it = this.commandList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Command) next).getCallbackId(), command.getCallbackId()));
            if (((Command) next) == null) {
                this.commandList.add(command);
            }
        } else {
            this.commandList.add(command);
        }
        this.lock.unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: replaceObserve$lambda-6, reason: not valid java name */
    public static final boolean m1replaceObserve$lambda6(String observeResStr, Command it) {
        Intrinsics.checkNotNullParameter(observeResStr, "$observeResStr");
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getCallbackId(), observeResStr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: requestOnce$lambda-1, reason: not valid java name */
    public static final void m2requestOnce$lambda1(ClientProxyImpl this$0, Object obj, Ref.ObjectRef seqId) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(seqId, "$seqId");
        LogUtil.i(this$0.tag, "requestOnce, businessTag=" + obj + ", timeout! delete " + ((String) seqId.element));
        this$0.requestOnceCallbackMap.remove(seqId.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: runCallback$lambda-12$lambda-11, reason: not valid java name */
    public static final void m3runCallback$lambda12$lambda11(Function1 it, byte[] data) {
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(data, "$data");
        it.invoke(data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: runCallback$lambda-14$lambda-13, reason: not valid java name */
    public static final void m4runCallback$lambda14$lambda13(Function1 it, byte[] data) {
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(data, "$data");
        it.invoke(data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: stopObserve$lambda-4, reason: not valid java name */
    public static final boolean m5stopObserve$lambda4(String str, Command it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getCallbackId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unObserve$lambda-3, reason: not valid java name */
    public static final boolean m6unObserve$lambda3(String str, Command it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getCallbackId(), str)) {
            return it.getMethodType() == 2 || it.getMethodType() == 3;
        }
        return false;
    }

    @Override // com.oplus.channel.server.ClientProxy
    public void destroy(boolean z) {
        LogUtil.i(this.tag, "destroy, shouldForceFetch=" + z + ", this=" + hashCode());
        this.lock.lock();
        try {
            this.commandList.clear();
            this.observeMap.clear();
            this.researchObserveMap.clear();
            this.lock.unlock();
            cacheCommandData();
            this.clientPuller.pullClient(z, "");
            this.clientPuller.destroy();
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.channel.server.ClientProxy
    public List<Command> getCommandList() {
        return this.commandList;
    }

    @Override // com.oplus.channel.server.ClientProxy
    public void observe(String observeResStr, byte[] bArr, Function1<? super byte[], Unit> callback, boolean z, Object obj) {
        Object next;
        Intrinsics.checkNotNullParameter(observeResStr, "observeResStr");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.lock.lock();
        try {
            LogUtil.i(this.tag, "observe, businessTag=" + obj + ", observeResStr=" + observeResStr + ", this=" + hashCode());
            Iterator<T> it = this.commandList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Command) next).getCallbackId(), observeResStr));
            if (((Command) next) == null) {
                pushCommand(new Command(2, observeResStr, bArr, obj));
            }
            this.observeMap.put(observeResStr, callback);
            this.researchObserveMap.put(callback, observeResStr);
            this.lock.unlock();
            cacheCommandData();
            this.clientPuller.pullClient(z, obj);
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.channel.server.ClientProxy
    public List<Command> pullCommand(boolean z) {
        this.lock.lock();
        try {
            List<Command> list = this.commandList;
            ArrayList arrayList = new ArrayList(I6.W(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((Command) it.next());
            }
            ArrayList arrayListS0 = L6.s0(arrayList);
            this.commandList.removeIf(new B6(0));
            this.commandBlockingQueue.clear();
            this.condition.signalAll();
            if (z) {
                LogUtil.d(this.tag, "pullCommand: result=" + arrayListS0 + ", commandBlockingQueue.size=" + this.commandBlockingQueue.size() + ", this=" + hashCode());
            }
            this.lock.unlock();
            ICommandHandler iCommandHandler = this.commandHandler;
            if (iCommandHandler == null) {
                return arrayListS0;
            }
            iCommandHandler.handlePullCommand(arrayListS0);
            return arrayListS0;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.channel.server.ClientProxy
    public void replaceObserve(String observeResStr, byte[] bArr, Function1<? super byte[], Unit> callback, boolean z, Object obj) {
        Object next;
        Intrinsics.checkNotNullParameter(observeResStr, "observeResStr");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.lock.lock();
        try {
            Iterator<T> it = this.commandList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Command) next).getCallbackId(), observeResStr));
            if (((Command) next) != null) {
                this.commandList.removeIf(new C6(observeResStr, 2));
                Function1<byte[], Unit> function1Remove = this.observeMap.remove(observeResStr);
                if (function1Remove != null) {
                    this.researchObserveMap.remove(function1Remove);
                }
                LogUtil.i(this.tag, "replaceObserve, businessTag=" + obj + ", observeResStr: " + observeResStr + "observeMap=" + this.observeMap.keySet() + ", commandList = " + this.commandList);
            }
            pushCommand(new Command(3, observeResStr, bArr, obj));
            this.observeMap.put(observeResStr, callback);
            this.researchObserveMap.put(callback, observeResStr);
            this.lock.unlock();
            cacheCommandData();
            this.clientPuller.pullClient(z, obj);
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.channel.server.ClientProxy
    public void request(byte[] requestData, boolean z, Object obj) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        request(requestData, z, obj, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.oplus.channel.server.ClientProxy
    public void requestOnce(String requestSeqId, byte[] requestData, Function1<? super byte[], Unit> callback, long j, boolean z, Object obj) {
        Intrinsics.checkNotNullParameter(requestSeqId, "requestSeqId");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.lock.lock();
        try {
            LogUtil.i(this.tag, "requestOnce, businessTag=" + obj + ", shouldForceFetch=" + z + ", this=" + hashCode());
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = requestSeqId;
            if (Intrinsics.areEqual(requestSeqId, "default")) {
                objectRef.element = Intrinsics.stringPlus("SEQ_ID_", Integer.valueOf(ServerChannel.INSTANCE.getSeqInt().getAndIncrement()));
            }
            pushCommand(new Command(1, (String) objectRef.element, requestData, obj));
            this.requestOnceCallbackMap.put((String) objectRef.element, (Function1<byte[], Unit>) callback);
            if (j > 0) {
                WorkHandler.Companion.getInstance().postDelayed(new d(this, obj, objectRef, 6), j);
            }
            this.lock.unlock();
            cacheCommandData();
            this.clientPuller.pullClient(z, obj);
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.channel.server.ClientProxy
    public void runCallback(String callbackId, final byte[] data) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.lock.lock();
        try {
            final Function1<byte[], Unit> function1 = this.observeMap.get(callbackId);
            boolean z = function1 == null;
            LogUtil.i(this.tag, "runCallback, callbackId=[" + callbackId + "], isOnceCallback=[" + z + "], this=" + hashCode());
            if (!this.clientConfig.isHost()) {
                PullDataManager.INSTANCE.receiveUIDataState(callbackId);
            }
            if (z) {
                final Function1<byte[], Unit> function1Remove = this.requestOnceCallbackMap.remove(callbackId);
                LogUtil.d(this.tag, "runCallback, onceFunction=[" + function1Remove + ']');
                if (function1Remove != null) {
                    final int i = 1;
                    WorkHandler.Companion.getInstance().post(new Runnable() { // from class: com.oplus.systemui.plugins.r8.D6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    ClientProxyImpl.m3runCallback$lambda12$lambda11(function1Remove, data);
                                    break;
                                default:
                                    ClientProxyImpl.m4runCallback$lambda14$lambda13(function1Remove, data);
                                    break;
                            }
                        }
                    });
                }
            } else {
                if (function1 == null) {
                    function1 = null;
                } else {
                    final int i2 = 0;
                    WorkHandler.Companion.getInstance().post(new Runnable() { // from class: com.oplus.systemui.plugins.r8.D6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    ClientProxyImpl.m3runCallback$lambda12$lambda11(function1, data);
                                    break;
                                default:
                                    ClientProxyImpl.m4runCallback$lambda14$lambda13(function1, data);
                                    break;
                            }
                        }
                    });
                }
                if (function1 == null) {
                    LogUtil.i(this.tag, "runCallback, " + callbackId + " callback is null.");
                }
            }
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.oplus.channel.server.ClientProxy
    public void stopObserve(Function1<? super byte[], Unit> callback, boolean z, Object obj) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.lock.lock();
        try {
            String strRemove = this.researchObserveMap.remove(callback);
            if (strRemove == null) {
                LogUtil.w(this.tag, "stopObserve, businessTag=" + obj + ", error in remove observe, already unObserve this callback?");
                this.lock.unlock();
                return;
            }
            this.observeMap.remove(strRemove);
            this.commandList.removeIf(new C6(strRemove, 1));
            pushCommand(new Command(4, strRemove, null, obj, 4, null));
            LogUtil.i(this.tag, "stopObserve, businessTag=" + obj + ", observeStr=" + ((Object) strRemove) + ", observeMap=" + this.observeMap.keySet() + ", commandList = " + this.commandList);
            this.lock.unlock();
            cacheCommandData();
            this.clientPuller.pullClient(z, obj);
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.channel.server.ClientProxy
    public void unObserve(Function1<? super byte[], Unit> callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.lock.lock();
        try {
            String strRemove = this.researchObserveMap.remove(callback);
            if (strRemove == null) {
                LogUtil.w(this.tag, "unObserve, error in remove observe, already unObserve this callback?");
            } else {
                this.observeMap.remove(strRemove);
                this.commandList.removeIf(new C6(strRemove, 0));
                LogUtil.i(this.tag, "unObserve: observeStr=" + ((Object) strRemove) + ", observeMap=" + this.observeMap.keySet() + ", commandList=" + this.commandList + ", this=" + hashCode());
                if (z) {
                    this.commandBlockingQueue.offer(strRemove, TIMEOUT_OPERATION, TimeUnit.SECONDS);
                }
                cacheCommandData();
                CommandDataManager.INSTANCE.removeObserveCachedCommandData(this.clientPuller.getClientName(), strRemove);
                this.clientPuller.pullClient(z, strRemove);
            }
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.oplus.channel.server.ClientProxy
    public void request(byte[] requestData, boolean z, Object obj, boolean z2) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        this.lock.lock();
        try {
            LogUtil.i(this.tag, "request, businessTag=" + obj + ", shouldForceFetch=" + z + ", shouldNotify=" + z2 + ", this=" + hashCode());
            Command command = new Command(0, "", requestData, obj);
            ICommandHandler iCommandHandler = this.commandHandler;
            if (iCommandHandler == null || iCommandHandler.shouldFilterRequest(this.commandList, command)) {
                pushCommand(command);
                ICommandHandler iCommandHandler2 = this.commandHandler;
                if (iCommandHandler2 != null) {
                    iCommandHandler2.handleAddCommand(this.commandList, command);
                }
            }
            this.lock.unlock();
            if (obj != null) {
                PullDataManager.INSTANCE.bindWidgetCodeAndClientPuller(requestData, this.clientPuller.toString());
            }
            cacheCommandData();
            if (z || z2) {
                this.clientPuller.pullClient(z, obj);
            }
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public /* synthetic */ ClientProxyImpl(String str, IClientPuller iClientPuller, ClientConfig clientConfig, ICommandHandler iCommandHandler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, iClientPuller, clientConfig, (i & 8) != 0 ? null : iCommandHandler);
    }
}
