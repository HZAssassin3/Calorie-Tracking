package com.example.kalorikitabi.view

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.kalorikitabi.R
import com.example.kalorikitabi.databinding.FragmentBesinDetayBinding
import com.example.kalorikitabi.util.gorselIndir
import com.example.kalorikitabi.util.placeholderYap
import com.example.kalorikitabi.viewModel.BesinDetayViewModel

class BesinDetayFragment : Fragment() {

    private var _binding: FragmentBesinDetayBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: BesinDetayViewModel
    private var besinId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            // Args ile gelen veriyi al
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentBesinDetayBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // BU KISIM EKSİK - Safe Args ile ID'yi almalısınız
        arguments?.let {
            besinId = BesinDetayFragmentArgs.fromBundle(it).besinId
            Log.d("BesinDetay", "Alınan besin ID: $besinId")
        }

        viewModel = ViewModelProvider(this)[BesinDetayViewModel::class.java]
        viewModel.roomVerisiniAl(besinId) // Burada besinId = 0 kalıyor
        observeLiveData()
    }

    private fun observeLiveData() {
        viewModel.besinLiveData.observe(viewLifecycleOwner) { besin ->
            besin?.let {
                binding.besinIsim.text = besin.besinIsim
                binding.besinKalori.text = besin.besinKalori
                binding.besinKarbonhidrat.text = besin.besinKarbonhidrat
                binding.besinProtein.text = besin.besinProtein
                binding.besinYag.text = besin.besinYag
                binding.BesinImage.gorselIndir(it.besinGorsel,placeholderYap(requireContext()))
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}