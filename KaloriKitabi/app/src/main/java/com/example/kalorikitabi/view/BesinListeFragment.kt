package com.example.kalorikitabi.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kalorikitabi.adapter.BesinRecyclerAdapter
import com.example.kalorikitabi.databinding.FragmentBesinListeBinding
import com.example.kalorikitabi.viewModel.BesinListesiViewModel

class BesinListeFragment : Fragment() {


    private var _binding: FragmentBesinListeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: BesinListesiViewModel
    private val recyclerBesinAdapter = BesinRecyclerAdapter(arrayListOf())


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {

        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentBesinListeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[BesinListesiViewModel::class.java]
        viewModel.refreshData()

        binding.besinListRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.besinListRecycler.adapter = recyclerBesinAdapter

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.besinListRecycler.visibility = View.GONE
            binding.besinHataMesaji.visibility = View.GONE
            binding.besinYukleniyor.visibility = View.VISIBLE
            viewModel.refreshFromInternet()
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData()

    }

    private  fun observeLiveData(){
        viewModel.besinler.observe(viewLifecycleOwner){
            recyclerBesinAdapter.besinListesiniGuncelle(it)
            binding.besinListRecycler.visibility = View.VISIBLE
        }

        viewModel.besinHataMesaji.observe(viewLifecycleOwner){
            if (it){
                binding.besinHataMesaji.visibility = View.VISIBLE
                binding.besinListRecycler.visibility = View.GONE
            } else {
                binding.besinHataMesaji.visibility = View.GONE
            }
        }

        viewModel.besinYukleniyor.observe(viewLifecycleOwner){
            if (it){
                binding.besinHataMesaji.visibility = View.GONE
                binding.besinListRecycler.visibility = View.GONE
                binding.besinYukleniyor.visibility = View.VISIBLE
            } else {
                binding.besinYukleniyor.visibility = View.GONE
            }
        }

    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}