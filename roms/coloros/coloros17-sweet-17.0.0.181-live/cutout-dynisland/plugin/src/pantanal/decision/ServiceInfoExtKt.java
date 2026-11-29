package pantanal.decision;

import com.oplus.systemui.plugins.r8.Vh;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.SizeKt;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceInfoExtKt {
    public static final String getCardSizeListDesc(com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo) {
        Intrinsics.checkNotNullParameter(serviceInfo, "<this>");
        StringBuilder sb = new StringBuilder(serviceInfo.getServiceId());
        sb.append('[');
        Iterator<T> it = serviceInfo.getSupportCardSizes().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            sb.append(iIntValue + "-" + SizeKt.toSizeString(iIntValue) + ",");
        }
        sb.append(']');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return Vh.e(string);
    }

    public static final String infoMsg(com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo) {
        Intrinsics.checkNotNullParameter(serviceInfo, "<this>");
        StringBuilder sb = new StringBuilder("serviceId=");
        sb.append(serviceInfo.getServiceId());
        sb.append(",serviceType=");
        sb.append(serviceInfo.getServiceType());
        sb.append(",supportCardSizes=");
        sb.append(serviceInfo.getSupportCardSizes());
        sb.append(",score=");
        sb.append(serviceInfo.getScore());
        sb.append(",supportEntrance=");
        sb.append(serviceInfo.getSupportEntrance());
        sb.append(",timeStamp=");
        sb.append(serviceInfo.getTimeStamp());
        sb.append(",versionCode=");
        sb.append(serviceInfo.getVersionCode());
        sb.append(",subdomain=");
        sb.append(serviceInfo.getSubdomain());
        sb.append(",isParamsSendToSeedling=");
        sb.append(serviceInfo.isParamsSendToSeedling());
        sb.append(",cannotReduceRecommend=");
        sb.append(serviceInfo.getCannotReduceRecommend());
        sb.append(",forceRebuild=");
        sb.append(serviceInfo.getForceRebuild());
        sb.append(",serviceCategory=");
        sb.append(serviceInfo.getServiceCategory());
        sb.append(",channelType=");
        sb.append(serviceInfo.getChannelType());
        sb.append(",needToWaitCardData = ");
        sb.append(serviceInfo.getNeedToWaitCardData());
        sb.append(",sizeToCardType = ");
        sb.append(serviceInfo.getSizeToCardType());
        sb.append(",intentCategory=");
        sb.append(serviceInfo.getIntentCategory());
        sb.append(",isGuaranteedCard=");
        sb.append(serviceInfo.isGuaranteedCard());
        sb.append(",seedlingType=");
        sb.append(serviceInfo.getSeedlingType());
        sb.append(",useTemplate=");
        sb.append(serviceInfo.getUseTemplate());
        sb.append(",hostPackage=");
        sb.append(serviceInfo.getHostPackage());
        sb.append(",seedlingCardOptions=");
        sb.append(serviceInfo.getSeedlingCardOptions());
        sb.append(",instanceId=");
        sb.append(serviceInfo.getInstanceId());
        sb.append(",intentId=");
        sb.append(serviceInfo.getIntentId());
        sb.append(",policy=");
        sb.append(serviceInfo.getPolicy());
        sb.append(",initDataSize=");
        String initData = serviceInfo.getInitData();
        sb.append(initData != null ? Integer.valueOf(initData.length()) : null);
        sb.append(",serviceInstanceId=");
        sb.append(serviceInfo.getServiceInstanceId());
        sb.append(",needToWaitCardData=");
        sb.append(serviceInfo.getNeedToWaitCardData());
        sb.append(",");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
