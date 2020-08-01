package com.hardik.passkey.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import com.hardik.passkey.R
import com.hardik.passkey.databinding.FragmentHomeBinding
import com.hardik.passkey.view.adapter.PassKeyAdapter
import com.hardik.passkey.viewmodel.HomeViewModel
import com.hardik.repository.PreferenceRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : Fragment() {

    @Inject
    lateinit var preferenceRepository: PreferenceRepository
    private lateinit var binding: FragmentHomeBinding
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        preferenceRepository.isFirstTimeLaunch = false

        initUI()
    }

    private fun initUI() {
        val passkeyAdapter = PassKeyAdapter(requireContext())
        binding.recyclerviewPasskey.adapter = passkeyAdapter

        binding.fabAddPasskey.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_addPassKeyFragment)
        }

        viewModel.mLivePassKey.observe(viewLifecycleOwner, Observer {
            passkeyAdapter.setPassKeys(it)
        })

    }

}