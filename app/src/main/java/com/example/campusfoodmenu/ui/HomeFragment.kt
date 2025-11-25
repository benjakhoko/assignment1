package com.example.campusfoodmenu.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.campusfoodmenu.R
import com.example.campusfoodmenu.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.mondayButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_mondayFragment)
        }

        binding.tuesdayButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_tuesdayFragment)
        }

        binding.wednesdayButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_wednesdayFragment)
        }

        binding.thursdayButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_thursdayFragment)
        }

        binding.fridayButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_fridayFragment)
        }

        binding.saturdayButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_saturdayFragment)
        }

        binding.sundayButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_sundayFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}