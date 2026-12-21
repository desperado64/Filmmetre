package mg.com.filmmetre.util.functions

import android.R.attr.data
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Message
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction


object SpecialFragmentMethods {


   fun replaceFragment(fm: FragmentManager, id: Int, fragment: Fragment) {
        val ft: FragmentTransaction = fm.beginTransaction()
        ft.replace(id, fragment).commitAllowingStateLoss()
    }
    
   @SuppressLint("SetJavaScriptEnabled")
    fun  loadAdvancedDataWebview(webView: WebView, str: String){
        webView.settings.defaultTextEncodingName = "UTF-8";
        webView.settings.userAgentString = "Android";
        webView.scrollBarStyle = WebView.SCROLLBARS_OUTSIDE_OVERLAY;
        webView.isScrollbarFadingEnabled = true;
        webView.settings.javaScriptEnabled = true;
        webView.settings.loadWithOverviewMode = true;
        webView.settings.allowFileAccess = true;
        //webView.settings.setRenderPriority() = WebSettings.RenderPriority.NORMAL;
        webView.settings.cacheMode = WebSettings.LOAD_NO_CACHE;
        // webView.settings.setSupportMultipleWindows(true)
        webView.webViewClient = WebViewClient()
        webView.loadDataWithBaseURL("", str, "text/html", "UTF-8", null);
    }
}