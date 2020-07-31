package com.hardik.passkey.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator
import com.hardik.passkey.R
import com.hardik.passkey.databinding.FragmentTutorialBinding
import com.hardik.passkey.ui.adapter.TutorialPagerAdapter

/**
 * A simple [Fragment] subclass.
 * Use the [TutorialFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class TutorialFragment : Fragment() {

    private lateinit var binding: FragmentTutorialBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        binding = FragmentTutorialBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initUI()
    }

    private fun initUI() {
        val tutorialAdapter = TutorialPagerAdapter(requireContext())
        binding.viewPagerTutorial.adapter = tutorialAdapter
        TabLayoutMediator(binding.pageIndicator, binding.viewPagerTutorial) { _, _ -> }.attach()


        //Next Button CLick
        binding.btnNext.setOnClickListener {
            val currentPage = binding.viewPagerTutorial.currentItem
            if (currentPage < tutorialAdapter.itemCount.minus(1)) {
                binding.viewPagerTutorial.currentItem = currentPage + 1
            } else {
                findNavController().navigate(R.id.action_tutorialFragment_to_homeFragment)
            }
        }

        //Setup next button title
        binding.viewPagerTutorial.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (position >= tutorialAdapter.itemCount.minus(1)) {
                    binding.btnNext.text = getString(R.string.start)
                } else {
                    binding.btnNext.text = getString(R.string.next)
                }
            }
        })
    }

}