package com.hardik.passkey.ui.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.constraintlayout.motion.widget.MotionLayout
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.hardik.passkey.R
import com.hardik.passkey.databinding.FragmentSplashBinding
import com.hardik.repository.PreferenceRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

private const val TAG = "SplashFragment"

@AndroidEntryPoint
class SplashFragment : Fragment() {

    @Inject
    lateinit var preferenceRepository: PreferenceRepository
    lateinit var binding: FragmentSplashBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        binding = FragmentSplashBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initUI()
    }

    private fun initUI() {
        binding.root.setTransitionListener(object : MotionLayout.TransitionListener {
            override fun onTransitionTrigger(p0: MotionLayout?, p1: Int, p2: Boolean, p3: Float) {
                Log.d(TAG, "Splash Animation triggered")
            }

            override fun onTransitionStarted(p0: MotionLayout?, p1: Int, p2: Int) {
                Log.d(TAG, "Splash Animation started")
            }

            override fun onTransitionChange(p0: MotionLayout?, p1: Int, p2: Int, p3: Float) {
                Log.d(TAG, "Splash Animation in progress")
            }

            override fun onTransitionCompleted(p0: MotionLayout?, p1: Int) {
                Log.d(TAG, "Splash Animation Completed")
                if (preferenceRepository.isFirstTimeLaunch) {
                    findNavController().navigate(R.id.action_splashFragment_to_tutorialFragment)
                } else {
                    authenticateUser()
                }
            }
        })
    }

    private fun authenticateUser() {

        if (isBiometricEnable()) {
            val executor = ContextCompat.getMainExecutor(requireContext())

            val biometricPrompt = BiometricPrompt(this, executor,
                    object : BiometricPrompt.AuthenticationCallback() {
                        override fun onAuthenticationError(errorCode: Int,
                                                           errString: CharSequence) {
                            super.onAuthenticationError(errorCode, errString)
                            findNavController().navigate(R.id.action_splashFragment_to_homeFragment)
                        }
                    })

            val promptInfo = BiometricPrompt.PromptInfo.Builder()
                    .setTitle("PassKey")
                    .setSubtitle("Log in using your biometric credential")
                    .build()
            biometricPrompt.authenticate(promptInfo)
        } else {
            findNavController().navigate(R.id.action_splashFragment_to_homeFragment)
        }

    }

    private fun isBiometricEnable(): Boolean {
        val biometricManager = BiometricManager.from(requireContext())
        return when (biometricManager.canAuthenticate()) {
            BiometricManager.BIOMETRIC_SUCCESS ->
                true
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE ->
                false
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE ->
                false
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED ->
                false
            else -> false
        }
    }
}