package ru.mirea.gushchinnm.mireaproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebViewClient
import ru.mirea.gushchinnm.mireaproject.databinding.FragmentWebViewBinding

class WebViewFragment : Fragment(R.layout.fragment_web_view) {

    private var _binding: FragmentWebViewBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentWebViewBinding.bind(view)

        // Настройка WebView
        binding.webView.apply {
            // Устанавливаем клиент, чтобы переходы по ссылкам открывались ВНУТРИ нашего приложения, а не в Chrome
            webViewClient = WebViewClient()
            settings.javaScriptEnabled = true
            // Загружаем стартовую страницу
            loadUrl("https://www.mirea.ru/")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Избегаем утечек памяти
        _binding = null
    }
}