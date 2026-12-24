package com.example.demo2

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment
import com.example.demo2.databinding.BBinding
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

// Dependency 'androidx.fragment:fragment-compose:1.9.1' requires libraries and applications that
//      depend on it to compile against version 37 or later of the
//      Android APIs.

//Fragment 需要一个依赖于 AndroidX Fragment 库的依赖项。您需要将 Google Maven 代码库添加到项目的 settings.gradle 文件中，才能添加此依赖项。
class MyFragment : Fragment() {
    private lateinit var _binding: BBinding
    private var createdAt: String = ""
    private var re_createdAt: String = ""
    private val binding get() = _binding!!
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("fragment", "fragment 1 onCreate")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d("fragment", "fragment 1 onCreateView")
        Log.d("fragment", "fragment 1 savedInstanceState: " + (savedInstanceState != null).toString())
//        return super.onCreateView(inflater, container, savedInstanceState)
        _binding = BBinding.inflate(inflater, container, false)
        val view = binding.root
        val now = LocalDateTime.now()
        if (savedInstanceState == null) {
            createdAt = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            binding.createdAtLabel1.text = createdAt
            val webView = binding.webview1
//            webView.loadUrl("https://www.baidu.com")
            webView.webViewClient = object: WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView,
                    request: WebResourceRequest
                ): Boolean {
                    // 返回 false：WebView 自己加载
                    // 返回 true ：拦截，不由 WebView 加载（也不跳浏览器）
                    return false
                }
            }
        } else {
            binding.recreatedAtLabel1.text = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        }
        val editText = binding.goodDeedEditText
        Log.d("editText", editText.isFocusable().toString())
        Log.d("editText", editText.isFocusableInTouchMode().toString())
        Log.d("editText", editText.isEnabled().toString())
        Log.d("editText", editText.isClickable().toString())

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("fragment", "fragment 1 onViewCreated")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("fragment", "fragment 1 onDestroyView")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d("fragment", "fragment 1 onSaveInstanceState")
    }

}