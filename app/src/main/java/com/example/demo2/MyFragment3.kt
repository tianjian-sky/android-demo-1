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
import androidx.fragment.app.activityViewModels
import com.example.demo2.databinding.DBinding
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

// Dependency 'androidx.fragment:fragment-compose:1.9.1' requires libraries and applications that
//      depend on it to compile against version 37 or later of the
//      Android APIs.

//Fragment 需要一个依赖于 AndroidX Fragment 库的依赖项。您需要将 Google Maven 代码库添加到项目的 settings.gradle 文件中，才能添加此依赖项。
class MyFragment3 : Fragment() {
    private lateinit var _binding: DBinding
    private var createdAt: String = ""
    private val binding get() = _binding!!
    // 获取绑定到 Activity 的 ViewModel
    private val sharedViewModel: MyViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("fragment", "fragment 3 onCreate")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d("fragment", "fragment 3 onCreateView")
        Log.d("fragment", "fragment 3 savedInstanceState: " + (savedInstanceState != null).toString())
//        return super.onCreateView(inflater, container, savedInstanceState)
        _binding = DBinding.inflate(inflater, container, false)
        val view = binding.root
        val now = LocalDateTime.now()
        if (savedInstanceState == null) {
            createdAt = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            binding.createdAtLabel3.text = createdAt
            val webView = binding.webview3
//            webView.loadUrl("https://www.google.cn")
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
            binding.recreatedAtLabel3.text = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        }
        _binding.recreatedAtLabel4.text = sharedViewModel.createTime
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("fragment", "fragment 3  onViewCreated")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("fragment", "fragment 3 onDestroyView")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d("fragment", "fragment 3 onSaveInstanceState")
    }

}