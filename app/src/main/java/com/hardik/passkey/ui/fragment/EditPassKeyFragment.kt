package com.hardik.passkey.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.google.android.material.textfield.TextInputLayout
import com.hardik.passkey.R
import com.hardik.passkey.databinding.FragmentEditPassKeyBinding
import com.hardik.passkey.model.DateUtils
import com.hardik.passkey.model.Utils
import com.hardik.passkey.viewmodel.EditPassKeyViewModel
import com.hardik.repository.database.model.PassKey
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditPassKeyFragment : Fragment(), View.OnFocusChangeListener {

    private val args: EditPassKeyFragmentArgs by navArgs()
    private lateinit var binding: FragmentEditPassKeyBinding
    private val viewModel: EditPassKeyViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        binding = FragmentEditPassKeyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        clearError()

        initUI()
    }

    private fun initUI() {

        val titles = Utils.getPortals().map { it.title }
        val titleAdapter = ArrayAdapter<String>(requireContext(), android.R.layout.simple_list_item_1, titles)
        binding.edtxtTitle.setAdapter(titleAdapter)

        args.passKey.let {
            binding.edtxtTitle.setText(it.title)
            binding.edtxtPassword.setText(it.password)
            binding.edtxtConfirmPassword.setText(it.confirmPassword)
            binding.edtxtUsername.setText(it.username)
        }


        binding.fabSavePasskey.setOnClickListener {
            savePassKey()
        }
        binding.toolbarEditPasskey.setNavigationOnClickListener { findNavController().popBackStack() }
    }

    private fun clearError() {
        binding.inputLayoutTitle.onFocusChangeListener = this
        binding.inputLayoutPassword.onFocusChangeListener = this
        binding.inputLayoutConfirmPassword.onFocusChangeListener = this
    }

    private fun savePassKey() {
        val title = binding.edtxtTitle.text.toString()
        val userName = binding.edtxtUsername.text.toString()
        val password = binding.edtxtPassword.text.toString()
        val conformPassword = binding.edtxtConfirmPassword.text.toString()

        //Validate Data
        if (title.isBlank()) {
            binding.inputLayoutTitle.error = getString(R.string.error_title)
            return
        } else if (password.isBlank()) {
            binding.inputLayoutPassword.error = getString(R.string.error_password)
            return
        } else if (conformPassword.isBlank() || conformPassword.equals(password, false).not()) {
            binding.inputLayoutConfirmPassword.error = getString(R.string.error_confirm_password)
            return
        }

        //Save Data
        val passkey = PassKey(
                id = args.passKey.id,
                title = title,
                username = userName,
                password = password,
                confirmPassword = conformPassword,
                time = DateUtils.getToday(),
                image = getImage(title)
        )

        viewModel.editPassKey(passkey)

        findNavController().popBackStack()
    }

    override fun onFocusChange(v: View?, hasFocus: Boolean) {
        if (hasFocus) {
            v.let {
                (it as TextInputLayout).error = null
            }
        }
    }

    private fun getImage(title: String): Int {
        val portal = Utils.getPortals().find { title.contains(it.title, true) }

        return portal?.icon ?: R.mipmap.ic_password
    }

}