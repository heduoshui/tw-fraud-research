package com.wave.zero.flow.keepalive;

import android.app.admin.DeviceAdminService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/wave/zero/flow/keepalive/AdminKeepAliveDaemon;", "Landroid/app/admin/DeviceAdminService;", "<init>", "()V", BuildConfig.FLAVOR, "abwuff", "acgpossk", "onCreate", "onDestroy", "Landroid/os/Handler;", "ffxhxfettt", "Landroid/os/Handler;", "mainHandler", "Landroid/content/BroadcastReceiver;", "fgxivodr", "Landroid/content/BroadcastReceiver;", "screenReceiver", "fpekqu", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdminKeepAliveDaemon extends DeviceAdminService {
    private static final String fpistwzdj = "AdminKeepAlive";

    /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
    private BroadcastReceiver screenReceiver;

    private final void abwuff() {
        this.screenReceiver = new AdminKeepAliveDaemon$registerScreenOnReceiver$1(this);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_ON");
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(this.screenReceiver, intentFilter, 4);
        } else {
            registerReceiver(this.screenReceiver, intentFilter);
        }
    }

    private final void acgpossk() {
        try {
            BroadcastReceiver broadcastReceiver = this.screenReceiver;
            if (broadcastReceiver != null) {
                unregisterReceiver(broadcastReceiver);
            }
            this.screenReceiver = null;
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        abwuff();
        aatfw aatfwVar = aatfw.aatfw;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        aatfwVar.acgpossk(applicationContext);
    }

    @Override // android.app.Service
    public void onDestroy() {
        acgpossk();
        this.mainHandler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
