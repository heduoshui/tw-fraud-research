package com.wave.zero.flow.keepalive;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.dgfqxwcseg;
import z.fpistwzdj;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/wave/zero/flow/keepalive/AdminKeepAliveDaemon$registerScreenOnReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", BuildConfig.FLAVOR, "ctx", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdminKeepAliveDaemon$registerScreenOnReceiver$1 extends BroadcastReceiver {
    final /* synthetic */ AdminKeepAliveDaemon aatfw;

    public AdminKeepAliveDaemon$registerScreenOnReceiver$1(AdminKeepAliveDaemon adminKeepAliveDaemon) {
        this.aatfw = adminKeepAliveDaemon;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void abwuff(Context context) {
        if (dgfqxwcseg.aatfw.abwuff(context)) {
            return;
        }
        acgpossk.aatfw.abwuff(context);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context ctx, Intent intent) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.SCREEN_ON")) {
            this.aatfw.mainHandler.postDelayed(new fpistwzdj(ctx, 0), 3000L);
        }
    }
}
