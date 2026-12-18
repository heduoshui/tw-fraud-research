package com.wave.zero.flow.features.dxs;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.Network;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.app.NotificationCompat;
import com.nmmedit.protect.NativeUtil;
import com.wave.zero.flow.features.dxs.DxsSetupFlow;
import java.io.File;
import java.net.HttpURLConnection;
import java.security.KeyPair;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.AbstractC0475jj;
import z.AbstractC0506ke;
import z.Nj;
import z.rdhgeljl;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 §\u00022\u00020\u0001:\nò\u0001ü\u0001ù\u0001ô\u0001ö\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0012J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J)\u0010*\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\"2\b\b\u0002\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J-\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\"2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0012J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u0012J\u0019\u00109\u001a\u0004\u0018\u0001082\u0006\u00107\u001a\u00020\"H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010\u0012J\u000f\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\b<\u0010\u0012J\u000f\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010\u0012J\u0011\u0010>\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u0004\u0018\u0001082\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0004\bA\u0010:J\u000f\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u0010\u0012J\u000f\u0010C\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010\u0012J\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020\"0DH\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u0004\u0018\u0001082\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\"0DH\u0002¢\u0006\u0004\bH\u0010IJ'\u0010K\u001a\u0004\u0018\u0001082\u0006\u0010J\u001a\u0002082\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\"0DH\u0002¢\u0006\u0004\bK\u0010LJ\u0013\u0010M\u001a\u00020\"*\u00020\"H\u0002¢\u0006\u0004\bM\u0010NJ\u001b\u0010P\u001a\u00020\u0006*\u00020\"2\u0006\u0010O\u001a\u00020\"H\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010S\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\bS\u0010TJ\u0019\u0010U\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\bU\u0010TJ\u0019\u0010V\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\bV\u0010TJ\u0017\u0010W\u001a\u00020\u00062\u0006\u0010J\u001a\u000208H\u0002¢\u0006\u0004\bW\u0010TJ\u0019\u0010X\u001a\u0004\u0018\u0001082\u0006\u0010J\u001a\u000208H\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0006H\u0002¢\u0006\u0004\bZ\u0010\u0012J\u001f\u0010^\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020[H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u000e2\u0006\u0010`\u001a\u000208H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0006H\u0002¢\u0006\u0004\bc\u0010\u0012J\u000f\u0010d\u001a\u00020\u000eH\u0002¢\u0006\u0004\bd\u0010\u0010J\u000f\u0010e\u001a\u00020\u0006H\u0002¢\u0006\u0004\be\u0010\u0012J\u000f\u0010f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bf\u0010\u0012J\u000f\u0010g\u001a\u00020\u0006H\u0002¢\u0006\u0004\bg\u0010\u0012J\u000f\u0010h\u001a\u00020\u0006H\u0002¢\u0006\u0004\bh\u0010\u0012J\u000f\u0010i\u001a\u00020\u000eH\u0002¢\u0006\u0004\bi\u0010\u0010J\u000f\u0010j\u001a\u00020\u0006H\u0002¢\u0006\u0004\bj\u0010\u0012J\u000f\u0010k\u001a\u00020\u000eH\u0002¢\u0006\u0004\bk\u0010\u0010J\u000f\u0010l\u001a\u00020\u000eH\u0002¢\u0006\u0004\bl\u0010\u0010J+\u0010p\u001a\u0004\u0018\u0001082\b\b\u0002\u0010n\u001a\u00020m2\u000e\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080/H\u0002¢\u0006\u0004\bp\u0010qJ+\u0010r\u001a\u0004\u0018\u0001082\b\b\u0002\u0010n\u001a\u00020m2\u000e\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080/H\u0002¢\u0006\u0004\br\u0010qJ\u0017\u0010t\u001a\u00020\u00062\u0006\u0010s\u001a\u00020mH\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u000eH\u0002¢\u0006\u0004\bv\u0010\u0010J\u001f\u0010w\u001a\u00020\u00062\u0006\u00107\u001a\u00020\"2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0004\bw\u0010QJ\u000f\u0010x\u001a\u00020\u000eH\u0002¢\u0006\u0004\bx\u0010\u0010J\u0019\u0010y\u001a\u0004\u0018\u0001082\u0006\u0010`\u001a\u000208H\u0002¢\u0006\u0004\by\u0010YJ+\u0010}\u001a\u0004\u0018\u0001082\u0006\u0010J\u001a\u0002082\u0006\u0010{\u001a\u00020z2\b\b\u0002\u0010|\u001a\u00020mH\u0002¢\u0006\u0004\b}\u0010~J#\u0010\u0081\u0001\u001a\u00020\u00062\u0006\u0010\u007f\u001a\u00020z2\u0007\u0010\u0080\u0001\u001a\u00020zH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001b\u0010\u0084\u0001\u001a\u00020\u000e2\u0007\u0010\u0083\u0001\u001a\u00020mH\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001a\u0010\u0087\u0001\u001a\u00020\u00062\u0007\u0010\u0086\u0001\u001a\u00020mH\u0002¢\u0006\u0005\b\u0087\u0001\u0010uJ/\u0010\u008a\u0001\u001a\u00020\u000e2\u0007\u0010\u0086\u0001\u001a\u00020m2\u0007\u0010\u0088\u0001\u001a\u00020\"2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008e\u0001\u001a\u00020\u000e2\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0012\u0010\u0090\u0001\u001a\u00020mH\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0011\u0010\u0092\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\b\u0092\u0001\u0010\u0010J\u001f\u0010\u0094\u0001\u001a\u00020\"*\u00030\u0093\u00012\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J#\u0010\u0097\u0001\u001a\u00020\"2\u0007\u0010\u0096\u0001\u001a\u00020\"2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0013\u0010\u0099\u0001\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0005\b\u0099\u0001\u0010?J\u0019\u0010\u009a\u0001\u001a\u00020\"2\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0005\b\u009a\u0001\u0010NJ#\u0010\u009d\u0001\u001a\u00020\u00062\u0007\u0010\u009b\u0001\u001a\u00020\"2\u0007\u0010\u009c\u0001\u001a\u00020\"H\u0002¢\u0006\u0005\b\u009d\u0001\u0010QJ\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u0001082\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0005\b\u009e\u0001\u0010:J\u0019\u0010\u009f\u0001\u001a\u00020\u00062\u0006\u0010J\u001a\u000208H\u0002¢\u0006\u0005\b\u009f\u0001\u0010TJ\u0019\u0010 \u0001\u001a\u00020\u00062\u0006\u0010J\u001a\u000208H\u0002¢\u0006\u0005\b \u0001\u0010TJ#\u0010¢\u0001\u001a\u00020\u00062\u0007\u0010¡\u0001\u001a\u0002082\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0013\u0010¤\u0001\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0005\b¤\u0001\u0010?J-\u0010¥\u0001\u001a\u0004\u0018\u0001082\b\b\u0002\u0010n\u001a\u00020m2\u000e\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080/H\u0002¢\u0006\u0005\b¥\u0001\u0010qJ\u001c\u0010¦\u0001\u001a\u00020\u000e2\b\b\u0002\u0010n\u001a\u00020mH\u0002¢\u0006\u0006\b¦\u0001\u0010\u0085\u0001J-\u0010§\u0001\u001a\u0004\u0018\u0001082\b\b\u0002\u0010n\u001a\u00020m2\u000e\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080/H\u0002¢\u0006\u0005\b§\u0001\u0010qJ-\u0010¨\u0001\u001a\u0004\u0018\u0001082\b\b\u0002\u0010n\u001a\u00020m2\u000e\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080/H\u0002¢\u0006\u0005\b¨\u0001\u0010qJ\u001b\u0010©\u0001\u001a\u0004\u0018\u0001082\u0006\u0010J\u001a\u000208H\u0002¢\u0006\u0005\b©\u0001\u0010YJ&\u0010«\u0001\u001a\u0004\u0018\u0001082\u0007\u0010¡\u0001\u001a\u0002082\u0007\u0010ª\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0013\u0010\u00ad\u0001\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0005\b\u00ad\u0001\u0010?J.\u0010°\u0001\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u0001082\u0007\u0010®\u0001\u001a\u00020[2\u0007\u0010¯\u0001\u001a\u00020[H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J6\u0010¶\u0001\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020[2\u0007\u0010³\u0001\u001a\u00020[2\u0007\u0010´\u0001\u001a\u00020[2\u0007\u0010µ\u0001\u001a\u00020[H\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001c\u0010¸\u0001\u001a\u00020\"2\b\u0010J\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J%\u0010»\u0001\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\"2\t\b\u0002\u0010º\u0001\u001a\u00020mH\u0002¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u0011\u0010½\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\b½\u0001\u0010\u0010J\u001a\u0010¾\u0001\u001a\u00020m2\u0006\u0010J\u001a\u000208H\u0002¢\u0006\u0006\b¾\u0001\u0010¿\u0001J2\u0010Â\u0001\u001a\u0004\u0018\u0001082\u0006\u0010J\u001a\u0002082\u0014\u0010Á\u0001\u001a\u000f\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u00060À\u0001H\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0019\u0010Ä\u0001\u001a\u00020\u000e2\u0006\u0010J\u001a\u000208H\u0002¢\u0006\u0005\bÄ\u0001\u0010bJ#\u0010Æ\u0001\u001a\u00020\u000e2\u0006\u0010J\u001a\u0002082\u0007\u0010Å\u0001\u001a\u00020mH\u0002¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J!\u0010È\u0001\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020[H\u0002¢\u0006\u0005\bÈ\u0001\u0010_J6\u0010É\u0001\u001a\u00020\u000e2\u0007\u0010²\u0001\u001a\u00020[2\u0007\u0010³\u0001\u001a\u00020[2\u0007\u0010´\u0001\u001a\u00020[2\u0007\u0010µ\u0001\u001a\u00020[H\u0002¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001a\u0010Ë\u0001\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\"H\u0002¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u0011\u0010Í\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÍ\u0001\u0010\u0012J\u0011\u0010Î\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÎ\u0001\u0010\u0012J\u0011\u0010Ï\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÏ\u0001\u0010\u0012J\u0011\u0010Ð\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÐ\u0001\u0010\u0012J\u0011\u0010Ñ\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÑ\u0001\u0010\u0012J\u0011\u0010Ò\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bÒ\u0001\u0010\u0010J\u0011\u0010Ó\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bÓ\u0001\u0010\u0010J\u0011\u0010Ô\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bÔ\u0001\u0010\u0010JI\u0010Ø\u0001\u001a\u00020\u00062\u0007\u0010Õ\u0001\u001a\u00020\"2,\u0010×\u0001\u001a\u0017\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\u001e0Ö\u0001\"\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\u001eH\u0002¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u0011\u0010Ú\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÚ\u0001\u0010\u0012J\u0011\u0010Û\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÛ\u0001\u0010\u0012J\u0011\u0010Ü\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÜ\u0001\u0010\u0012J\u001a\u0010Ý\u0001\u001a\u00020m2\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J*\u0010á\u0001\u001a\u00020\u000e2\u0006\u0010J\u001a\u0002082\u000e\u0010à\u0001\u001a\t\u0012\u0004\u0012\u00020\"0ß\u0001H\u0002¢\u0006\u0006\bá\u0001\u0010â\u0001J\u0011\u0010ã\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bã\u0001\u0010\u0010J\u0011\u0010ä\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bä\u0001\u0010\u0010J\u0011\u0010å\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bå\u0001\u0010\u0010J\u001b\u0010ç\u0001\u001a\u00020\u000e2\u0007\u0010æ\u0001\u001a\u00020,H\u0002¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001b\u0010é\u0001\u001a\u00020\u000e2\u0007\u0010æ\u0001\u001a\u00020,H\u0002¢\u0006\u0006\bé\u0001\u0010è\u0001J\u0011\u0010ê\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bê\u0001\u0010\u0012J\u0011\u0010ë\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bë\u0001\u0010\u0012J\u0011\u0010ì\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bì\u0001\u0010\u0012J\u0011\u0010í\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bí\u0001\u0010\u0010J\u0011\u0010î\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bî\u0001\u0010\u0010J\u0011\u0010ï\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bï\u0001\u0010\u0010J\u0011\u0010ð\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bð\u0001\u0010\u0010J\u0011\u0010ñ\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\bñ\u0001\u0010\u0010R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u0018\u0010û\u0001\u001a\u00030ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u0018\u0010ý\u0001\u001a\u00030ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bü\u0001\u0010ú\u0001R\u0018\u0010ÿ\u0001\u001a\u00030ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ú\u0001R\u0018\u0010\u0081\u0002\u001a\u00030ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010ú\u0001R\u001c\u0010\u0085\u0002\u001a\u0005\u0018\u00010\u0082\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0019\u0010\u0088\u0002\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u0019\u0010\u008b\u0002\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R\u0019\u0010\u008d\u0002\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008a\u0002R\u001b\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R\u001b\u0010\u0093\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R\u001a\u0010\u0097\u0002\u001a\u00030\u0094\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0096\u0002R+\u0010\u009e\u0002\u001a\r \u0099\u0002*\u0005\u0018\u00010\u0098\u00020\u0098\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R\u001c\u0010¢\u0002\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010¡\u0002R\u0016\u0010¤\u0002\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b£\u0002\u0010\u0012R\u0016\u0010¦\u0002\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¥\u0002\u0010$¨\u0006¨\u0002"}, d2 = {"Lcom/wave/zero/flow/features/dxs/DxsSetupFlow;", BuildConfig.FLAVOR, "Landroid/accessibilityservice/AccessibilityService;", NotificationCompat.CATEGORY_SERVICE, "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "hideOverlayOnFinish", "<init>", "(Landroid/accessibilityservice/AccessibilityService;Landroid/content/Context;Z)V", "force", "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$abwuff;", "cvgpnki", "(Z)Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$abwuff;", BuildConfig.FLAVOR, "ay", "()V", "fgxivodr", "()Z", "ffwidxawdd", "gulkyzos", "Ljava/io/File;", "fubqnfu", "()Ljava/io/File;", "Ljava/security/KeyPair;", "keyPair", "Ljava/security/cert/X509Certificate;", "cert", "hiodg", "(Ljava/security/KeyPair;Ljava/security/cert/X509Certificate;)V", "Lkotlin/Pair;", "futhmnkn", "()Lkotlin/Pair;", "hzomywm", BuildConfig.FLAVOR, "ccuvjvbsoz", "()Ljava/lang/String;", "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$afiwz;", "step", "reason", "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$adwzbugqk;", "result", "cgdldbywkz", "(Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$afiwz;Ljava/lang/String;Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$adwzbugqk;)Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$abwuff;", BuildConfig.FLAVOR, "timeoutMs", Nj.KEY_NAME, "Lkotlin/Function0;", Nj.KEY_ACTION, "hea", "(JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z", "gwznkho", "(Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$afiwz;)Z", "cgr", "coo", "label", "Landroid/view/accessibility/AccessibilityNodeInfo;", "dtez", "(Ljava/lang/String;)Landroid/view/accessibility/AccessibilityNodeInfo;", "imimjghp", "ily", "imrdzzeq", "dbbhyqtcah", "()Landroid/view/accessibility/AccessibilityNodeInfo;", Nj.KEY_TEXT, "dgfqxwcseg", "gis", "dtpkomnrf", BuildConfig.FLAVOR, "ebvhi", "()Ljava/util/List;", "keywords", "dusfpszfdb", "(Ljava/util/List;)Landroid/view/accessibility/AccessibilityNodeInfo;", "node", "il", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Landroid/view/accessibility/AccessibilityNodeInfo;", "igggtyhsa", "(Ljava/lang/String;)Ljava/lang/String;", "keyword", "gbvwwj", "(Ljava/lang/String;Ljava/lang/String;)Z", "scrollable", "hn", "(Landroid/view/accessibility/AccessibilityNodeInfo;)Z", "hzbuemawyn", "hyvoliizk", "bvkuyawo", "dfipffbqf", "(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/view/accessibility/AccessibilityNodeInfo;", "frw", BuildConfig.FLAVOR, "x", "y", "dvjqq", "(FF)V", "textNode", "btzcnjle", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "ckyvpul", "bjszptugg", "bsocljmojg", "gmjo", "cfqzbizuf", "dv", "bjbfx", "ccudb", "gjucylgshv", "ecwq", BuildConfig.FLAVOR, "maxScroll", "finder", "hqazwlcslx", "(ILkotlin/jvm/functions/Function0;)Landroid/view/accessibility/AccessibilityNodeInfo;", "hujysmql", "attempt", "cl", "(I)Z", "eqxi", "cio", "ei", "dmnbyvmnxe", "Landroid/graphics/Rect;", "textRect", "depth", "dp", "(Landroid/view/accessibility/AccessibilityNodeInfo;Landroid/graphics/Rect;I)Landroid/view/accessibility/AccessibilityNodeInfo;", "a", "b", "gqo", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z", "dxsPort", "gfwbnhvti", "(I)V", "port", "ezgcls", Nj.KEY_PATH, "body", "fbybagv", "(ILjava/lang/String;Ljava/lang/String;)V", "Ljava/net/HttpURLConnection;", "conn", "bfbyn", "(Ljava/net/HttpURLConnection;)V", "gmkcrjkwb", "()I", "fxjvw", "Landroid/content/res/Resources;", "ibzybyak", "(Landroid/content/res/Resources;Ljava/lang/String;)Ljava/lang/String;", "packageName", "ieuw", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "gv", "gel", "actual", "expected", "hhsj", "ddtotlpjz", "ffxhxfettt", "fpekqu", "root", "exp", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)Z", "djpevh", "hnlucrwowl", "hyiq", "hp", "hrq", "dib", "className", "dgnkjysop", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)Landroid/view/accessibility/AccessibilityNodeInfo;", "dixuwxfg", "centerX", "screenH", "hmosw", "(Landroid/view/accessibility/AccessibilityNodeInfo;FF)Z", "x1", "y1", "x2", "y2", "dvznmrkvm", "(FFFF)Z", "gcgoe", "(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/lang/String;", "maxCount", "fxwdeqg", "(Ljava/lang/String;I)V", "iok", "ccde", "(Landroid/view/accessibility/AccessibilityNodeInfo;)I", "Lkotlin/Function1;", "pred", "ccffgn", "(Landroid/view/accessibility/AccessibilityNodeInfo;Lkotlin/jvm/functions/Function1;)Landroid/view/accessibility/AccessibilityNodeInfo;", "bolzggiu", "times", "ikdasbtb", "(Landroid/view/accessibility/AccessibilityNodeInfo;I)V", "ihbfupe", "igrigdqlyy", "(FFFF)V", "cnuu", "(Ljava/lang/String;)V", "eu", "bfg", "ewxvn", "evam", "ces", "bqyxran", "cffijftn", "gi", "cls", BuildConfig.FLAVOR, "extras", "iatejs", "(Ljava/lang/String;[Lkotlin/Pair;)Z", "fejsdf", "ccxzei", "isoerjte", "dapn", "(Ljava/lang/String;)I", BuildConfig.FLAVOR, "out", "bypu", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)V", "bidzel", "ez", "cxxnsj", "ms", "iarxvrdcn", "(J)V", "gmcy", "fpistwzdj", "irniexijus", "ipqqmsqdba", "grnqb", "ilgwnqp", "eyn", "grcptdj", "ilfmmls", "aatfw", "Landroid/accessibilityservice/AccessibilityService;", "abwuff", "Landroid/content/Context;", "acgpossk", "Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "adwzbugqk", "Ljava/util/concurrent/atomic/AtomicBoolean;", "running", "afiwz", "aborted", "afsjusblk", "wifiOk", "afx", "screenStepRestartRequested", "Landroid/net/ConnectivityManager$NetworkCallback;", "agdkcbl", "Landroid/net/ConnectivityManager$NetworkCallback;", "netCb", "ahdpsbxig", "Ljava/lang/String;", "pairCode", "ahf", "I", "pairPort", "aitdjevuve", "debugPort", "ajdxikfuw", "Ljava/security/KeyPair;", "pairKeyPair", "ajlywc", "Ljava/security/cert/X509Certificate;", "pairCert", "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$acgpossk;", "ajquo", "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$acgpossk;", "lbl", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ajtwyktop", "Lkotlin/Lazy;", "dzlvh", "()Landroid/content/SharedPreferences;", "prefs", "Landroid/content/BroadcastReceiver;", "aklt", "Landroid/content/BroadcastReceiver;", "screenReceiver", "dwecizibl", "needsVersionSubPage", "eblgvod", "versionSubPageLabel", "anhzavru", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DxsSetupFlow {
    private static final String ap = "DxsSetupFlow";
    private static final String apnge = "dxs_state";
    private static final long aqgh = 120000;
    private static final long atann = 30000;
    private static final long avhryddcoh = 60000;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final AccessibilityService service;

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private final boolean hideOverlayOnFinish;

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private final AtomicBoolean running;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private final AtomicBoolean aborted;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private final AtomicBoolean wifiOk;

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private final AtomicBoolean screenStepRestartRequested;

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private ConnectivityManager.NetworkCallback netCb;

    /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
    private String pairCode;

    /* JADX INFO: renamed from: ahf, reason: from kotlin metadata */
    private int pairPort;

    /* JADX INFO: renamed from: aitdjevuve, reason: from kotlin metadata */
    private int debugPort;

    /* JADX INFO: renamed from: ajdxikfuw, reason: from kotlin metadata */
    private KeyPair pairKeyPair;

    /* JADX INFO: renamed from: ajlywc, reason: from kotlin metadata */
    private X509Certificate pairCert;

    /* JADX INFO: renamed from: ajquo, reason: from kotlin metadata */
    private acgpossk lbl;

    /* JADX INFO: renamed from: ajtwyktop, reason: from kotlin metadata */
    private final Lazy prefs;

    /* JADX INFO: renamed from: aklt, reason: from kotlin metadata */
    private BroadcastReceiver screenReceiver;

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$abwuff;", BuildConfig.FLAVOR, "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$adwzbugqk;", "result", "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$afiwz;", "step", BuildConfig.FLAVOR, "error", "<init>", "(Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$adwzbugqk;Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$afiwz;Ljava/lang/String;)V", "aatfw", "()Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$adwzbugqk;", "abwuff", "()Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$afiwz;", "acgpossk", "()Ljava/lang/String;", "adwzbugqk", "(Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$adwzbugqk;Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$afiwz;Ljava/lang/String;)Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$abwuff;", "toString", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$adwzbugqk;", "afx", "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$afiwz;", "agdkcbl", "Ljava/lang/String;", "afsjusblk", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class abwuff {

        /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
        private final adwzbugqk result;

        /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
        private final afiwz step;

        /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
        private final String error;

        public abwuff(adwzbugqk result, afiwz step, String str) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(step, "step");
            this.result = result;
            this.step = step;
            this.error = str;
        }

        public static /* synthetic */ abwuff afiwz(abwuff abwuffVar, adwzbugqk adwzbugqkVar, afiwz afiwzVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                adwzbugqkVar = abwuffVar.result;
            }
            if ((i & 2) != 0) {
                afiwzVar = abwuffVar.step;
            }
            if ((i & 4) != 0) {
                str = abwuffVar.error;
            }
            return abwuffVar.adwzbugqk(adwzbugqkVar, afiwzVar, str);
        }

        /* JADX INFO: renamed from: aatfw, reason: from getter */
        public final adwzbugqk getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: abwuff, reason: from getter */
        public final afiwz getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: acgpossk, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final abwuff adwzbugqk(adwzbugqk result, afiwz step, String error) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(step, "step");
            return new abwuff(result, step, error);
        }

        public final String afsjusblk() {
            return this.error;
        }

        public final adwzbugqk afx() {
            return this.result;
        }

        public final afiwz agdkcbl() {
            return this.step;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof abwuff)) {
                return false;
            }
            abwuff abwuffVar = (abwuff) other;
            return this.result == abwuffVar.result && this.step == abwuffVar.step && Intrinsics.areEqual(this.error, abwuffVar.error);
        }

        public int hashCode() {
            int iHashCode = (this.step.hashCode() + (this.result.hashCode() * 31)) * 31;
            String str = this.error;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            adwzbugqk adwzbugqkVar = this.result;
            afiwz afiwzVar = this.step;
            String str = this.error;
            StringBuilder sb = new StringBuilder("FlowResult(result=");
            sb.append(adwzbugqkVar);
            sb.append(", step=");
            sb.append(afiwzVar);
            sb.append(", error=");
            return AbstractC0475jj.ajlywc(sb, str, ")");
        }

        public /* synthetic */ abwuff(adwzbugqk adwzbugqkVar, afiwz afiwzVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(adwzbugqkVar, afiwzVar, (i & 4) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0082\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012Jp\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010+R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010(\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010+R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010(\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u0010+R\"\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010(\u001a\u0004\b0\u0010\u0012\"\u0004\b1\u0010+R\"\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010(\u001a\u0004\b2\u0010\u0012\"\u0004\b3\u0010+R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010(\u001a\u0004\b4\u0010\u0012\"\u0004\b5\u0010+R\"\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010(\u001a\u0004\b6\u0010\u0012\"\u0004\b7\u0010+R\"\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010(\u001a\u0004\b8\u0010\u0012\"\u0004\b9\u0010+¨\u0006:"}, d2 = {"Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$acgpossk;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "buildNumbers", "wirelessDebug", "pairByCode", "devOptions", "versionInfo", "aboutPhone", "usbInstall", "usbDebugSecurity", "disablePermMonitor", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "aatfw", "()Ljava/util/List;", "abwuff", "()Ljava/lang/String;", "acgpossk", "adwzbugqk", "afiwz", "afsjusblk", "afx", "agdkcbl", "ahdpsbxig", "ahf", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$acgpossk;", "toString", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "ajlywc", "avhryddcoh", "(Ljava/util/List;)V", "Ljava/lang/String;", "aqgh", "bd", "(Ljava/lang/String;)V", "aklt", "ayfrdqeyh", "ajquo", "awabjxeyau", "apnge", "bcllp", "ajdxikfuw", "atann", "ap", "bbsaicu", "anhzavru", "ayvgesiiaw", "ajtwyktop", "ay", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class acgpossk {

        /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
        private List<String> buildNumbers;

        /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
        private String wirelessDebug;

        /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
        private String pairByCode;

        /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
        private String devOptions;

        /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
        private String versionInfo;

        /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
        private String aboutPhone;

        /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
        private String usbInstall;

        /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
        private String usbDebugSecurity;

        /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
        private String disablePermMonitor;

        public acgpossk() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ acgpossk aitdjevuve(acgpossk acgposskVar, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
            if ((i & 1) != 0) {
                list = acgposskVar.buildNumbers;
            }
            if ((i & 2) != 0) {
                str = acgposskVar.wirelessDebug;
            }
            if ((i & 4) != 0) {
                str2 = acgposskVar.pairByCode;
            }
            if ((i & 8) != 0) {
                str3 = acgposskVar.devOptions;
            }
            if ((i & 16) != 0) {
                str4 = acgposskVar.versionInfo;
            }
            if ((i & 32) != 0) {
                str5 = acgposskVar.aboutPhone;
            }
            if ((i & 64) != 0) {
                str6 = acgposskVar.usbInstall;
            }
            if ((i & 128) != 0) {
                str7 = acgposskVar.usbDebugSecurity;
            }
            if ((i & 256) != 0) {
                str8 = acgposskVar.disablePermMonitor;
            }
            String str9 = str7;
            String str10 = str8;
            String str11 = str5;
            String str12 = str6;
            String str13 = str4;
            String str14 = str2;
            return acgposskVar.ahf(list, str, str14, str3, str13, str11, str12, str9, str10);
        }

        public final List<String> aatfw() {
            return this.buildNumbers;
        }

        /* JADX INFO: renamed from: abwuff, reason: from getter */
        public final String getWirelessDebug() {
            return this.wirelessDebug;
        }

        /* JADX INFO: renamed from: acgpossk, reason: from getter */
        public final String getPairByCode() {
            return this.pairByCode;
        }

        /* JADX INFO: renamed from: adwzbugqk, reason: from getter */
        public final String getDevOptions() {
            return this.devOptions;
        }

        /* JADX INFO: renamed from: afiwz, reason: from getter */
        public final String getVersionInfo() {
            return this.versionInfo;
        }

        /* JADX INFO: renamed from: afsjusblk, reason: from getter */
        public final String getAboutPhone() {
            return this.aboutPhone;
        }

        /* JADX INFO: renamed from: afx, reason: from getter */
        public final String getUsbInstall() {
            return this.usbInstall;
        }

        /* JADX INFO: renamed from: agdkcbl, reason: from getter */
        public final String getUsbDebugSecurity() {
            return this.usbDebugSecurity;
        }

        /* JADX INFO: renamed from: ahdpsbxig, reason: from getter */
        public final String getDisablePermMonitor() {
            return this.disablePermMonitor;
        }

        public final acgpossk ahf(List<String> buildNumbers, String wirelessDebug, String pairByCode, String devOptions, String versionInfo, String aboutPhone, String usbInstall, String usbDebugSecurity, String disablePermMonitor) {
            Intrinsics.checkNotNullParameter(buildNumbers, "buildNumbers");
            Intrinsics.checkNotNullParameter(wirelessDebug, "wirelessDebug");
            Intrinsics.checkNotNullParameter(pairByCode, "pairByCode");
            Intrinsics.checkNotNullParameter(devOptions, "devOptions");
            Intrinsics.checkNotNullParameter(versionInfo, "versionInfo");
            Intrinsics.checkNotNullParameter(aboutPhone, "aboutPhone");
            Intrinsics.checkNotNullParameter(usbInstall, "usbInstall");
            Intrinsics.checkNotNullParameter(usbDebugSecurity, "usbDebugSecurity");
            Intrinsics.checkNotNullParameter(disablePermMonitor, "disablePermMonitor");
            return new acgpossk(buildNumbers, wirelessDebug, pairByCode, devOptions, versionInfo, aboutPhone, usbInstall, usbDebugSecurity, disablePermMonitor);
        }

        public final String ajdxikfuw() {
            return this.aboutPhone;
        }

        public final List<String> ajlywc() {
            return this.buildNumbers;
        }

        public final String ajquo() {
            return this.devOptions;
        }

        public final String ajtwyktop() {
            return this.disablePermMonitor;
        }

        public final String aklt() {
            return this.pairByCode;
        }

        public final String anhzavru() {
            return this.usbDebugSecurity;
        }

        public final String ap() {
            return this.usbInstall;
        }

        public final String apnge() {
            return this.versionInfo;
        }

        public final String aqgh() {
            return this.wirelessDebug;
        }

        public final void atann(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.aboutPhone = str;
        }

        public final void avhryddcoh(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.buildNumbers = list;
        }

        public final void awabjxeyau(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.devOptions = str;
        }

        public final void ay(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.disablePermMonitor = str;
        }

        public final void ayfrdqeyh(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.pairByCode = str;
        }

        public final void ayvgesiiaw(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.usbDebugSecurity = str;
        }

        public final void bbsaicu(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.usbInstall = str;
        }

        public final void bcllp(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.versionInfo = str;
        }

        public final void bd(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.wirelessDebug = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof acgpossk)) {
                return false;
            }
            acgpossk acgposskVar = (acgpossk) other;
            return Intrinsics.areEqual(this.buildNumbers, acgposskVar.buildNumbers) && Intrinsics.areEqual(this.wirelessDebug, acgposskVar.wirelessDebug) && Intrinsics.areEqual(this.pairByCode, acgposskVar.pairByCode) && Intrinsics.areEqual(this.devOptions, acgposskVar.devOptions) && Intrinsics.areEqual(this.versionInfo, acgposskVar.versionInfo) && Intrinsics.areEqual(this.aboutPhone, acgposskVar.aboutPhone) && Intrinsics.areEqual(this.usbInstall, acgposskVar.usbInstall) && Intrinsics.areEqual(this.usbDebugSecurity, acgposskVar.usbDebugSecurity) && Intrinsics.areEqual(this.disablePermMonitor, acgposskVar.disablePermMonitor);
        }

        public int hashCode() {
            return this.disablePermMonitor.hashCode() + AbstractC0506ke.abwuff(AbstractC0506ke.abwuff(AbstractC0506ke.abwuff(AbstractC0506ke.abwuff(AbstractC0506ke.abwuff(AbstractC0506ke.abwuff(AbstractC0506ke.abwuff(this.buildNumbers.hashCode() * 31, 31, this.wirelessDebug), 31, this.pairByCode), 31, this.devOptions), 31, this.versionInfo), 31, this.aboutPhone), 31, this.usbInstall), 31, this.usbDebugSecurity);
        }

        public String toString() {
            List<String> list = this.buildNumbers;
            String str = this.wirelessDebug;
            String str2 = this.pairByCode;
            String str3 = this.devOptions;
            String str4 = this.versionInfo;
            String str5 = this.aboutPhone;
            String str6 = this.usbInstall;
            String str7 = this.usbDebugSecurity;
            String str8 = this.disablePermMonitor;
            StringBuilder sb = new StringBuilder("Labels(buildNumbers=");
            sb.append(list);
            sb.append(", wirelessDebug=");
            sb.append(str);
            sb.append(", pairByCode=");
            rdhgeljl.ayfrdqeyh(sb, str2, ", devOptions=", str3, ", versionInfo=");
            rdhgeljl.ayfrdqeyh(sb, str4, ", aboutPhone=", str5, ", usbInstall=");
            rdhgeljl.ayfrdqeyh(sb, str6, ", usbDebugSecurity=", str7, ", disablePermMonitor=");
            return AbstractC0475jj.ajlywc(sb, str8, ")");
        }

        public acgpossk(List<String> buildNumbers, String wirelessDebug, String pairByCode, String devOptions, String versionInfo, String aboutPhone, String usbInstall, String usbDebugSecurity, String disablePermMonitor) {
            Intrinsics.checkNotNullParameter(buildNumbers, "buildNumbers");
            Intrinsics.checkNotNullParameter(wirelessDebug, "wirelessDebug");
            Intrinsics.checkNotNullParameter(pairByCode, "pairByCode");
            Intrinsics.checkNotNullParameter(devOptions, "devOptions");
            Intrinsics.checkNotNullParameter(versionInfo, "versionInfo");
            Intrinsics.checkNotNullParameter(aboutPhone, "aboutPhone");
            Intrinsics.checkNotNullParameter(usbInstall, "usbInstall");
            Intrinsics.checkNotNullParameter(usbDebugSecurity, "usbDebugSecurity");
            Intrinsics.checkNotNullParameter(disablePermMonitor, "disablePermMonitor");
            this.buildNumbers = buildNumbers;
            this.wirelessDebug = wirelessDebug;
            this.pairByCode = pairByCode;
            this.devOptions = devOptions;
            this.versionInfo = versionInfo;
            this.aboutPhone = aboutPhone;
            this.usbInstall = usbInstall;
            this.usbDebugSecurity = usbDebugSecurity;
            this.disablePermMonitor = disablePermMonitor;
        }

        public /* synthetic */ acgpossk(List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? BuildConfig.FLAVOR : str, (i & 4) != 0 ? BuildConfig.FLAVOR : str2, (i & 8) != 0 ? BuildConfig.FLAVOR : str3, (i & 16) != 0 ? BuildConfig.FLAVOR : str4, (i & 32) != 0 ? BuildConfig.FLAVOR : str5, (i & 64) != 0 ? BuildConfig.FLAVOR : str6, (i & 128) != 0 ? BuildConfig.FLAVOR : str7, (i & 256) != 0 ? BuildConfig.FLAVOR : str8);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$adwzbugqk;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "ffxhxfettt", "fgxivodr", "fpekqu", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum adwzbugqk {
        SUCCESS,
        FAILED,
        ABORTED;

        private static final /* synthetic */ EnumEntries frw = EnumEntriesKt.enumEntries(aatfw());

        public static EnumEntries<adwzbugqk> abwuff() {
            return frw;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/wave/zero/flow/features/dxs/DxsSetupFlow$afiwz;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "ffxhxfettt", "fgxivodr", "fpekqu", "fpistwzdj", "frw", "ftrwp", "fubqnfu", "futhmnkn", "fxjvw", "fxwdeqg", "gb", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum afiwz {
        PRE,
        ENABLE_DEV,
        OPEN_DEV,
        FIND_WDEBUG,
        ENABLE_WDEBUG,
        CLICK_PAIR,
        READ_CODE,
        SPAKE2,
        POST_PAIR_FINISH,
        DEPLOY,
        DONE;

        private static final /* synthetic */ EnumEntries gcgoe = EnumEntriesKt.enumEntries(aatfw());

        public static EnumEntries<afiwz> abwuff() {
            return gcgoe;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class afsjusblk {
        public static final /* synthetic */ int[] aatfw;

        static {
            int[] iArr = new int[afiwz.values().length];
            try {
                iArr[afiwz.ENABLE_DEV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[afiwz.OPEN_DEV.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[afiwz.FIND_WDEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[afiwz.ENABLE_WDEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[afiwz.CLICK_PAIR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[afiwz.READ_CODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[afiwz.SPAKE2.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[afiwz.POST_PAIR_FINISH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[afiwz.DEPLOY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            aatfw = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/wave/zero/flow/features/dxs/DxsSetupFlow$afx", "Landroid/accessibilityservice/AccessibilityService$GestureResultCallback;", "Landroid/accessibilityservice/GestureDescription;", "d", BuildConfig.FLAVOR, "onCompleted", "(Landroid/accessibilityservice/GestureDescription;)V", "onCancelled", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class afx extends AccessibilityService.GestureResultCallback {
        final /* synthetic */ CountDownLatch aatfw;

        public afx(CountDownLatch countDownLatch) {
            this.aatfw = countDownLatch;
        }

        @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
        public void onCancelled(GestureDescription d) {
            this.aatfw.countDown();
        }

        @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
        public void onCompleted(GestureDescription d) {
            this.aatfw.countDown();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/wave/zero/flow/features/dxs/DxsSetupFlow$agdkcbl", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "n", BuildConfig.FLAVOR, "onAvailable", "(Landroid/net/Network;)V", "onLost", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class agdkcbl extends ConnectivityManager.NetworkCallback {
        public agdkcbl() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network n) {
            Intrinsics.checkNotNullParameter(n, "n");
            DxsSetupFlow.this.wifiOk.set(true);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network n) {
            Intrinsics.checkNotNullParameter(n, "n");
            DxsSetupFlow.this.wifiOk.set(false);
        }
    }

    static {
        NativeUtil.classesInit0(85);
        INSTANCE = new Companion(null);
    }

    public DxsSetupFlow(AccessibilityService service, Context context, boolean z2) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        this.service = service;
        this.context = context;
        this.hideOverlayOnFinish = z2;
        this.running = new AtomicBoolean(false);
        this.aborted = new AtomicBoolean(false);
        this.wifiOk = new AtomicBoolean(false);
        this.screenStepRestartRequested = new AtomicBoolean(false);
        this.pairCode = BuildConfig.FLAVOR;
        this.lbl = new acgpossk(null, null, null, null, null, null, null, null, null, 511, null);
        final int i = 5;
        this.prefs = LazyKt.lazy(new Function0(this) { // from class: z.L1
            public final /* synthetic */ DxsSetupFlow fgxivodr;

            {
                this.fgxivodr = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return DxsSetupFlow.eisiyx(this.fgxivodr);
                    case 1:
                        return Boolean.valueOf(DxsSetupFlow.ejqawgnbzr(this.fgxivodr));
                    case 2:
                        return DxsSetupFlow.emwbvwcq(this.fgxivodr);
                    case 3:
                        return Boolean.valueOf(DxsSetupFlow.enn(this.fgxivodr));
                    case 4:
                        return DxsSetupFlow.esn(this.fgxivodr);
                    case 5:
                        return DxsSetupFlow.gjxekhs(this.fgxivodr);
                    case 6:
                        return DxsSetupFlow.bsu(this.fgxivodr);
                    case 7:
                        return DxsSetupFlow.chkr(this.fgxivodr);
                    default:
                        return Boolean.valueOf(DxsSetupFlow.aklt(this.fgxivodr));
                }
            }
        });
    }

    public static /* synthetic */ boolean aklt(DxsSetupFlow dxsSetupFlow) {
        boolean zHbf = hbf(dxsSetupFlow);
        if (zHbf) {
            try {
                Context context = dxsSetupFlow.context;
                Intent intent = new Intent("android.settings.SETTINGS");
                intent.addFlags(276824064);
                context.startActivity(intent);
                Thread.sleep(600L);
            } catch (Throwable th) {
            }
        }
        return zHbf;
    }

    private final native void bfbyn(HttpURLConnection conn);

    private final native boolean bfg();

    private final native void bidzel();

    private final native void bjbfx();

    private final native void bjszptugg();

    private final native void bolzggiu(AccessibilityNodeInfo node);

    private final native void bqyxran();

    private final native boolean bsocljmojg();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo bsu(DxsSetupFlow dxsSetupFlow);

    private final native void btzcnjle(AccessibilityNodeInfo textNode);

    private final native boolean bvkuyawo(AccessibilityNodeInfo node);

    private final native void bypu(AccessibilityNodeInfo node, List<String> out);

    private final native int ccde(AccessibilityNodeInfo node);

    private final native AccessibilityNodeInfo ccffgn(AccessibilityNodeInfo node, Function1<? super AccessibilityNodeInfo, Boolean> pred);

    private final native boolean ccudb();

    private final native String ccuvjvbsoz();

    private final native boolean ccxzei();

    private final native boolean ces();

    private final native void cffijftn();

    private final native boolean cfqzbizuf();

    private final native abwuff cgdldbywkz(afiwz step, String reason, adwzbugqk result);

    public static /* synthetic */ abwuff cgokpq(DxsSetupFlow dxsSetupFlow, afiwz afiwzVar, String str, adwzbugqk adwzbugqkVar, int i, Object obj) {
        if ((i & 4) != 0) {
            adwzbugqkVar = adwzbugqk.FAILED;
        }
        return dxsSetupFlow.cgdldbywkz(afiwzVar, str, adwzbugqkVar);
    }

    private final native boolean cgr();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo chkr(DxsSetupFlow dxsSetupFlow);

    private final native boolean cio(String label, String name);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo ck(DxsSetupFlow dxsSetupFlow, String str);

    private final native boolean ckyvpul();

    private final native boolean cl(int attempt);

    private final native void cnuu(String label);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo cobonod(DxsSetupFlow dxsSetupFlow, String str);

    private final native boolean coo();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo cvcu(DxsSetupFlow dxsSetupFlow, String str);

    public static /* synthetic */ abwuff cvqmcfqz(DxsSetupFlow dxsSetupFlow, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z2 = false;
        }
        return dxsSetupFlow.cvgpnki(z2);
    }

    private final native void cxxnsj();

    private final native int dapn(String text);

    private final native AccessibilityNodeInfo dbbhyqtcah();

    private final native AccessibilityNodeInfo ddtotlpjz(String text);

    private final native AccessibilityNodeInfo dfipffbqf(AccessibilityNodeInfo node);

    private final native AccessibilityNodeInfo dgfqxwcseg(String text);

    private final native AccessibilityNodeInfo dgnkjysop(AccessibilityNodeInfo root, String className);

    private final native AccessibilityNodeInfo dib(AccessibilityNodeInfo node);

    private final native AccessibilityNodeInfo dixuwxfg();

    private final native AccessibilityNodeInfo djpevh();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean dll(DxsSetupFlow dxsSetupFlow, AccessibilityNodeInfo accessibilityNodeInfo);

    private final native AccessibilityNodeInfo dmnbyvmnxe(AccessibilityNodeInfo textNode);

    private final native AccessibilityNodeInfo dp(AccessibilityNodeInfo node, Rect textRect, int depth);

    public static /* synthetic */ AccessibilityNodeInfo draycaid(DxsSetupFlow dxsSetupFlow, AccessibilityNodeInfo accessibilityNodeInfo, Rect rect, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return dxsSetupFlow.dp(accessibilityNodeInfo, rect, i);
    }

    private final native AccessibilityNodeInfo dtez(String label);

    private final native boolean dtpkomnrf();

    private final native AccessibilityNodeInfo dusfpszfdb(List<String> keywords);

    private final native boolean dv();

    private final native void dvjqq(float x, float y);

    private final native boolean dvznmrkvm(float x1, float y1, float x2, float y2);

    private final native boolean dwecizibl();

    private final native SharedPreferences dzlvh();

    private final native String eblgvod();

    private final native List<String> ebvhi();

    private final native void ecwq();

    private static final native boolean edffbjho(int i, int i2, AccessibilityNodeInfo accessibilityNodeInfo);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo efbt(DxsSetupFlow dxsSetupFlow, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo ehaibjlgk(DxsSetupFlow dxsSetupFlow, int i, int i2);

    private final native void ei();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo eisiyx(DxsSetupFlow dxsSetupFlow);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean ejqawgnbzr(DxsSetupFlow dxsSetupFlow);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native Unit ek(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo emwbvwcq(DxsSetupFlow dxsSetupFlow);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean enn(DxsSetupFlow dxsSetupFlow);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native Unit eoowdtybt(String str);

    private final native void eqxi();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native AccessibilityNodeInfo esn(DxsSetupFlow dxsSetupFlow);

    private final native boolean eu();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean eum(AccessibilityNodeInfo accessibilityNodeInfo);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean euw(AccessibilityNodeInfo accessibilityNodeInfo);

    private final native boolean evam();

    private final native boolean ewxvn();

    private final native boolean exp(AccessibilityNodeInfo root, String text);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean eyklu(String str, int i, AccessibilityNodeInfo accessibilityNodeInfo);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void eyn();

    private final native void ez();

    private final native boolean ezgcls(int port);

    private final native void fbybagv(int port, String path, String body);

    private final native boolean fejsdf();

    private final native boolean ffxhxfettt(AccessibilityNodeInfo node);

    private final native boolean fpekqu(AccessibilityNodeInfo node);

    private final native boolean fpistwzdj();

    private final native boolean frw();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean ftrwp(DxsSetupFlow dxsSetupFlow, AccessibilityNodeInfo accessibilityNodeInfo);

    private final native File fubqnfu();

    private final native Pair<KeyPair, X509Certificate> futhmnkn();

    private final native void fxjvw();

    private final native void fxwdeqg(String reason, int maxCount);

    public static /* synthetic */ void gb(DxsSetupFlow dxsSetupFlow, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 80;
        }
        dxsSetupFlow.fxwdeqg(str, i);
    }

    private final native boolean gbvwwj(String str, String str2);

    private final native String gcgoe(AccessibilityNodeInfo node);

    private final native String gel(String text);

    private final native void gfwbnhvti(int dxsPort);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void ggoctv(DxsSetupFlow dxsSetupFlow, int i);

    private final native void gi();

    private final native boolean gis();

    private final native void gjucylgshv();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native SharedPreferences gjxekhs(DxsSetupFlow dxsSetupFlow);

    private final native void gmcy(long ms);

    private final native boolean gmjo();

    private final native int gmkcrjkwb();

    private final native boolean gqo(Rect a, Rect b);

    private final native void grcptdj();

    private final native void grnqb();

    private final native AccessibilityNodeInfo gv();

    private final native boolean gwznkho(afiwz step);

    private static final native boolean hbf(DxsSetupFlow dxsSetupFlow);

    private final native boolean hea(long timeoutMs, String name, Function0<Boolean> action);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void hffogoyi(AtomicBoolean atomicBoolean, Function0 function0, String str, DxsSetupFlow dxsSetupFlow);

    private final native boolean hhsj(String actual, String expected);

    private final native void hiodg(KeyPair keyPair, X509Certificate cert);

    private final native boolean hmosw(AccessibilityNodeInfo scrollable, float centerX, float screenH);

    private final native boolean hn(AccessibilityNodeInfo scrollable);

    private final native AccessibilityNodeInfo hnlucrwowl(int maxScroll, Function0<? extends AccessibilityNodeInfo> finder);

    public static /* synthetic */ AccessibilityNodeInfo hooxki(DxsSetupFlow dxsSetupFlow, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 5;
        }
        return dxsSetupFlow.hnlucrwowl(i, function0);
    }

    private final native AccessibilityNodeInfo hp(int maxScroll, Function0<? extends AccessibilityNodeInfo> finder);

    public static /* synthetic */ AccessibilityNodeInfo hptpzvhjh(DxsSetupFlow dxsSetupFlow, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 6;
        }
        return dxsSetupFlow.hp(i, function0);
    }

    private final native AccessibilityNodeInfo hqazwlcslx(int maxScroll, Function0<? extends AccessibilityNodeInfo> finder);

    public static /* synthetic */ AccessibilityNodeInfo hqhxzwqyaw(DxsSetupFlow dxsSetupFlow, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 6;
        }
        return dxsSetupFlow.hqazwlcslx(i, function0);
    }

    private final native AccessibilityNodeInfo hrq(int maxScroll, Function0<? extends AccessibilityNodeInfo> finder);

    public static /* synthetic */ AccessibilityNodeInfo htx(DxsSetupFlow dxsSetupFlow, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 3;
        }
        return dxsSetupFlow.hrq(i, function0);
    }

    private final native AccessibilityNodeInfo hujysmql(int maxScroll, Function0<? extends AccessibilityNodeInfo> finder);

    public static /* synthetic */ AccessibilityNodeInfo hwk(DxsSetupFlow dxsSetupFlow, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 3;
        }
        return dxsSetupFlow.hujysmql(i, function0);
    }

    private final native void hyiq(int maxScroll);

    public static /* synthetic */ void hyrhorewa(DxsSetupFlow dxsSetupFlow, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 20;
        }
        dxsSetupFlow.hyiq(i);
    }

    private final native boolean hyvoliizk(AccessibilityNodeInfo scrollable);

    private final native boolean hzbuemawyn(AccessibilityNodeInfo scrollable);

    private final native boolean hzomywm();

    private final native void iarxvrdcn(long ms);

    private final native boolean iatejs(String cls, Pair<String, String>... extras);

    private final native String ibzybyak(Resources resources, String str);

    private final native String ieuw(String packageName, String name);

    private final native String igggtyhsa(String str);

    private final native void igrigdqlyy(float x1, float y1, float x2, float y2);

    private final native void ihbfupe(float x, float y);

    private final native void ikdasbtb(AccessibilityNodeInfo node, int times);

    private final native AccessibilityNodeInfo il(AccessibilityNodeInfo node, List<String> keywords);

    private final native void ilfmmls();

    private final native void ilgwnqp();

    private final native boolean ily();

    private final native boolean imimjghp();

    private final native boolean imrdzzeq();

    private final native void iok();

    private final native boolean ipqqmsqdba();

    private final native boolean irniexijus();

    private final native boolean isoerjte();

    public final native void ay();

    public final native abwuff cvgpnki(boolean force);

    public final native boolean ffwidxawdd();

    public final native boolean fgxivodr();

    public final native void gulkyzos();

    public /* synthetic */ DxsSetupFlow(AccessibilityService accessibilityService, Context context, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(accessibilityService, context, (i & 4) != 0 ? true : z2);
    }
}
