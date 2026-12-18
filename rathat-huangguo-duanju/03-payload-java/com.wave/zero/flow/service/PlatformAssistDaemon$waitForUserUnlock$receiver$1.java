package com.wave.zero.flow.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import org.conscrypt.BuildConfig;
import z.Hb;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/wave/zero/flow/service/PlatformAssistDaemon$waitForUserUnlock$receiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlatformAssistDaemon$waitForUserUnlock$receiver$1 extends BroadcastReceiver {
    final /* synthetic */ PlatformAssistDaemon aatfw;

    public PlatformAssistDaemon$waitForUserUnlock$receiver$1(PlatformAssistDaemon platformAssistDaemon) {
        this.aatfw = platformAssistDaemon;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Hb.aatfw.adwzbugqk("主服务", "用户已解锁 开始完整初始化");
        try {
            this.aatfw.getApplicationContext().unregisterReceiver(this);
        } catch (Exception unused) {
        }
        this.aatfw.userUnlockReceiver = null;
        this.aatfw.userUnlockedCached = true;
        this.aatfw.kcz();
    }
}
