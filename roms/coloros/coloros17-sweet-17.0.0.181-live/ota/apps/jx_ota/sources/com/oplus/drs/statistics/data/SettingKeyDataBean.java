package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.drs.statistics.agent.StaticPeriodDataRecord;
import java.util.List;
import jb.a;

/* JADX INFO: loaded from: classes.dex */
public class SettingKeyDataBean extends CommonBean {
    private final int mEventType;

    public SettingKeyDataBean(Context context, String str, String str2, String str3) {
        super(context, str, str2);
        int i9 = a.a(context) ? DataTypeConstants.SETTING_KEY : DataTypeConstants.COMMON;
        this.mEventType = i9;
        addTrackInfo(DcsCompatEventConverter.KEY_DATA_TYPE, i9);
        setLogMap(str3);
    }

    @Override // com.oplus.drs.statistics.data.CommonBean, com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return this.mEventType;
    }

    public void setLogMap(List<SettingKeyBean> list) {
        super.setLogMap(StaticPeriodDataRecord.list2JsonObject(list).toString());
    }

    @Override // com.oplus.drs.statistics.data.CommonBean
    public String toString() {
        return " type is :" + getEventType() + ", tag is :" + getLogTag() + ", eventID is :" + getEventID() + ", map is :" + getLogMap();
    }

    public SettingKeyDataBean(Context context) {
        super(context);
        int i9 = a.a(context) ? DataTypeConstants.SETTING_KEY : DataTypeConstants.COMMON;
        this.mEventType = i9;
        addTrackInfo(DcsCompatEventConverter.KEY_DATA_TYPE, i9);
    }
}
