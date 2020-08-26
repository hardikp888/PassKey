package com.hardik.passkey.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.hardik.passkey.R
import com.hardik.passkey.databinding.FragmentViewPassKeyBinding
import com.hardik.passkey.model.Utils
import com.hardik.passkey.viewmodel.ViewPassKeyViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ViewPassKeyFragment : Fragment() {

    private lateinit var binding: FragmentViewPassKeyBinding
    private val args: ViewPassKeyFragmentArgs by navArgs()
    private val viewModel: ViewPassKeyViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        binding = FragmentViewPassKeyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initUI()
    }

    private fun initUI() {
        binding.txtTitle.text = args.passKey.title
        binding.txtUserName.text = args.passKey.username
        binding.txtUserPassword.text = args.passKey.password

        binding.fabEdit.setOnClickListener {
            val action = ViewPassKeyFragmentDirections.actionViewPassKeyFragmentToEditPassKeyFragment(args.passKey)
            Navigation.findNavController(it).navigate(action)
        }

        binding.fabDelete.setOnClickListener {
            viewModel.deletePassKey(args.passKey)
            Navigation.findNavController(it).popBackStack()
        }

        binding.imgTitle.setImageResource(getImage(args.passKey.title))
        binding.toolbarViewPasskey.setNavigationOnClickListener { findNavController().popBackStack() }
        binding.toolbarViewPasskey.title = args.passKey.title
    }

    private fun getImage(title: String): Int {
        val portal = Utils.getPortals().find { title.contains(it.title, true) }

        return portal?.icon ?: R.mipmap.ic_password
    }
}