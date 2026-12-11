package com.github.catvod.crawler;

import android.app.Activity;
import android.content.Context;

import com.github.catvod.Runtime;
import com.github.catvod.net.OkHttp;
import com.github.catvod.utils.Dialog;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.Dns;

public abstract class Spider {

    public String siteKey;
    private final Dialog dialog = new Dialog();

    public JSONObject dialog(JSONObject options) throws Exception {
        return dialog.show(options);
    }

    public JSONObject dialog(JSONObject options, Dialog.Callback callback) throws Exception {
        return dialog.show(options, callback);
    }

    public final void closeDialog() {
        dialog.close();
    }

    public Activity getActivity() {
        return Runtime.activity();
    }

    public void init(Context context) throws Exception {}

    public void init(Context context, String extend) throws Exception {
        init(context);
    }

    public String homeContent(boolean filter) throws Exception {
        return "";
    }

    public String homeVideoContent() throws Exception {
        return "";
    }

    public String categoryContent(String tid, String pg, boolean filter, HashMap < String, String > extend) throws Exception {
        return "";
    }

    public String detailContent(List < String > ids) throws Exception {
        return "";
    }

    public String searchContent(String key, boolean quick) throws Exception {
        return "";
    }

    public String searchContent(String key, boolean quick, String pg) throws Exception {
        return "";
    }

    public String searchContentPage(String key, boolean quick, String pg) throws Exception {
        return "";
    }

    public String playerContent(String flag, String id, List < String > vipFlags) throws Exception {
        return "";
    }

    public String liveContent(String url) throws Exception {
        return "";
    }

    public boolean manualVideoCheck() throws Exception {
        return false;
    }

    public boolean isVideoFormat(String url) throws Exception {
        return false;
    }

    public Object[] proxyLocal(Map < String, String > params) throws Exception {
        return null;
    }

    public String action(String action) throws Exception {
        return null;
    }


    public String action(String action,String value) throws Exception {
        return null;
    }

    public void destroy() {
        closeDialog();
    }

    public static Dns safeDns() {
        return OkHttp.dns();
    }

}
