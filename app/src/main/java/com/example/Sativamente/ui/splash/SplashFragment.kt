package com.example.Sativamente.ui.splash

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.Sativamente.R
import com.example.Sativamente.data.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashFragment : Fragment() {

    private lateinit var btnLogin: Button
    private lateinit var btnRegister: Button
    private lateinit var titleText: TextView
    private lateinit var subtitleText: TextView
    private lateinit var authRepository: AuthRepository

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_splash, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        authRepository = AuthRepository(requireContext())

        setupViews(view)
        checkAuthentication()
        setupListeners()
        startAnimations()
    }

    private fun checkAuthentication() {
        // Verificar si el usuario ya está autenticado
        if (authRepository.isAuthenticated()) {
            lifecycleScope.launch {
                delay(1000) // Pequeña demora para mostrar la splash
                try {
                    findNavController().navigate(R.id.homeFragment)
                } catch (e: Exception) {
                    // Si falla la navegación, mostrar los botones
                    showButtons()
                }
            }
        } else {
            showButtons()
        }
    }

    private fun setupViews(view: View) {
        titleText = view.findViewById(R.id.titleText)
        subtitleText = view.findViewById(R.id.subtitleText)
        btnLogin = view.findViewById(R.id.btnLogin)
        btnRegister = view.findViewById(R.id.btnRegister)

        // Ocultar botones inicialmente
        btnLogin.alpha = 0f
        btnRegister.alpha = 0f
    }

    private fun startAnimations() {
        // Animaciones suaves y rápidas
        titleText.alpha = 0f
        subtitleText.alpha = 0f

        titleText.animate()
            .alpha(1f)
            .setDuration(600)
            .start()

        subtitleText.animate()
            .alpha(1f)
            .setDuration(600)
            .setStartDelay(200)
            .start()
    }

    private fun showButtons() {
        btnLogin.animate()
            .alpha(1f)
            .setDuration(400)
            .setStartDelay(400)
            .start()

        btnRegister.animate()
            .alpha(1f)
            .setDuration(400)
            .setStartDelay(600)
            .start()
    }

    private fun setupListeners() {
        btnLogin.setOnClickListener {
            animateButtonClick(it)
            findNavController().navigate(R.id.action_splashFragment_to_loginFragment)
        }

        btnRegister.setOnClickListener {
            animateButtonClick(it)
            findNavController().navigate(R.id.action_splashFragment_to_registerFragment)
        }
    }

    private fun animateButtonClick(view: View) {
        view.animate()
            .scaleX(0.95f)
            .scaleY(0.95f)
            .setDuration(100)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .start()
            }
            .start()
    }
}