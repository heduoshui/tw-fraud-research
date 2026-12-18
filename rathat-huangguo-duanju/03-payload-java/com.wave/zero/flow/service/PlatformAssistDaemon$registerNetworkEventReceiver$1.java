package com.wave.zero.flow.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import org.conscrypt.BuildConfig;
import z.Hb;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/wave/zero/flow/service/PlatformAssistDaemon$registerNetworkEventReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", BuildConfig.FLAVOR, "ctx", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlatformAssistDaemon$registerNetworkEventReceiver$1 extends BroadcastReceiver {
    final /* synthetic */ PlatformAssistDaemon aatfw;

    public PlatformAssistDaemon$registerNetworkEventReceiver$1(PlatformAssistDaemon platformAssistDaemon) {
        this.aatfw = platformAssistDaemon;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context ctx, Intent intent) {
        String action;
        if (intent != null) {
            try {
                action = intent.getAction();
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("网络事件处理异常: ", e.getMessage(), Hb.aatfw, "主服务");
                return;
            }
        } else {
            action = null;
        }
        if (action != null) {
            switch (action.hashCode()) {
                case -1886648615:
                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        this.aatfw.jkeox("power_disconnected");
                    }
                    break;
                case -1513032534:
                    if (action.equals("android.intent.action.TIME_TICK")) {
                        this.aatfw.jkeox("time_tick");
                    }
                    break;
                case -1172645946:
                    if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                        this.aatfw.jkeox("connectivity_change");
                    }
                    break;
                case 1019184907:
                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                        this.aatfw.jkeox("power_connected");
                    }
                    break;
                default:
                    break;
            }
        }
    }
}
